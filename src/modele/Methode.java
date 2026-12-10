package modele;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

public class Methode {
    private String nom, typeDeRetour;
    private Visibilite visibilite;
    private List<Parametre> parametres;

    public Methode(String n, String t, Visibilite v){
        this.nom = n;
        this.typeDeRetour = t;
        this.visibilite = v;
        this.parametres = new ArrayList<>();
    }

    public void ajouterParametre(Parametre p){
        this.parametres.add(p);
    }

    public String getNom() {
        return this.nom;
    }

    public String getTypeDeRetour(){
        return this.typeDeRetour;
    }

    public Visibilite getVisibilite() {
        return this.visibilite;
    }

    public List<Parametre> getParametres() {
        return this.parametres;
    }
}
