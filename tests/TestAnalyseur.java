import static org.junit.jupiter.api.Assertions.*;

import java.io.File;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import analyse.Analyseur;

public class TestAnalyseur {

    private Analyseur analyseur;
    private File dossierRacineTests;

    @BeforeEach
    public void setUp() {
        this.analyseur = new Analyseur();
        this.dossierRacineTests = new File("out/test/SAE_3.01");
    }

    @Test
    public void testAnalyserPackageExemple() throws ClassNotFoundException {
        List<Class<?>> resultat = this.analyseur.analyserPackage(this.dossierRacineTests, "exemple");

        assertNotNull(resultat);
        assertEquals(5, resultat.size());
        assertTrue(resultat.contains(Class.forName("exemple.Animal")));
        assertTrue(resultat.contains(Class.forName("exemple.Chat")));
        assertTrue(resultat.contains(Class.forName("exemple.Chien")));
        assertTrue(resultat.contains(Class.forName("exemple.Mangeur")));
        assertTrue(resultat.contains(Class.forName("exemple.Proprietaire")));
    }

    @Test
    public void testPackageInexistant() {
        boolean exception = false;
        try {
            this.analyseur.analyserPackage(this.dossierRacineTests, "package.inexistant");
        } catch (Exception e) {
            exception = true;
        }
        assertTrue(exception);
    }

    @Test
    public void testRecupererClassesEtInterfaces() throws ClassNotFoundException {
        this.analyseur.analyserPackage(this.dossierRacineTests, "exemple");
        List<Class<?>> classes = this.analyseur.getClasses();
        List<Class<?>> interfaces = this.analyseur.getInterfaces();
        assertEquals(4, classes.size());
        assertTrue(classes.contains(Class.forName("exemple.Animal")));
        assertTrue(classes.contains(Class.forName("exemple.Chat")));
        assertTrue(classes.contains(Class.forName("exemple.Chien")));
        assertTrue(classes.contains(Class.forName("exemple.Proprietaire")));
        assertEquals(1, interfaces.size());
        assertTrue(interfaces.contains(Class.forName("exemple.Mangeur")));
    }

    @Test
    public void testF3_IntrospectionChien() throws ClassNotFoundException {
        Class<?> classeChien = Class.forName("exemple.Chien");

        //test des attributs de Chien
        List<Field> attributs = this.analyseur.getAttributs(classeChien);
        assertEquals(1, attributs.size());
        Field attrRace = attributs.get(0);
        assertEquals("race", attrRace.getName());
        assertEquals(Class.forName("java.lang.String"), attrRace.getType());
        assertTrue(Modifier.isPrivate(attrRace.getModifiers()));

        //test du constructeur de Chien
        List<Constructor<?>> constructeurs = this.analyseur.getConstructeurs(classeChien);
        assertEquals(1, constructeurs.size());
        Constructor<?> consChien = constructeurs.get(0);
        assertTrue(Modifier.isPublic(consChien.getModifiers()));
        assertEquals(2, consChien.getParameterTypes().length);

        //test des méthodes de Chien
        List<Method> methodes = this.analyseur.getMethodes(classeChien);
        assertEquals(2, methodes.size());
    }


}