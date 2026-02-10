package pachet;

import java.util.HashMap;
import java.util.Map;

public class AuthSystem {
    private static Map<String, User> users = new HashMap<>();

    static {
        users.put("admin", new User("admin", "admin123", "ADMIN"));
        users.put("user", new User("user", "user123", "USER"));
    }

    public static User login(String username, String password) {
        User user = users.get(username);
        if (user != null && user.getPassword().equals(password)) {
            return user;
        }
        return null;
    }

    public static void addUser(String username, String password, String role) {
        users.put(username, new User(username, password, role));
    }
}