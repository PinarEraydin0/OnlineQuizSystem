
package onlinequizsystem;

import java.util.Scanner;

public class Main {

    private static Scanner scanner = new Scanner(System.in);

    private static UserManager userManager = FileManager.loadUsers();
    private static QuizManager quizManager = FileManager.loadQuizzes();
    private static ScoreManager scoreManager = FileManager.loadScores();

    public static void main(String[] args) {

        boolean running = true;

        while (running) {

            System.out.println("\n============================");
            System.out.println("      ONLINE QUIZ SYSTEM");
            System.out.println("============================");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");

            int choice = readInt("Select: ");

            switch (choice) {

                case 1:
                    register();
                    break;

                case 2:
                    login();
                    break;

                case 3:
                    saveAll();
                    running = false;
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }

        scanner.close();
    }

    private static void register() {

        System.out.print("Username: ");
        String username = scanner.nextLine();

        System.out.print("Password: ");
        String password = scanner.nextLine();

        if (userManager.register(username, password)) {
            saveAll();
            System.out.println("Registration successful!");
        } else {
            System.out.println("Registration failed!");
        }
    }

    private static void login() {

        System.out.print("Username: ");
        String username = scanner.nextLine();

        System.out.print("Password: ");
        String password = scanner.nextLine();

        User user = userManager.login(username, password);

        if (user == null) {
            System.out.println("Invalid username or password!");
            return;
        }

        System.out.println("Welcome, " + user.getUsername());

        if (user.getRole().equals("ADMIN")) {
            adminMenu();
        } else {
            studentMenu(user);
        }
    }

    private static void adminMenu() {

        boolean active = true;

        while (active) {

            System.out.println("\n===== ADMIN MENU =====");
            System.out.println("1. Create Quiz");
            System.out.println("2. Update Quiz");
            System.out.println("3. Delete Quiz");
            System.out.println("4. Add Question");
            System.out.println("5. Update Question");
            System.out.println("6. Delete Question");
            System.out.println("7. View Quizzes");
            System.out.println("8. View All Scores (BST)");
            System.out.println("9. Logout");

            int choice = readInt("Select: ");

            switch (choice) {

                case 1:
                    createQuiz();
                    break;

                case 2:
                    updateQuiz();
                    break;

                case 3:
                    deleteQuiz();
                    break;

                case 4:
                    addQuestion();
                    break;

                case 5:
                    updateQuestion();
                    break;

                case 6:
                    deleteQuestion();
                    break;

                case 7:
                    viewQuizzes();
                    break;

                case 8:
                    scoreManager.showAllSortedScores();
                    break;

                case 9:
                    active = false;
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private static void studentMenu(User user) {

        boolean active = true;

        while (active) {

            System.out.println("\n===== STUDENT MENU =====");
            System.out.println("1. Take a Quiz");
            System.out.println("2. View My Scores");
            System.out.println("3. View Performance");
            System.out.println("4. Logout");

            int choice = readInt("Select: ");

            switch (choice) {

                case 1:
                    takeQuiz(user);
                    break;

                case 2:
                    scoreManager.showScores(user.getUsername());
                    break;

                case 3:
                    scoreManager.showScores(user.getUsername());
                    break;

                case 4:
                    active = false;
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private static void createQuiz() {

        System.out.print("Enter quiz title: ");
        String title = scanner.nextLine();

        if (title.trim().isEmpty()) {
            System.out.println("Title cannot be empty!");
            return;
        }

        Quiz quiz = quizManager.createQuiz(title);

        saveAll();

        System.out.println("Quiz created successfully!");
        System.out.println("Quiz ID: " + quiz.getQuizId());
    }

    private static void updateQuiz() {

        viewQuizzes();

        int id = readInt("Enter Quiz ID: ");

        System.out.print("New quiz title: ");
        String title = scanner.nextLine();

        if (title.trim().isEmpty()) {
            System.out.println("Title cannot be empty!");
            return;
        }

        if (quizManager.updateQuiz(id, title)) {
            saveAll();
            System.out.println("Quiz updated!");
        } else {
            System.out.println("Quiz not found!");
        }
    }

    private static void deleteQuiz() {

        viewQuizzes();

        int id = readInt("Enter Quiz ID to delete: ");

        if (quizManager.deleteQuiz(id)) {
            saveAll();
            System.out.println("Quiz deleted!");
        } else {
            System.out.println("Quiz not found!");
        }
    }

    private static void addQuestion() {

        viewQuizzes();

        int id = readInt("Enter Quiz ID: ");

        Quiz quiz = quizManager.getQuiz(id);

        if (quiz == null) {
            System.out.println("Quiz not found!");
            return;
        }

        Question question = createQuestion();

        quiz.addQuestion(question);

        saveAll();

        System.out.println("Question added!");
    }

    private static void updateQuestion() {

        viewQuizzes();

        int id = readInt("Enter Quiz ID: ");

        Quiz quiz = quizManager.getQuiz(id);

        if (quiz == null) {
            System.out.println("Quiz not found!");
            return;
        }

        showQuestions(quiz);

        int index = readInt("Enter question number: ") - 1;

        Question question = createQuestion();

        if (quiz.updateQuestion(index, question)) {
            saveAll();
            System.out.println("Question updated!");
        } else {
            System.out.println("Invalid question number!");
        }
    }

    private static void deleteQuestion() {

        viewQuizzes();

        int id = readInt("Enter Quiz ID: ");

        Quiz quiz = quizManager.getQuiz(id);

        if (quiz == null) {
            System.out.println("Quiz not found!");
            return;
        }

        showQuestions(quiz);

        int index = readInt("Enter question number: ") - 1;

        if (quiz.deleteQuestion(index)) {
            saveAll();
            System.out.println("Question deleted!");
        } else {
            System.out.println("Invalid question number!");
        }
    }

    private static Question createQuestion() {

        System.out.print("Enter question: ");
        String text = scanner.nextLine();

        String[] options = new String[4];

        for (int i = 0; i < 4; i++) {
            System.out.print("Option " + (i + 1) + ": ");
            options[i] = scanner.nextLine();
        }

        int correct = readInt("Correct answer (1-4): ");

        while (correct < 1 || correct > 4) {
            System.out.println("Enter a number between 1 and 4.");
            correct = readInt("Correct answer: ");
        }

        return new Question(text, options, correct);
    }

    private static void viewQuizzes() {

        System.out.println("\n===== AVAILABLE QUIZZES =====");

        if (quizManager.getAllQuizzes().isEmpty()) {
            System.out.println("No quizzes available.");
            return;
        }

        for (Quiz quiz : quizManager.getAllQuizzes().values()) {
            System.out.println(
                    "ID: " + quiz.getQuizId()
                    + " | Title: " + quiz.getTitle()
                    + " | Questions: " + quiz.getQuestions().size()
            );
        }
    }

    private static void showQuestions(Quiz quiz) {

        System.out.println("\n===== QUESTIONS =====");

        for (int i = 0; i < quiz.getQuestions().size(); i++) {
            System.out.println(
                    (i + 1) + ". "
                    + quiz.getQuestions().get(i).getQuestionText()
            );
        }
    }

    private static void takeQuiz(User user) {

        viewQuizzes();

        int id = readInt("Enter Quiz ID: ");

        Quiz quiz = quizManager.getQuiz(id);

        if (quiz == null) {
            System.out.println("Quiz not found!");
            return;
        }

        if (quiz.getQuestions().isEmpty()) {
            System.out.println("This quiz has no questions!");
            return;
        }

        QuizAttempt attempt =
                new QuizAttempt(quiz, user.getUsername());

        int score = attempt.startQuiz(scanner);

        scoreManager.addScore(user.getUsername(), score);

        saveAll();
    }

    private static int readInt(String message) {

        while (true) {

            System.out.print(message);

            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
            }
        }
    }

    private static void saveAll() {

        FileManager.saveUsers(userManager);
        FileManager.saveQuizzes(quizManager);
        FileManager.saveScores(scoreManager);
    }
}
