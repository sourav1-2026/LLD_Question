package LLD_question.Inventory_Management.User_Service;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.Base64;

// Abstract Base Class
public abstract class User {
    private String userId;
    private String username;
    private String hashedPassword;
    private String salt;
    private Role role;
    private AccountStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime lastLogin;

    public User(String userId, String username, String password, Role role) {
        this.userId = userId;
        this.username = username;
        this.salt = generateSalt();
        this.hashedPassword = hashPassword(password, this.salt);
        this.role = role;
        this.status = AccountStatus.ACTIVE;
        this.createdAt = LocalDateTime.now();
    }

    // Common methods for all users
    public abstract boolean hasPermission(String permission);

    public boolean verifyPassword(String password) {
//        based on the username first fetch the user
//        then only call this method to verify the password, Since without username we cannot fetch the salt
        return this.hashedPassword.equals(hashPassword(password, this.salt));
    }

    public void updateLastLogin() {
        this.lastLogin = LocalDateTime.now();
    }

    // Getters and Setters
    public String getUserId() { return userId; }
    public String getUsername() { return username; }
    public Role getRole() { return role; }
    public AccountStatus getStatus() { return status; }
    public void setStatus(AccountStatus status) { this.status = status; }
    public LocalDateTime getLastLogin() { return lastLogin; }

    // Password hashing utilities
    private String generateSalt() {
        SecureRandom random = new SecureRandom();
        byte[] salt = new byte[16];
        random.nextBytes(salt);
        return Base64.getEncoder().encodeToString(salt);
    }

    private String hashPassword(String password, String salt) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            md.update(salt.getBytes());
            byte[] hashedPassword = md.digest(password.getBytes());
            return Base64.getEncoder().encodeToString(hashedPassword);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Error hashing password", e);
        }
    }
}
