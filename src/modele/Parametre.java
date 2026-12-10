package modele;

import java.lang.reflect.Parameter;

public class Parametre {
    private String nom,type;

    public Parametre (String n, String t){
        this.nom = n;
        this.type = t;
    }

    public String getType() {
        return type;
    }

    public String getNom() {
        return nom;
    }
}
