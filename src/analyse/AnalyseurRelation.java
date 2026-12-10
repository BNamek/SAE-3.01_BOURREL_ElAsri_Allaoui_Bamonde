    package analyse;

    import modele.ClasseRepresentee;
    import modele.NatureRelation;
    import modele.Relation;
    import java.util.ArrayList;
    import java.util.List;
    import java.lang.reflect.Field;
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

            // Pour chaque classe ou interface, on recherche les trois types de liens.
            for (Class<?> classe : classes.values()) {
                ajouterHeritage(classe, classesRepresentees, relations);
                ajouterRelationsAvecInterfaces(classe, classesRepresentees, relations);
                ajouterAssociations(classe, classesRepresentees, relations);
            }

            return relations;
        }

        /**
         * Méthode permettant d'ajouter une relation d’héritage si la classe parente fait partie des classes analysées
         *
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

            // Retrouve dans le modèle la classe enfant et sa classe parente.
            ClasseRepresentee source = classesRepresentees.get(classe.getName());
            ClasseRepresentee cible = classesRepresentees.get(classeMere.getName());

            if (source != null && cible != null) {
                relations.add(new Relation(source, cible, NatureRelation.HERITAGE));
            }
        }

        /**
         * Methode permettant d'ajouter une relation d’implémentation ou d’héritage pour chaque interface directe analysée
         */
        private void ajouterRelationsAvecInterfaces(Class<?> classe, Map<String, ClasseRepresentee> classesRepresentees, List<Relation> relations){
            // Retrouve l’objet du modèle qui représente le type en cours d’analyse
            ClasseRepresentee source = classesRepresentees.get(classe.getName());
            if (source == null) {
                return;
            }

            // Une classe implémente une interface. Une interface peut en étendre une autre.
            NatureRelation nature = NatureRelation.IMPLEMENTATION;
            if (classe.isInterface()) {
                nature = NatureRelation.HERITAGE;
            }

            // Chaque interface directe présente dans le modèle devient une cible.
            for (Class<?> interfaceDirecte : classe.getInterfaces()) {
                ClasseRepresentee cible = classesRepresentees.get(interfaceDirecte.getName());

                if (cible != null) {
                    relations.add(new Relation(source, cible, nature));
                }
            }
        }

        /**
         * Méthode d'ajouter une association lorsqu’un attribut déclaré a pour type une classe ou une interface analysée
         *
         */
        private void ajouterAssociations(Class<?> classe, Map<String, ClasseRepresentee> classesRepresentees, List<Relation> relations){
            // La source est le type qui déclare les attributs.
            ClasseRepresentee source = classesRepresentees.get(classe.getName());
            if (source == null) {
                return;
            }

            // Parcourt les attributs déclarés dans ce type, y compris les attributs privés.
            for (Field attribut : classe.getDeclaredFields()) {
                // Le type de l’attribut devient la cible s’il est présent dans le modèle.
                Class<?> typeAttribut = attribut.getType();
                ClasseRepresentee cible = classesRepresentees.get(typeAttribut.getName());

                if (cible != null) {
                    relations.add(new Relation(source, cible, NatureRelation.ASSOCIATION));
                }
            }
        }
    }
