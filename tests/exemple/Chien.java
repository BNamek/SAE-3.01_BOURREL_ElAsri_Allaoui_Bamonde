package exemple;

public class Chien extends Animal implements Mangeur {
    private String race;

    public Chien(String nom, String race) {
        super(nom);
        this.race = race;
    }

    public void manger() {
    }

    public void aboyer() {
    }
}