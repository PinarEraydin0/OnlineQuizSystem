
package onlinequizsystem;

import java.io.Serializable;
import java.util.ArrayList;

public class Quiz implements Serializable {

    private int quizId;
    private String title;
    private ArrayList<Question> questions;

    public Quiz(int quizId, String title) {
        this.quizId = quizId;
        this.title = title;
        this.questions = new ArrayList<>();
    }

    public int getQuizId() {
        return quizId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public ArrayList<Question> getQuestions() {
        return questions;
    }

    public void addQuestion(Question question) {
        questions.add(question);
    }

    public boolean updateQuestion(int index, Question question) {

        if (index >= 0 && index < questions.size()) {
            questions.set(index, question);
            return true;
        }

        return false;
    }

    public boolean deleteQuestion(int index) {

        if (index >= 0 && index < questions.size()) {
            questions.remove(index);
            return true;
        }

        return false;
    }
}
