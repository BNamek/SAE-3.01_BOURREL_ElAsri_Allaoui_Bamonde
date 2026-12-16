package export;

import modele.ClasseRepresentee;
import modele.Relation;
import java.io.File;
import java.io.IOException;
import java.util.List;

public interface ExportDiagramme {

    void exporter(List<ClasseRepresentee> classes, List<Relation> relations, File fichierDestination) throws IOException;

}
