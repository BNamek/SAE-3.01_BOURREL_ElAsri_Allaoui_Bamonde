package modele;


import java.util.ArrayList;
import java.util.List;
import java.util.zip.CheckedOutputStream;


public class ClasseRepresentee {
    private String nom;
    private NatureClasse nature;
    private Visibilite visibilite;
    private List<Attribut> attributs;
    private List<Methode> methodes;
    private List<Constructeur> constructeurs;


    public ClasseRepresentee(String n,NatureClasse natCla,Visibilite v){
        this.nom = n;
        this.nature = natCla;
        this.visibilite = v;
        this.attributs = new ArrayList<>();
        this.methodes = new ArrayList<>();
        this.constructeurs = new ArrayList<>();
    }


    public void ajouterAttribut(Attribut a){
        this.attributs.add(a);
    }


    public void ajouterMethode(Methode m){
        this.methodes.add(m);
    }


    public void ajouterConstructeur(Constructeur c){
        this.constructeurs.add(c);
    }


    public String getNom() {
        return nom;
    }


    public NatureClasse getNature() {
        return nature;
    }


    public Visibilite getVisibilite() {
        return visibilite;
    }


    public List<Attribut> getAttributs() {
        return attributs;
    }


    public List<Methode> getMethodes() {
        return methodes;
    }


    public List<Constructeur> getConstructeurs() {
        return constructeurs;
    }
}
