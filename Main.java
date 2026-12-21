public class Main {
    public static void main(String[] args) {
        Processor pipeline = new EmailPipelineBuilder()
                .notEmpty()
                .trim()
                .toLowercase()
                .removeSpaces()
                .regex("^[A-Z0-9._%+-]+@[A-Z0-9.-]+\\.[A-Z]{2,}$")
                .build();

        System.out.println(pipeline.process(" TEST .email@ example.com "));

        // test d'un cas d'erreur
        try {
            pipeline.process("   ");
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}
