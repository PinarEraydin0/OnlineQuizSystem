
package onlinequizsystem;

import java.io.*;

public class FileManager {

    private static final String USER_FILE = "users.dat";
    private static final String QUIZ_FILE = "quizzes.dat";
    private static final String SCORE_FILE = "scores.dat";

    public static void saveUsers(UserManager manager) {
        saveObject(manager, USER_FILE);
    }

    public static void saveQuizzes(QuizManager manager) {
        saveObject(manager, QUIZ_FILE);
    }

    public static void saveScores(ScoreManager manager) {
        saveObject(manager, SCORE_FILE);
    }

    private static void saveObject(Object object, String filename) {

        try (ObjectOutputStream output =
                new ObjectOutputStream(
                        new FileOutputStream(filename))) {

            output.writeObject(object);

        } catch (IOException e) {
            System.out.println("Error saving " + filename);
            e.printStackTrace();
        }
    }

    public static UserManager loadUsers() {
        Object object = loadObject(USER_FILE);

        if (object instanceof UserManager) {
            return (UserManager) object;
        }

        return new UserManager();
    }

    public static QuizManager loadQuizzes() {
        Object object = loadObject(QUIZ_FILE);

        if (object instanceof QuizManager) {
            return (QuizManager) object;
        }

        return new QuizManager();
    }

    public static ScoreManager loadScores() {
        Object object = loadObject(SCORE_FILE);

        if (object instanceof ScoreManager) {
            return (ScoreManager) object;
        }

        return new ScoreManager();
    }

    private static Object loadObject(String filename) {

        File file = new File(filename);

        if (!file.exists()) {
            return null;
        }

        try (ObjectInputStream input =
                new ObjectInputStream(
                        new FileInputStream(file))) {

            return input.readObject();

        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading " + filename);
            e.printStackTrace();
        }

        return null;
    }
}
