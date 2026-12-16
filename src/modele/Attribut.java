package modele;

public class Attribut {
    private String nom,type;
    private Visibilite visibilite;
    private NatureType natureType;

    public Attribut(String n, String t, Visibilite v){
        this.nom = n;
        this.type = t;
        this.visibilite = v;
    }

    public String getNom() {
        return nom;
    }

    public String getType() {
        return type;
    }

    public Visibilite getVisibilite() {
        return visibilite;
    }

    public NatureType getNatureType(){
        return this.natureType;
    }

    public void setNatureType(NatureType nt){
        this.natureType = nt;
    }

    public String toString(){
        String res = "";
        if (this.visibilite==Visibilite.PUBLIC){
            res += " + "+this.nom+" : "+this.type;
        } else if (this.visibilite==Visibilite.PRIVATE){
            res += " - "+this.nom+" : "+this.type;
        } else if (this.visibilite==Visibilite.PROTECTED){
            res += " # "+this.nom+" : "+this.type;
        }
        return res;
    }
}
