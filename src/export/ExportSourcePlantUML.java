package export;

import modele.ClasseRepresentee;
import modele.Relation;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class ExportSourcePlantUML implements ExportDiagramme {

    private AdaptateurPlantUML adaptateur;

    public ExportSourcePlantUML() {
        this.adaptateur = new AdaptateurPlantUML();
    }

    @Override
    public void exporter(List<ClasseRepresentee> classes, List<Relation> relations, File fichierDestination) throws IOException {
        String codePlantUML = this.adaptateur.genererCodePlantUML(classes, relations);
        BufferedWriter fichier = new BufferedWriter(new FileWriter(fichierDestination));
        fichier.write(codePlantUML);
        fichier.close();
    }
}