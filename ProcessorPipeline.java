import java.util.ArrayList;
import java.util.List;

// Le Composite : c'est un Processor qui contient d'autres Processors
public class ProcessorPipeline implements Processor {
    private final List<Processor> etapes = new ArrayList<>();

    public void add(Processor p) {
        etapes.add(p);
    }

    public String process(String input) {
        String resultat = input;
        // l'ordre d'ajout est important !
        for (Processor p : etapes) {
            resultat = p.process(resultat);
        }
        return resultat;
    }
}
