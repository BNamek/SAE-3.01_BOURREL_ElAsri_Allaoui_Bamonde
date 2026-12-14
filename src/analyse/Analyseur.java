package analyse;

import java.io.File;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;

public class Analyseur {

    private List<Class<?>> entites;

    public Analyseur() {
        this.entites = new ArrayList<Class<?>>();
    }


    public List<Class<?>> analyserPackage(File dossier, String nomPackage) throws ClassNotFoundException {
        this.entites.clear();
        if (dossier == null || !dossier.exists() || !dossier.isDirectory()) {
            throw new IllegalArgumentException("Dossier invalide");
        }
        File dossierPackage;
        if (nomPackage == null || nomPackage.isEmpty()) {
            dossierPackage = dossier;
        } else {
            String chemin = nomPackage.replace('.', File.separatorChar);
            dossierPackage = new File(dossier, chemin);
        }

        if (!dossierPackage.exists() || !dossierPackage.isDirectory()) {
            throw new IllegalArgumentException("Package introuvable");
        }

        File[] fichiers = dossierPackage.listFiles();
        if (fichiers == null) {
            return new ArrayList<Class<?>>();
        }

        for (int i = 0; i < fichiers.length; i++) {
            File fichier = fichiers[i];
            String nomFichier = fichier.getName();

            if (fichier.isFile() && nomFichier.endsWith(".class") && !nomFichier.contains("$")) {
                String nomSimple = nomFichier.substring(0, nomFichier.length() - 6);
                String nomComplet;
                if (nomPackage == null || nomPackage.isEmpty()) {
                    nomComplet = nomSimple;
                } else {
                    nomComplet = nomPackage + "." + nomSimple;
                }
                Class<?> classeChargee = Class.forName(nomComplet);
                this.entites.add(classeChargee);
            }
        }

        return new ArrayList<Class<?>>(this.entites);
    }


    public List<Class<?>> getClasses() {
        List<Class<?>> classes = new ArrayList<Class<?>>();
        for (Class<?> c : this.entites) {
            if (!c.isInterface()) {
                classes.add(c);
            }
        }
        return classes;
    }


    public List<Class<?>> getInterfaces() {
        List<Class<?>> interfaces = new ArrayList<Class<?>>();
        for (Class<?> c : this.entites) {
            if (c.isInterface()) {
                interfaces.add(c);
            }
        }
        return interfaces;
    }

    public List<Field> getAttributs(Class<?> c) {
        if (c == null) {
            throw new IllegalArgumentException("La classe ne peut pas etre null");
        }
        List<Field> attributs = new ArrayList<Field>();
        Field[] tabAttributs = c.getDeclaredFields();
        for (Field f : tabAttributs) {
            attributs.add(f);
        }
        return attributs;
    }

    public List<Method> getMethodes(Class<?> c) {
        if (c == null) {
            throw new IllegalArgumentException("La classe ne peut pas etre null");
        }
        List<Method> methodes = new ArrayList<Method>();
        Method[] tabMethodes = c.getDeclaredMethods();
        for (Method m : tabMethodes) {
            methodes.add(m);
        }
        return methodes;
    }

    public ArrayList<Constructor<?>> getConstructeurs(Class<?> c) {
        if (c == null) {
            throw new IllegalArgumentException("La classe ne peut pas etre null");
        }
        ArrayList<Constructor<?>> constructeurs = new ArrayList<Constructor<?>>();
        Constructor<?>[] tabConstructeurs = c.getDeclaredConstructors();
        for (Constructor<?> cons : tabConstructeurs) {
            constructeurs.add(cons);
        }
        return constructeurs;
    }

    public String getVisibilite(int att) {
        if (Modifier.isPublic(att)) {
            return "public";
        }
        if (Modifier.isPrivate(att)) {
            return "private";
        }
        if (Modifier.isProtected(att)) {
            return "protected";
        }
        return "package";
    }
}