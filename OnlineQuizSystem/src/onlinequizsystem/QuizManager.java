
package onlinequizsystem;

import java.io.Serializable;
import java.util.HashMap;

public class QuizManager implements Serializable {

    private HashMap<Integer, Quiz> quizzes = new HashMap<>();

    private int nextId = 1;

    public Quiz createQuiz(String title) {

        Quiz quiz = new Quiz(nextId, title);

        quizzes.put(nextId, quiz);

        nextId++;

        return quiz;
    }

    public boolean updateQuiz(int id, String newTitle) {

        Quiz quiz = quizzes.get(id);

        if (quiz == null) {
            return false;
        }

        quiz.setTitle(newTitle);

        return true;
    }

    public boolean deleteQuiz(int id) {
        return quizzes.remove(id) != null;
    }

    public Quiz getQuiz(int id) {
        return quizzes.get(id);
    }

    public HashMap<Integer, Quiz> getAllQuizzes() {
        return quizzes;
    }
}
