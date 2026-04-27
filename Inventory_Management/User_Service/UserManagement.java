package LLD_question.Inventory_Management.User_Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UserManagement {
    private List<User> users;
    private Map<String, Integer> failedLoginAttempts;

    public UserManagement() {
        this.users = new ArrayList<>();
        this.failedLoginAttempts = new HashMap<>();
        // Create default admin user
        createDefaultAdmin();
    }

    public boolean createUser(String userId, String username, String password, Role role) {
        // Check if username already exists
        if (getUserByUsername(username) != null) {
            return false;
        }

        User newUser = switch(role) {
            case ADMIN -> new Admin(userId, username, password);
            case MANAGER -> new Manager(userId, username, password);
            case WAREHOUSE_STAFF -> new WarehouseStaff(userId, username, password);
            case CASHIER -> new Cashier(userId, username, password);
        };

        users.add(newUser);
        return true;
    }

    public boolean modifyUser(String userId, String newUsername, AccountStatus newStatus) {
        User user = getUserById(userId);
        if (user != null) {
            // In real implementation, we would have setters for username
            user.setStatus(newStatus);
            return true;
        }
        return false;
    }

    public boolean deactivateUser(String userId) {
        User user = getUserById(userId);
        if (user != null) {
            user.setStatus(AccountStatus.INACTIVE);
            return true;
        }
        return false;
    }

    // User retrieval methods
    public User getUserById(String userId) {
        return users.stream()
                .filter(user -> user.getUserId().equals(userId))
                .findFirst()
                .orElse(null);
    }


    public User getUserByUsername(String username) {
        return users.stream()
                .filter(user -> user.getUsername().equals(username))
                .findFirst()
                .orElse(null);
    }

    public List<User> getUsersByRole(Role role) {
        return users.stream()
                .filter(user -> user.getRole() == role)
                .toList();
    }

    private void createDefaultAdmin() {
        createUser("ADMIN001", "admin", "admin123", Role.ADMIN);
    }

    public List<User> getAllUsers() {
        return new ArrayList<>(users);
    }

}
