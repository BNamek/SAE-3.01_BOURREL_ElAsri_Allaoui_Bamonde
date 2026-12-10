package modele;

public class Attribut {
    private String nom,type;
    private Visibilite visibilite;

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

    public String toString(){
        String res = "";
        if (this.visibilite==Visibilite.PUBLIC){
            res += " + "+this.nom+" : "+this.type;
        } else if (this.visibilite==Visibilite.PRIVATE){
            res += " - "+this.nom+" : "+this.type;
        } else if (this.visibilite==Visibilite.PROTECTED){
            res += " # "+this.nom+" : "+this.type;
        }else {
            res += " ~ "+this.nom+" : "+this.type;
        }
        return res;
    }
}
