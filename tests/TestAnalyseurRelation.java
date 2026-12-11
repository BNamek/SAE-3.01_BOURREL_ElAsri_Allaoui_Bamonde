import analyse.AnalyseurRelation;
import modele.*;
import org.junit.jupiter.api.Test;
import pkg.A;
import pkg.E;

import java.util.List;
import java.util.Map;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

public class TestAnalyseurRelation {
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
}
