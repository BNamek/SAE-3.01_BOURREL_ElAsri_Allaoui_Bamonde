package analyse;

import modele.NatureRelation;
//import modele.ClasseRepresentee;
import modele.Relation;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class AnalyseurRelation {

    /**
     *Méthode permettant de detecter les relations entre les classes et interfaces analysées
     * @param classes
     * @param classesRepresentees les objets du modèle, indexés par leur nom complet
     * @return la liste des relations détectées
     */
    public List<Relation> analyser(Map<String, Class<?>> classes, Map<String, ClasseRepresentee> classesRepresentees){
        // Resultats
        List<Relation> relations = new ArrayList<>();

        for (Class<?> classe : classes.values()) {
            ajouterHeritage(classe, classesRepresentees, relations);
            ajouterRelationsAvecInterfaces(classe, classesRepresentees, relations);
            ajouterAssociations(classe, classesRepresentees, relations);
        }

        return relations;
    }

    /**
     * Méthode permettant d'ajoute une relation d’héritage si la classe parente fait partie des classes analysées.
     * @param classe la classe dont on recherche la classe parente
     * @param classesRepresentees les classes représentées, indexées par leur nom complet
     * @param relations la liste dans laquelle ajouter la relation d’héritage
     */
    private void ajouterHeritage(Class<?> classe, Map<String, ClasseRepresentee> classesRepresentees, List<Relation> relations){
        // Recuperation de la classe parente
        Class<?> classeMere = classe.getSuperclass();
        if (classeMere == null) {
            return;
        }

        ClasseRepresentee source = classesRepresentees.get(classe.getName());
        ClasseRepresentee cible = classesRepresentees.get(classeMere.getName());

        if (source != null && cible != null) {
            relations.add(new Relation(source, cible, NatureRelation.HERITAGE));
        }
    }

    // Ajoute une relation d’implémentation ou d’héritage pour chaque interface directe analysée.
    private void ajouterRelationsAvecInterfaces(Class<?> classe, Map<String, ClasseRepresentee> classesRepresentees, List<Relation> relations){
        ClasseRepresentee source = classesRepresentees.get(classe.getName());
        if (source == null) {
            return;
        }

        NatureRelation nature = NatureRelation.IMPLEMENTATION;
        if (classe.isInterface()) {
            nature = NatureRelation.HERITAGE;
        }

        for (Class<?> interfaceDirecte : classe.getInterfaces()) {
            ClasseRepresentee cible = classesRepresentees.get(interfaceDirecte.getName());

            if (cible != null) {
                relations.add(new Relation(source, cible, nature));
            }
        }
    }

    // Ajoute une association lorsqu’un attribut déclaré a pour type une classe ou une interface analysée.
    private void ajouterAssociations(Class<?> classe, Map<String, Class<?>> classes, List<Relation> relations){
        // TODO
    }
}
