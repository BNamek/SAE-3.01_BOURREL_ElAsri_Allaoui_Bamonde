package modele;

import java.util.ArrayList;
import java.util.List;

public class GestionnaireRelations {
    // Stocke les liens détectés entre les classes et les interfaces.
    private List<Relation> relations = new ArrayList<>();
    private final List<Observateur> observateurs = new ArrayList<>();

    public void remplacerRelations(List<Relation> nouvellesRelations) {
        this.relations = new ArrayList<>(nouvellesRelations);
        notifierObservateurs();
    }

    public void ajouterObservateur(Observateur observateur) {
        if (!observateurs.contains(observateur)) {
            observateurs.add(observateur);
        }
    }

    private void notifierObservateurs() {
        for (Observateur observateur : List.copyOf(observateurs)) {
            observateur.actualiser();
        }
    }

    public void supprimerObservateur(Observateur observateur) {
        observateurs.remove(observateur);
    }

    // GETERS
    public List<Relation> getRelations() {
        return List.copyOf(relations);
    }
}