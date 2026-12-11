package modele;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TestClasseRepresentee {

    @Test
    public void testConstructeur(){
        //On crée une classe pour pouvoir tester son constructeur
        ClasseRepresentee classeRepresentee = new ClasseRepresentee("ClasseTest", NatureClasse.CLASSE, Visibilite.PUBLIC);

        //On vérifie que le nom de la classe est bien initialisé
        assertEquals("ClasseTest", classeRepresentee.getNom());

        //On vérifie la nature de la classe
        assertEquals(NatureClasse.CLASSE, classeRepresentee.getNature());

        //On vérifie la visibilité de la classe
        assertEquals(Visibilite.PUBLIC, classeRepresentee.getVisibilite());
    }

    @Test
    public void testListesVides(){
        //On crée une classe sans lui ajouter d'éléments
        ClasseRepresentee classeRepresentee = new ClasseRepresentee("ClasseTest", NatureClasse.CLASSE, Visibilite.PUBLIC);

        //On vérifie que les 3 listes sont bien vides
        assertTrue(classeRepresentee.getAttributs().isEmpty());
        assertTrue(classeRepresentee.getMethodes().isEmpty());
        assertTrue(classeRepresentee.getConstructeurs().isEmpty());
    }

    @Test
    public void testAjouterAttribut(){
        //On crée un attribut et une classe
        Attribut attribut = new Attribut("nom", "String", Visibilite.PRIVATE);
        ClasseRepresentee classeRepresentee = new ClasseRepresentee("ClasseTest", NatureClasse.CLASSE, Visibilite.PUBLIC);

        //On ajoute l'attribut dans la classe
        classeRepresentee.ajouterAttribut(attribut);

        //On vérifie que la liste contient bien un seul attribut
        assertEquals(1, classeRepresentee.getAttributs().size());

        //On vérifie que l'attribut ajouté est bien présent dans la liste
        assertTrue(classeRepresentee.getAttributs().contains(attribut));
    }

    @Test
    public void testAjouterMethode(){
        //On crée une méthode et une classe
        Methode methode = new Methode("getNom", "String", Visibilite.PUBLIC);
        ClasseRepresentee classeRepresentee = new ClasseRepresentee("ClasseTest", NatureClasse.CLASSE, Visibilite.PUBLIC);

        //On ajoute la méthode dans la classe
        classeRepresentee.ajouterMethode(methode);

        //On vérifie que la liste contient bien une seule méthode
        assertEquals(1, classeRepresentee.getMethodes().size());

        //On vérifie que la méthode ajoutée est bien présente dans la liste
        assertTrue(classeRepresentee.getMethodes().contains(methode));
    }

    @Test
    public void testAjouterConstructeur(){
        //On crée un constructeur et une classe
        Constructeur constructeur = new Constructeur(Visibilite.PUBLIC);
        ClasseRepresentee classeRepresentee = new ClasseRepresentee("ClasseTest", NatureClasse.CLASSE, Visibilite.PUBLIC);

        //On ajoute le constructeur dans la classe
        classeRepresentee.ajouterConstructeur(constructeur);

        //On vérifie que la liste contient bien un seul constructeur
        assertEquals(1, classeRepresentee.getConstructeurs().size());

        //On vérifie que le constructeur ajouté est bien présent dans la liste
        assertTrue(classeRepresentee.getConstructeurs().contains(constructeur));
    }

    @Test
    public void testAjouterPlusieursAttributs(){
        //On crée deux attributs différents et une classe
        Attribut attribut1 = new Attribut("nom", "String", Visibilite.PRIVATE);
        Attribut attribut2 = new Attribut("age", "int", Visibilite.PRIVATE);
        ClasseRepresentee classeRepresentee = new ClasseRepresentee("ClasseTest", NatureClasse.CLASSE, Visibilite.PUBLIC);

        //On ajoute les deux attributs dans la classe
        classeRepresentee.ajouterAttribut(attribut1);
        classeRepresentee.ajouterAttribut(attribut2);

        //On vérifie que la liste contient bien deux attributs
        assertEquals(2, classeRepresentee.getAttributs().size());

        //On vérifie que les deux attributs sont bien présents dans la liste
        assertTrue(classeRepresentee.getAttributs().contains(attribut1));
        assertTrue(classeRepresentee.getAttributs().contains(attribut2));
    }

    @Test
    public void testAjouterParametreMethode(){
        //On crée une méthode et un paramètre
        Methode methode = new Methode("setNom", "void", Visibilite.PUBLIC);
        Parametre parametre = new Parametre("nom", "String");

        //On ajoute le paramètre dans la méthode
        methode.ajouterParametre(parametre);

        //On vérifie que la méthode possède bien un seul paramètre
        assertEquals(1, methode.getParametres().size());

        //On vérifie que le paramètre ajouté est bien présent dans la liste
        assertTrue(methode.getParametres().contains(parametre));
    }

    @Test
    public void testAjouterParametreConstructeur(){
        //On crée un constructeur et un paramètre
        Constructeur constructeur = new Constructeur(Visibilite.PUBLIC);
        Parametre parametre = new Parametre("nom", "String");

        //On ajoute le paramètre dans le constructeur
        constructeur.ajouterParametre(parametre);

        //On vérifie que le constructeur possède bien un seul paramètre
        assertEquals(1, constructeur.getParametres().size());

        //On vérifie que le paramètre ajouté est bien présent dans la liste
        assertTrue(constructeur.getParametres().contains(parametre));
    }

    @Test
    public void testToStringAttribut(){
        //On crée 4 attributs avec des visibilités différentes
        Attribut attribut1 = new Attribut("nom", "String", Visibilite.PUBLIC);
        Attribut attribut2 = new Attribut("nom", "String", Visibilite.PRIVATE);
        Attribut attribut3 = new Attribut("nom", "String", Visibilite.PROTECTED);

        //On vérifie que le symbole + correspond à PUBLIC
        assertEquals(" + nom : String", attribut1.toString());

        //On vérifie que le symbole - correspond à PRIVATE
        assertEquals(" - nom : String", attribut2.toString());

        //On vérifie que le symbole # correspond à PROTECTED
        assertEquals(" # nom : String", attribut3.toString());

    }
}