public class Main {
    public static void main(String[] args) {
        QuestionService service = new QuestionService();
        service.createQuestions();
        System.out.println("\n--- Quiz Started ---");
        service.displayQuestions();
        service.displayScore();
    }
}