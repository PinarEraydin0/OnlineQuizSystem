
package onlinequizsystem;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class QuizAttempt {

    private Quiz quiz;
    private String username;

    public QuizAttempt(Quiz quiz, String username) {
        this.quiz = quiz;
        this.username = username;
    }

    public int startQuiz(Scanner scanner) {

        ArrayList<Question> randomQuestions =
                new ArrayList<>(quiz.getQuestions());

        Collections.shuffle(randomQuestions);

        int score = 0;

        System.out.println("\nQuiz: " + quiz.getTitle());

        for (int i = 0; i < randomQuestions.size(); i++) {

            Question question = randomQuestions.get(i);

            System.out.println("\n" + (i + 1) + ". "
                    + question.getQuestionText());

            String[] options = question.getOptions();

            for (int j = 0; j < options.length; j++) {
                System.out.println((j + 1) + ". " + options[j]);
            }

            int answer = readAnswer(scanner);

            if (question.checkAnswer(answer)) {
                System.out.println("Correct!");
                score++;
            } else {
                System.out.println("Wrong!");
            }
        }

        int total = randomQuestions.size();

        int percentage = total == 0
                ? 0 : score * 100 / total;

        System.out.println("\nQuiz Completed!");
        System.out.println("User: " + username);
        System.out.println("Score: " + score + "/" + total);
        System.out.println("Percentage: " + percentage + "%");

        return percentage;
    }

    private int readAnswer(Scanner scanner) {

        while (true) {

            System.out.print("Your answer (1-4): ");

            try {
                int answer = Integer.parseInt(scanner.nextLine());

                if (answer >= 1 && answer <= 4) {
                    return answer;
                }

            } catch (NumberFormatException e) {
                // Invalid input
            }

            System.out.println("Please enter a number between 1 and 4.");
        }
    }
}
