import modele.ClasseRepresentee;
import modele.GestionnaireRelations;
import modele.NatureClasse;
import modele.NatureRelation;
import modele.Observateur;
import modele.Relation;
import modele.Visibilite;
import org.junit.jupiter.api.Test;
import pkg.A;
import pkg.B;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestGestionnairesRelations {

    @Test
    void test_01_laListeEstVideAuDepart() {
        GestionnaireRelations gestionnaire = new GestionnaireRelations();

        assertEquals(List.of(), gestionnaire.getRelations());
    }

    @Test
    void test_02_remplacerRelationsRemplaceTouteLaListe() {
        GestionnaireRelations gestionnaire = new GestionnaireRelations();
        Relation relation = creerRelation();

        gestionnaire.remplacerRelations(List.of(relation));
        assertEquals(List.of(relation), gestionnaire.getRelations());

        gestionnaire.remplacerRelations(List.of());
        assertEquals(List.of(), gestionnaire.getRelations());
    }

    @Test
    void test_03_observateurRecoitLaNouvelleListeUneSeuleFois() {
        GestionnaireRelations gestionnaire = new GestionnaireRelations();
        Relation relation = creerRelation();
        List<List<Relation>> listesRecues = new ArrayList<>();
        Observateur observateur = () -> listesRecues.add(gestionnaire.getRelations());

        gestionnaire.ajouterObservateur(observateur);
        gestionnaire.ajouterObservateur(observateur);
        gestionnaire.remplacerRelations(List.of(relation));

        assertEquals(1, listesRecues.size());
        assertEquals(List.of(relation), listesRecues.get(0));
    }

    @Test
    void test_04_observateurRetireNeRecoitPlusDeNotification() {
        GestionnaireRelations gestionnaire = new GestionnaireRelations();
        Relation relation = creerRelation();
        List<List<Relation>> listesRecues = new ArrayList<>();
        Observateur observateur = () -> listesRecues.add(gestionnaire.getRelations());

        gestionnaire.ajouterObservateur(observateur);
        gestionnaire.remplacerRelations(List.of(relation));
        assertEquals(1, listesRecues.size());

        gestionnaire.supprimerObservateur(observateur);
        gestionnaire.remplacerRelations(List.of());

        assertEquals(1, listesRecues.size());
    }

    private Relation creerRelation() {
        ClasseRepresentee source = new ClasseRepresentee(
                A.class.getName(), NatureClasse.CLASSE, Visibilite.PUBLIC);
        ClasseRepresentee cible = new ClasseRepresentee(
                B.class.getName(), NatureClasse.CLASSE, Visibilite.PUBLIC);

        return new Relation(source, cible, NatureRelation.ASSOCIATION);
    }
}