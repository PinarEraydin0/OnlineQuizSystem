
package onlinequizsystem;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;

public class ScoreManager implements Serializable {

    private HashMap<String, ArrayList<Integer>> scores =
            new HashMap<>();

    private ScoreTree scoreTree = new ScoreTree();

    public void addScore(String username, int score) {

        scores.putIfAbsent(username, new ArrayList<>());

        scores.get(username).add(score);

        scoreTree.insert(score);
    }

    public void showScores(String username) {

        ArrayList<Integer> userScores = scores.get(username);

        if (userScores == null || userScores.isEmpty()) {
            System.out.println("No scores found.");
            return;
        }

        System.out.println("\nYour Quiz History:");

        int total = 0;

        for (int i = 0; i < userScores.size(); i++) {

            System.out.println("Attempt " + (i + 1)
                    + ": " + userScores.get(i) + "%");

            total += userScores.get(i);
        }

        double average = (double) total / userScores.size();

        System.out.println("Average Score: " + average + "%");
    }

    public void showAllSortedScores() {
        scoreTree.displayScores();
    }

    public boolean searchScore(int score) {
        return scoreTree.search(score);
    }
}
