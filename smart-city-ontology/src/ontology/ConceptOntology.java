package ontology;

import org.semanticweb.owlapi.apibinding.OWLManager;
import org.semanticweb.owlapi.model.*;
import java.io.File;

public class ConceptOntology {
    public static void loadOntology() {
        try {
            OWLOntologyManager manager = OWLManager.createOWLOntologyManager();
            File file = new File("resources/ontology.owl");
            OWLOntology ontology = manager.loadOntologyFromOntologyDocument(file);
            System.out.println("Ontology loaded: " + ontology.getOntologyID());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}