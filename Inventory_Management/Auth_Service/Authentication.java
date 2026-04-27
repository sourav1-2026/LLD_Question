package LLD_question.Inventory_Management.Auth_Service;

import LLD_question.Inventory_Management.User_Service.AccountStatus;
import LLD_question.Inventory_Management.User_Service.User;
import LLD_question.Inventory_Management.User_Service.UserManagement;

public class Authentication {
    private UserManagement userManagement;
    private static final int MAX_LOGIN_ATTEMPTS = 3;

    public Authentication(UserManagement userManagement) {
        this.userManagement = userManagement;
    }

    // FR-1: Login with username and password
    public User login(String username, String password) {
        User user = userManagement.getUserByUsername(username);

        if (user == null || user.getStatus() != AccountStatus.ACTIVE) {
//            logFailedAttempt(username);
            return null;
        }

        if (user.verifyPassword(password)) {
            user.updateLastLogin();
//            resetFailedAttempts(username);
            return user;
        } else {
//            logFailedAttempt(username);
            return null;
        }
    }

    public boolean checkPermission(User user, String permission) {
        if (user == null || user.getStatus() != AccountStatus.ACTIVE) {
            return false;
        }
        return user.hasPermission(permission);
    }


}


