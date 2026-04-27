package LLD_question.Inventory_Management.User_Service;

class Manager extends User {
    public Manager(String userId, String username, String password) {
        super(userId, username, password, Role.MANAGER);
    }

    @Override
    public boolean hasPermission(String permission) {
        // Manager has most permissions except system administration
        return !permission.equals("SYSTEM_ADMIN");
    }
}
