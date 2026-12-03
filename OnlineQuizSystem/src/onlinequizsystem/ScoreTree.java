
package onlinequizsystem;

import java.io.Serializable;

public class ScoreTree implements Serializable {

    private class Node implements Serializable {

        int score;
        Node left;
        Node right;

        Node(int score) {
            this.score = score;
        }
    }

    private Node root;

    public void insert(int score) {
        root = insertNode(root, score);
    }

    private Node insertNode(Node current, int score) {

        if (current == null) {
            return new Node(score);
        }

        if (score < current.score) {
            current.left = insertNode(current.left, score);
        } else {
            current.right = insertNode(current.right, score);
        }

        return current;
    }

    public void displayScores() {
        System.out.println("Scores in ascending order:");
        inorder(root);
    }

    private void inorder(Node current) {

        if (current != null) {
            inorder(current.left);
            System.out.println(current.score + "%");
            inorder(current.right);
        }
    }

    public boolean search(int score) {
        return searchNode(root, score);
    }

    private boolean searchNode(Node current, int score) {

        if (current == null) {
            return false;
        }

        if (current.score == score) {
            return true;
        }

        if (score < current.score) {
            return searchNode(current.left, score);
        }

        return searchNode(current.right, score);
    }
}
