import java.util.ArrayList;
import java.util.List;

public class EmailPipelineBuilder {
    private final List<Processor> etapes = new ArrayList<>();

    private EmailPipelineBuilder ajouter(Processor p) {
        etapes.add(p);
        return this;
    }

    public EmailPipelineBuilder notEmpty()     { return ajouter(new NotEmptyValidator()); }
    public EmailPipelineBuilder trim()         { return ajouter(new TrimProcessor()); }
    public EmailPipelineBuilder toLowercase()  { return ajouter(new LowercaseProcessor()); }
    public EmailPipelineBuilder toUpperCase()  { return ajouter(new UppercaseProcessor()); }
    public EmailPipelineBuilder removeSpaces() { return ajouter(new RemoveSpacesProcessor()); }
    public EmailPipelineBuilder regex(String r) { return ajouter(new RegexValidator(r)); }

    public Processor build() {
        ProcessorPipeline pipeline = new ProcessorPipeline();
        etapes.forEach(pipeline::add);
        return pipeline;
    }
}
