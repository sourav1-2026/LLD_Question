package LLD_question.Inventory_Management.User_Service;

class Admin extends User {
    public Admin(String userId, String username, String password) {
        super(userId, username, password, Role.ADMIN);
    }

    @Override
    public boolean hasPermission(String permission) {
        // Admin has all permissions
        return true;
    }
}
