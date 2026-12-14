package modele;

public class Relation {
    // La source, la cible et le type de lien sont définis à la création de la relation
    private final ClasseRepresentee source;
    private final ClasseRepresentee cible;
    private final NatureRelation nature;


    public Relation(ClasseRepresentee s, ClasseRepresentee c, NatureRelation n) {
        this.source = s;
        this.cible = c;
        this.nature = n;
    }

    // Getters

    public ClasseRepresentee getSource() {
        return source;
    }

    public NatureRelation getNature() {
        return nature;
    }

    public ClasseRepresentee getCible() {
        return cible;
    }
}
