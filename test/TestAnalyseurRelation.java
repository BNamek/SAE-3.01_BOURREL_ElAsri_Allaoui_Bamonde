import analyse.AnalyseurRelation;
import modele.*;
import org.junit.jupiter.api.Test;
import pkg.*;

import java.util.List;
import java.util.Map;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

public class TestAnalyseurRelation {

    // Vérifie que l'analyseur détecte l'héritage déclaré par A extends E.
    @Test
    void test1_Heritage_Entre_2_Classes() {
        AnalyseurRelation analyseur = new AnalyseurRelation();
        ClasseRepresentee classeA =
                new ClasseRepresentee(A.class.getName(), NatureClasse.CLASSE, Visibilite.PUBLIC);
        ClasseRepresentee classeE =
                new ClasseRepresentee(E.class.getName(), NatureClasse.CLASSE, Visibilite.PUBLIC);

        List<Relation> relations = analyseur.analyser(
                Map.of(A.class.getName(), A.class, E.class.getName(), E.class),
                Map.of(A.class.getName(), classeA, E.class.getName(), classeE)
        );

        assertEquals(1, relations.size(), "Une seule relation doit être détectée.");

        Relation relation = relations.get(0);
        assertEquals(classeA, relation.getSource(), "A doit être la source.");
        assertEquals(classeE, relation.getCible(), "E doit être la classe parente.");
        assertEquals(NatureRelation.HERITAGE, relation.getNature(), "A doit hériter de E.");
    }

    // Vérifie que le lien entre D et l'interface C qu'elle étend est un héritage.
    @Test
    void test2_Heritage_Entre_2_Interfaces() {
        AnalyseurRelation analyseur = new AnalyseurRelation();
        ClasseRepresentee interfaceD =
                new ClasseRepresentee(D.class.getName(), NatureClasse.INTERFACE, Visibilite.PUBLIC);
        ClasseRepresentee interfaceC =
                new ClasseRepresentee(C.class.getName(), NatureClasse.INTERFACE, Visibilite.PUBLIC);

        List<Relation> relations = analyseur.analyser(
                Map.of(D.class.getName(), D.class, C.class.getName(), C.class),
                Map.of(D.class.getName(), interfaceD, C.class.getName(), interfaceC)
        );

        assertEquals(1, relations.size(), "Une seule relation doit être détectée.");

        Relation relation = relations.get(0);
        assertEquals(interfaceD, relation.getSource(), "D doit être la source.");
        assertEquals(interfaceC, relation.getCible(), "C doit être l'interface parente.");
        assertEquals(NatureRelation.HERITAGE, relation.getNature(), "D doit hériter de C.");
    }

    // Vérifie que le lien créé par A implements C est une implémentation.
    @Test
    void test3_Implementation_1_Interface() {
        AnalyseurRelation analyseur = new AnalyseurRelation();
        ClasseRepresentee classeA =
                new ClasseRepresentee(A.class.getName(), NatureClasse.CLASSE, Visibilite.PUBLIC);
        ClasseRepresentee interfaceC =
                new ClasseRepresentee(C.class.getName(), NatureClasse.INTERFACE, Visibilite.PUBLIC);

        List<Relation> relations = analyseur.analyser(
                Map.of(A.class.getName(), A.class, C.class.getName(), C.class),
                Map.of(A.class.getName(), classeA, C.class.getName(), interfaceC)
        );

        assertEquals(1, relations.size(), "Une seule relation doit être détectée.");

        Relation relation = relations.get(0);
        assertEquals(classeA, relation.getSource(), "A doit être la source.");
        assertEquals(interfaceC, relation.getCible(), "C doit être l'interface implémentée.");
        assertEquals(NatureRelation.IMPLEMENTATION, relation.getNature(), "A doit implémenter C.");
    }

    // Vérifie que l'attribut privé f de type F crée une association de A vers F.
    @Test
    void test4_Association_Par_Un_Attribut() {
        AnalyseurRelation analyseur = new AnalyseurRelation();
        ClasseRepresentee classeA =
                new ClasseRepresentee(A.class.getName(), NatureClasse.CLASSE, Visibilite.PUBLIC);
        ClasseRepresentee interfaceF =
                new ClasseRepresentee(F.class.getName(), NatureClasse.INTERFACE, Visibilite.PUBLIC);

        List<Relation> relations = analyseur.analyser(
                Map.of(A.class.getName(), A.class, F.class.getName(), F.class),
                Map.of(A.class.getName(), classeA, F.class.getName(), interfaceF)
        );

        assertEquals(1, relations.size(), "Une seule relation doit être détectée.");

        Relation relation = relations.get(0);
        assertEquals(classeA, relation.getSource(), "A doit être la classe qui déclare l'attribut.");
        assertEquals(interfaceF, relation.getCible(), "F doit être le type de l'attribut.");
        assertEquals(NatureRelation.ASSOCIATION, relation.getNature(),
                "L'attribut f doit créer une association de A vers F.");
    }

    // Vérifie que l'analyseur ignore les liens dont la cible est absente du modèle.
    @Test
    void test5_Aucune_Relation_Si_A_Est_Seule() {
        AnalyseurRelation analyseur = new AnalyseurRelation();
        ClasseRepresentee classeA =
                new ClasseRepresentee(A.class.getName(), NatureClasse.CLASSE, Visibilite.PUBLIC);

        List<Relation> relations = analyseur.analyser(
                Map.of(A.class.getName(), A.class),
                Map.of(A.class.getName(), classeA)
        );

        assertEquals(0, relations.size(), "Les cibles de A sont absentes du modèle.");
    }

    // Vérifie que deux relations de natures différentes peuvent relier B à A.
    @Test
    void test6_Heritage_Et_Association_Vers_La_Meme_Classe() {
        AnalyseurRelation analyseur = new AnalyseurRelation();
        ClasseRepresentee classeB =
                new ClasseRepresentee(B.class.getName(), NatureClasse.CLASSE, Visibilite.PUBLIC);
        ClasseRepresentee classeA =
                new ClasseRepresentee(A.class.getName(), NatureClasse.CLASSE, Visibilite.PUBLIC);

        List<Relation> relations = analyseur.analyser(
                Map.of(B.class.getName(), B.class, A.class.getName(), A.class),
                Map.of(B.class.getName(), classeB, A.class.getName(), classeA)
        );

        assertEquals(2, relations.size(), "B hérite de A et possède un attribut de type A.");

        int nombreHeritages = 0;
        int nombreAssociations = 0;

        for (Relation relation : relations) {
            assertEquals(classeB, relation.getSource(), "B doit être la source.");
            assertEquals(classeA, relation.getCible(), "A doit être la cible.");

            if (relation.getNature() == NatureRelation.HERITAGE) {
                nombreHeritages++;
            }
            if (relation.getNature() == NatureRelation.ASSOCIATION) {
                nombreAssociations++;
            }
        }

        assertEquals(1, nombreHeritages, "Un héritage doit être détecté.");
        assertEquals(1, nombreAssociations, "Une association doit être détectée.");
    }

    // Vérifie que l'analyseur renvoie une liste vide quand les deux maps sont vides.
    @Test
    void test7_Aucune_Relation_Si_Les_Maps_Sont_Vides() {
        AnalyseurRelation analyseur = new AnalyseurRelation();

        List<Relation> relations = analyseur.analyser(Map.of(), Map.of());

        assertEquals(0, relations.size(), "Sans classe à analyser, la liste doit être vide.");
    }
}
