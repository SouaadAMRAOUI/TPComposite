// enlève les espaces au début et à la fin
public class TrimProcessor implements Processor {
    public String process(String input) {
        return input.trim();
    }
}
