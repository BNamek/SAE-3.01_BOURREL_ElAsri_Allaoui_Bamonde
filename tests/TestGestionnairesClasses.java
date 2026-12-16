import modele.ClasseRepresentee;
import modele.GestionnaireClasses;
import modele.NatureClasse;
import modele.Visibilite;
import org.junit.jupiter.api.Test;
import pkg.A;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestGestionnairesClasses {

    @Test
    void test_01_lesDeuxMapsSontVidesAuDepart() {
        GestionnaireClasses gestionnaire = new GestionnaireClasses();

        assertEquals(0, gestionnaire.getClassesJava().size());
        assertEquals(0, gestionnaire.getClassesRepresentees().size());
    }

    @Test
    void test_02_ajouterClasseRangeLesDeuxObjetsSousLeMemeNom() {
        GestionnaireClasses gestionnaire = new GestionnaireClasses();
        ClasseRepresentee representation =
                new ClasseRepresentee("pkg.A", NatureClasse.CLASSE, Visibilite.PUBLIC);

        gestionnaire.ajouterClasse(A.class, representation);

        assertEquals(Map.of("pkg.A", A.class), gestionnaire.getClassesJava());
        assertEquals(Map.of("pkg.A", representation), gestionnaire.getClassesRepresentees());
    }

    @Test
    void test_03_ajouterLaMemeClasseRemplaceSaRepresentation() {
        GestionnaireClasses gestionnaire = new GestionnaireClasses();
        ClasseRepresentee ancienneRepresentation =
                new ClasseRepresentee("pkg.A", NatureClasse.CLASSE, Visibilite.PUBLIC);
        ClasseRepresentee nouvelleRepresentation =
                new ClasseRepresentee("pkg.A", NatureClasse.CLASSE, Visibilite.PROTECTED);

        gestionnaire.ajouterClasse(A.class, ancienneRepresentation);
        gestionnaire.ajouterClasse(A.class, nouvelleRepresentation);

        assertEquals(Map.of("pkg.A", A.class), gestionnaire.getClassesJava());
        assertEquals(Map.of("pkg.A", nouvelleRepresentation), gestionnaire.getClassesRepresentees());
    }

    @Test
    void test_04_lesCopiesGardentLeurContenuApresUnAjout() {
        GestionnaireClasses gestionnaire = new GestionnaireClasses();
        Map<String, Class<?>> copieClassesJava = gestionnaire.getClassesJava();
        Map<String, ClasseRepresentee> copieClassesRepresentees =
                gestionnaire.getClassesRepresentees();

        ClasseRepresentee representation =
                new ClasseRepresentee("pkg.A", NatureClasse.CLASSE, Visibilite.PUBLIC);
        gestionnaire.ajouterClasse(A.class, representation);

        assertEquals(Map.of(), copieClassesJava);
        assertEquals(Map.of(), copieClassesRepresentees);
        assertEquals(1, gestionnaire.getClassesJava().size());
        assertEquals(1, gestionnaire.getClassesRepresentees().size());
    }
}