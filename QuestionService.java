import java.util.Scanner;

public class QuestionService {
    private Scanner sc = new Scanner(System.in);
    private Question[] questions;
    private int score = 0;
    private int numberOfQuestions;

    public void createQuestions() {
        System.out.print("Enter the number of questions you want to create: ");
        numberOfQuestions = sc.nextInt();
        sc.nextLine(); // consume newline

        questions = new Question[numberOfQuestions];

        for (int i = 0; i < numberOfQuestions; i++) {
            System.out.println("\n--- Creating Question " + (i + 1) + " ---");
            System.out.print("Enter question ID: ");
            int qId = sc.nextInt();
            sc.nextLine(); // consume newline

            System.out.print("Enter question text: ");
            String questionText = sc.nextLine();

            System.out.print("Enter option 1: ");
            String opt1 = sc.nextLine();
            System.out.print("Enter option 2: ");
            String opt2 = sc.nextLine();
            System.out.print("Enter option 3: ");
            String opt3 = sc.nextLine();
            System.out.print("Enter option 4: ");
            String opt4 = sc.nextLine();

            System.out.print("Enter correct answer: ");
            String ans = sc.nextLine();

            questions[i] = new Question(qId, questionText, opt1, opt2, opt3, opt4, ans);
        }
    }

    public void displayQuestions() {
        for (Question q : questions) {
            System.out.println("\n" + q.getId() + ". " + q.getQuestionText());
            System.out.println("A) " + q.getOpt1());
            System.out.println("B) " + q.getOpt2());
            System.out.println("C) " + q.getOpt3());
            System.out.println("D) " + q.getOpt4());

            System.out.print("Enter your answer: ");
            String ans = sc.nextLine().trim();

            if (q.getAnswer().equalsIgnoreCase(ans)) {
                System.out.println(" Correct!");
                score++;
            } else {
                System.out.println(" Wrong! Correct answer is: " + q.getAnswer());
            }
        }
    }

    public void displayScore() {
        System.out.println("\nYour final score is: " + score + "/" + numberOfQuestions);
    }
}
