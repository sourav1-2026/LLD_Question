package LLD_question.Inventory_Management.User_Service;

import java.util.Set;

class Cashier extends User {
    public Cashier(String userId, String username, String password) {
        super(userId, username, password, Role.CASHIER);
    }

    @Override
    public boolean hasPermission(String permission) {
        Set<String> allowedPermissions = Set.of(
                "VIEW_INVENTORY", "PROCESS_SALES"
        );
        return allowedPermissions.contains(permission);
    }
}