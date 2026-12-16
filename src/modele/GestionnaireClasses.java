package modele;

import java.util.LinkedHashMap;
import java.util.Map;

public class GestionnaireClasses {
    // Stocke les classes Java chargées, avec leur nom complet comme clé
    private final Map<String, Class<?>> classesJava = new LinkedHashMap<>();
    // Stocke les représentations UML avec les mêmes clés.
    private final Map<String, ClasseRepresentee> classesRepresentees = new LinkedHashMap<>();

    /**
     * Méthode permettant d'ajouter une classe
     * @param classeJava classe Java chargée par l’analyseur
     * @param representation représentation UML de cette classe
     */
    public void ajouterClasse(Class<?> classeJava, ClasseRepresentee representation) {
        String nomComplet = classeJava.getName();

        // Le même nom permet de retrouver la classe Java et sa représentation UML
        classesJava.put(nomComplet, classeJava);
        classesRepresentees.put(nomComplet, representation);
    }

    // GETTERS

    public Map<String, Class<?>> getClassesJava() {
        return Map.copyOf(classesJava);
    }

    public Map<String, ClasseRepresentee> getClassesRepresentees() {
        return Map.copyOf(classesRepresentees);
    }
}