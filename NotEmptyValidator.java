public class NotEmptyValidator implements Processor {
    public String process(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("La chaîne est vide");
        }
        return input;
    }
}
