
package onlinequizsystem;

import java.io.Serializable;
import java.util.HashMap;

public class UserManager implements Serializable {

    private HashMap<String, User> users = new HashMap<>();

    public UserManager() {
        users.put("admin",
                new User("admin", "admin123", "ADMIN"));
    }

    public boolean register(String username, String password) {

        if (username == null || username.trim().isEmpty()
                || password == null || password.isEmpty()) {
            return false;
        }

        if (users.containsKey(username)) {
            return false;
        }

        users.put(username,
                new User(username, password, "STUDENT"));

        return true;
    }

    public User login(String username, String password) {

        User user = users.get(username);

        if (user != null && user.getPassword().equals(password)) {
            return user;
        }

        return null;
    }
}
