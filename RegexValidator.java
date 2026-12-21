import java.util.regex.Pattern;

public class RegexValidator implements Processor {
    private final Pattern pattern;

    public RegexValidator(String regex) {
        // CASE_INSENSITIVE : la regex de l'énoncé est en majuscules
        // alors que le pipeline met l'email en minuscules
        this.pattern = Pattern.compile(regex, Pattern.CASE_INSENSITIVE);
    }

    public String process(String input) {
        if (!pattern.matcher(input).matches()) {
            throw new IllegalArgumentException("Format invalide : " + input);
        }
        return input;
    }
}
