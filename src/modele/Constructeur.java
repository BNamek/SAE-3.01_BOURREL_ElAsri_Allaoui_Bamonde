package modele;

import java.util.ArrayList;
import java.util.List;

public class Constructeur {
    private Visibilite visibilite;
    private List<Parametre> parametres;

    public Constructeur(Visibilite v){
        this.visibilite = v;
        this.parametres = new ArrayList<>();
    }

    public void ajouterParametre(Parametre p){
        this.parametres.add(p);
    }

    public Visibilite getVisibilite(){
        return this.visibilite;
    }

    public List<Parametre> getParametres() {
        return this.parametres;
    }
}
