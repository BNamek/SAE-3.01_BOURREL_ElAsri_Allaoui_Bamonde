package export;

import modele.*;
import java.util.List;

public class AdaptateurPlantUML {

    public String genererCodePlantUML(List<ClasseRepresentee> classes, List<Relation> relations) {
        String res = "@startuml\n\n";

        for (ClasseRepresentee c : classes) {
            res += convertirNature(c.getNature()) + " " + c.getNom() + " {\n";

            for (Attribut a : c.getAttributs()) {
                res += "  " + convertirVisibilite(a.getVisibilite());
                res += a.getNom() + " : " + a.getType() + "\n";
            }

            String nomSimple = extraireNomSimple(c.getNom());
            for (Constructeur cons : c.getConstructeurs()) {
                res += "  " + convertirVisibilite(cons.getVisibilite());
                res += nomSimple + "(" + formaterParametres(cons.getParametres()) + ")\n";
            }

            for (Methode m : c.getMethodes()) {
                res += "  " + convertirVisibilite(m.getVisibilite());
                res += m.getNom() + "(" + formaterParametres(m.getParametres());
                res += ") : " + m.getTypeDeRetour() + "\n";
            }
            res += "}\n\n";
        }

        for (Relation r : relations) {
            res += r.getSource().getNom() + " ";
            res += convertirRelation(r.getNature()) + " ";
            res += r.getCible().getNom() + "\n";
        }

        res += "\n@enduml";
        return res;
    }

    private String convertirNature(NatureClasse nature) {
        if (nature == NatureClasse.INTERFACE) {
            return "interface";
        } else if (nature == NatureClasse.CLASSE_ABSTRAITE) {
            return "abstract class";
        }
        return "class";
    }

    private String convertirVisibilite(Visibilite visibilite) {
        if (visibilite == Visibilite.PUBLIC) {
            return "+";
        } else if (visibilite == Visibilite.PRIVATE) {
            return "-";
        } else if (visibilite == Visibilite.PROTECTED) {
            return "#";
        }
        return "~";
    }

    private String convertirRelation(NatureRelation nature) {
        if (nature == NatureRelation.HERITAGE) {
            return "--|>";
        } else if (nature == NatureRelation.IMPLEMENTATION) {
            return "..|>";
        }
        return "-->";
    }

    private String formaterParametres(List<Parametre> parametres) {
        String res = "";
        for (int i = 0; i < parametres.size(); i++) {
            Parametre p = parametres.get(i);
            res += p.getNom() + " : " + p.getType();
            if (i < parametres.size() - 1) {
                res += ", ";
            }
        }
        return res;
    }

    private String extraireNomSimple(String nomComplet) {
        int dernierPoint = nomComplet.lastIndexOf('.');
        if (dernierPoint != -1) {
            return nomComplet.substring(dernierPoint + 1);
        }
        return nomComplet;
    }
}