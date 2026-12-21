// enlève tous les espaces, même ceux au milieu
public class RemoveSpacesProcessor implements Processor {
    public String process(String input) {
        return input.replaceAll("\\s+", "");
    }
}
