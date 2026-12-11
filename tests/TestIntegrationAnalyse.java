import analyse.Analyseur;
import analyse.AnalyseurRelation;
import exemple.Mangeur;
import modele.ClasseRepresentee;
import modele.NatureClasse;
import modele.NatureRelation;
import modele.Relation;
import modele.Visibilite;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Test d'intégration : vérifie que l'Analyseur (F1 à F3) et l'AnalyseurRelation (F4)
 * fonctionnent ensemble sur le package d'exemple, dont le résultat est connu à l'avance :
 * 5 types (Mangeur, Animal, Chien, Chat, Proprietaire) et 4 relations.
 */
public class TestIntegrationAnalyse {

    private Analyseur analyseur;
    private List<Class<?>> types;
    private List<Relation> relations;

    @BeforeEach
    void setUp() throws Exception {
        // Dossier racine des classes de test compilées (celui qui contient le dossier "exemple")
        File fichierMangeur = new File(Mangeur.class.getResource("Mangeur.class").toURI());
        File dossierRacine = fichierMangeur.getParentFile().getParentFile();

        // F1 et F2 : lecture du package par l'analyseur de l'étudiant 2
        analyseur = new Analyseur();
        types = analyseur.analyserPackage(dossierRacine, "exemple");

        // Préparation des deux tables attendues par l'AnalyseurRelation, indexées par nom complet.
        // A remplacer par l'appel à la F5 (génération du modèle) quand elle existera.
        Map<String, Class<?>> classes = new HashMap<>();
        Map<String, ClasseRepresentee> classesRepresentees = new HashMap<>();
        for (Class<?> c : types) {
            classes.put(c.getName(), c);
            classesRepresentees.put(c.getName(), new ClasseRepresentee(c.getName(), natureDe(c), Visibilite.PUBLIC));
        }

        // F4 : détection des relations par l'analyseur de l'étudiant 3
        relations = new AnalyseurRelation().analyser(classes, classesRepresentees);
    }

    /**
     * Nature d'un type : l'interface est testée en premier,
     * car Java considère aussi une interface comme abstraite.
     */
    private NatureClasse natureDe(Class<?> c) {
        if (c.isInterface()) {
            return NatureClasse.INTERFACE;
        } else if (Modifier.isAbstract(c.getModifiers())) {
            return NatureClasse.CLASSE_ABSTRAITE;
        } else {
            return NatureClasse.CLASSE;
        }
    }

    /**
     * Retrouve un type lu par l'analyseur à partir de son nom simple, ou null s'il est absent.
     */
    private Class<?> trouverType(String nomSimple) {
        for (Class<?> c : types) {
            if (c.getSimpleName().equals(nomSimple)) {
                return c;
            }
        }
        return null;
    }

    /**
     * Vérifie qu'une relation source -> cible de la nature donnée a été détectée.
     */
    private boolean existeRelation(String source, String cible, NatureRelation nature) {
        for (Relation r : relations) {
            if (r.getSource().getNom().equals("exemple." + source)
                    && r.getCible().getNom().equals("exemple." + cible)
                    && r.getNature() == nature) {
                return true;
            }
        }
        return false;
    }

    // ---------- F1 et F2 : classes et interfaces ----------

    @Test
    void testF1_LesCinqTypesSontLus() {
        assertEquals(5, types.size(), "Le package d'exemple contient 5 types.");
    }

    @Test
    void testF2_ClassesEtInterfacesSontSeparees() {
        assertEquals(4, analyseur.getClasses().size(), "4 classes : Animal, Chien, Chat, Proprietaire.");
        assertEquals(1, analyseur.getInterfaces().size(), "1 interface : Mangeur.");
        assertEquals("Mangeur", analyseur.getInterfaces().get(0).getSimpleName());
    }

    // ---------- F3 : attributs, méthodes, constructeurs ----------

    @Test
    void testF3_MembresDeChien() {
        Class<?> chien = trouverType("Chien");
        assertNotNull(chien, "Chien doit être lu.");
        assertEquals(1, analyseur.getAttributs(chien).size(), "Seul race est déclaré dans Chien.");
        assertEquals(2, analyseur.getMethodes(chien).size(), "manger et aboyer.");
        assertEquals(1, analyseur.getConstructeurs(chien).size());
    }

    @Test
    void testF3_LesAttributsHeritesNeSontPasComptes() {
        Class<?> chien = trouverType("Chien");
        for (Field f : analyseur.getAttributs(chien)) {
            assertFalse(f.getName().equals("nom"), "nom est déclaré dans Animal, pas dans Chien.");
        }
    }

    @Test
    void testF3_UneInterfaceNaPasDeConstructeur() {
        Class<?> mangeur = trouverType("Mangeur");
        assertEquals(0, analyseur.getAttributs(mangeur).size());
        assertEquals(1, analyseur.getMethodes(mangeur).size());
        assertEquals(0, analyseur.getConstructeurs(mangeur).size());
    }

    @Test
    void testF3_MembresDeProprietaire() {
        Class<?> proprietaire = trouverType("Proprietaire");
        assertEquals(2, analyseur.getAttributs(proprietaire).size());
        assertEquals(0, analyseur.getMethodes(proprietaire).size());
        assertEquals(1, analyseur.getConstructeurs(proprietaire).size());
    }

    // ---------- F4 : relations ----------

    @Test
    void testF4_QuatreRelationsSontDetectees() {
        assertEquals(4, relations.size(), "2 héritages, 1 implémentation, 1 association.");
    }

    @Test
    void testF4_Heritages() {
        assertTrue(existeRelation("Chien", "Animal", NatureRelation.HERITAGE));
        assertTrue(existeRelation("Chat", "Animal", NatureRelation.HERITAGE));
    }

    @Test
    void testF4_Implementation() {
        assertTrue(existeRelation("Chien", "Mangeur", NatureRelation.IMPLEMENTATION));
    }

    @Test
    void testF4_Association() {
        assertTrue(existeRelation("Proprietaire", "Chien", NatureRelation.ASSOCIATION));
    }

    @Test
    void testF4_PasDAssociationVersUnTypeNonAnalyse() {
        for (Relation r : relations) {
            assertFalse(r.getCible().getNom().equals("java.lang.String"),
                    "String ne fait pas partie du package : aucune relation vers lui.");
        }
    }
}
