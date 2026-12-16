package controlleur;

import analyse.Analyseur;
import analyse.AnalyseurRelation;
import modele.*;

import java.io.File;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Parameter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Controlleur {

    //Analyse les classes java
    private Analyseur analyseur;

    //Detecter les relations
    private AnalyseurRelation analyseurRelation;

    //Stocker les classes
    private GestionnaireClasses gestionnaireClasse;

    //Stocker les relations
    private GestionnaireRelations gestionnaireRelation;

    public Controlleur(Analyseur al, AnalyseurRelation ar, GestionnaireClasses gc, GestionnaireRelations gr) {
        this.analyseur = al;
        this.analyseurRelation = ar;
        this.gestionnaireClasse = gc;
        this.gestionnaireRelation = gr;
    }

    public void generer(File dossier, String nomPackage) throws ClassNotFoundException {

        //On récupère les classes du dossier et on les stocke dans une liste
        List<Class<?>> stockage = this.analyseur.analyserPackage(dossier, nomPackage);

        //On parcourt les classes stockées dans la liste
        for (Class<?> classe : stockage) {

            //On récupère le nom de la classe
            String nom = classe.getSimpleName();

            //On détermine la nature de la classe
            NatureClasse natureClasse = determinerNatureClasse(classe);

            //On récupère la visibilité de la classe
            Visibilite visibilite = convertirVisibilite(classe.getModifiers());

            //On crée la classe représentée
            ClasseRepresentee cr = new ClasseRepresentee(nom, natureClasse, visibilite);

            //On génère les attributs de la classe
            genererAttributs(classe, cr);

            //On génère les méthodes de la classe
            genererMethodes(classe, cr);

            //On génère les constructeurs de la classe
            genererConstructeurs(classe, cr);

            //On stocke la classe Java et sa représentation
            this.gestionnaireClasse.ajouterClasse(classe, cr);
        }

        //On récupère la Map contenant les classes Java
        Map<String, Class<?>> classesJava = this.gestionnaireClasse.getClassesJava();

        //On récupère la Map contenant les classes représentées
        Map<String, ClasseRepresentee> classesRepresentees = this.gestionnaireClasse.getClassesRepresentees();

        //On analyse les relations entre les classes
        List<Relation> relations = this.analyseurRelation.analyser(classesJava, classesRepresentees);

        //On stocke les relations dans le gestionnaire de relations
        this.gestionnaireRelation.remplacerRelations(relations);
    }


    private NatureClasse determinerNatureClasse(Class<?> classe) {

        //On vérifie si la classe est une interface
        if (classe.isInterface()) {
            return NatureClasse.INTERFACE;

            //On vérifie si la classe est abstraite
        } else if (Modifier.isAbstract(classe.getModifiers())) {
            return NatureClasse.CLASSE_ABSTRAITE;

            //Sinon c'est une classe classique
        } else {
            return NatureClasse.CLASSE;
        }
    }


    private void genererAttributs(Class<?> classe, ClasseRepresentee cr) {

        //On récupère la liste des attributs
        List<Field> attributLists = this.analyseur.getAttributs(classe);

        //On parcourt les attributs
        for (Field f : attributLists) {

            //On récupère le nom de l'attribut
            String nomAt = f.getName();

            //On récupère le type de l'attribut
            String typeAt = f.getType().getSimpleName();

            //On récupère la visibilité de l'attribut
            Visibilite visiAt = convertirVisibilite(f.getModifiers());

            NatureType natureTypeAt;

            //On détermine si le type est primitif ou objet
            if (f.getType().isPrimitive()) {
                natureTypeAt = NatureType.PRIMITIF;
            } else {
                natureTypeAt = NatureType.OBJET;
            }

            //On crée l'attribut
            Attribut a = new Attribut(nomAt, typeAt, visiAt);

            //On définit la nature de l'attribut
            a.setNatureType(natureTypeAt);

            //On ajoute l'attribut à la classe représentée
            cr.ajouterAttribut(a);
        }
    }


    private void genererMethodes(Class<?> classe, ClasseRepresentee cr) {

        //On récupère la liste des méthodes
        List<Method> methodes = this.analyseur.getMethodes(classe);

        //On parcourt les méthodes
        for (Method m : methodes) {

            //On récupère le nom de la méthode
            String nomMeth = m.getName();

            //On récupère le type de retour
            String methTypeRetour = m.getReturnType().getSimpleName();

            //On récupère la visibilité
            Visibilite visiMeth = convertirVisibilite(m.getModifiers());

            //On crée l'objet Methode
            Methode methode = new Methode(nomMeth, methTypeRetour, visiMeth);

            //On génère la liste des paramètres de la méthode
            List<Parametre> parametres = genererParametres(m.getParameters());

            //On ajoute chaque paramètre à la méthode
            for (Parametre p : parametres) {
                methode.ajouterParametre(p);
            }

            //On ajoute la méthode à la classe représentée
            cr.ajouterMethode(methode);
        }
    }


    private List<Parametre> genererParametres(Parameter[] parametres) {

        //On crée une liste pour stocker les paramètres
        List<Parametre> listeParametres = new ArrayList<>();

        //On parcourt les paramètres récupérés par introspection
        for (Parameter p : parametres) {

            //On récupère le nom du paramètre
            String nomParam = p.getName();

            //On récupère le type du paramètre
            String typeParam = p.getType().getSimpleName();

            //On crée l'objet Parametre
            Parametre parametre = new Parametre(nomParam, typeParam);

            //On ajoute le paramètre à la liste
            listeParametres.add(parametre);
        }

        //On retourne la liste des paramètres
        return listeParametres;
    }


    private void genererConstructeurs(Class<?> classe, ClasseRepresentee cr) {

        //On récupère la liste des constructeurs
        List<Constructor<?>> constructeurs = this.analyseur.getConstructeurs(classe);

        //On parcourt les constructeurs
        for (Constructor<?> c : constructeurs) {

            //On récupère la visibilité du constructeur
            Visibilite visiConstructeur = convertirVisibilite(c.getModifiers());

            //On crée l'objet Constructeur
            Constructeur constructeur = new Constructeur(visiConstructeur);

            //On génère la liste des paramètres du constructeur
            List<Parametre> parametres = genererParametres(c.getParameters());

            //On ajoute chaque paramètre au constructeur
            for (Parametre p : parametres) {
                constructeur.ajouterParametre(p);
            }

            //On ajoute le constructeur à la classe représentée
            cr.ajouterConstructeur(constructeur);
        }
    }


    private Visibilite convertirVisibilite(int modificateurs) {

        //On récupère la visibilité sous forme de String
        String vis = this.analyseur.getVisibilite(modificateurs);

        //On retourne la visibilité correspondante
        if (vis.equals("private")) {
            return Visibilite.PRIVATE;
        } else if (vis.equals("public")) {
            return Visibilite.PUBLIC;
        } else if (vis.equals("protected")) {
            return Visibilite.PROTECTED;
        }

        return null;
    }


    public void afficherDiagramme() {

    }
}