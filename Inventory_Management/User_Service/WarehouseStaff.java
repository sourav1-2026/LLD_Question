package LLD_question.Inventory_Management.User_Service;

import java.util.Set;

class WarehouseStaff extends User {
    public WarehouseStaff(String userId, String username, String password) {
        super(userId, username, password, Role.WAREHOUSE_STAFF);
    }

    @Override
    public boolean hasPermission(String permission) {
        Set<String> allowedPermissions = Set.of(
                "VIEW_INVENTORY", "UPDATE_STOCK", "PROCESS_ORDERS"
        );
        return allowedPermissions.contains(permission);
    }
}

