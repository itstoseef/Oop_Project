package model;

import java.util.UUID;

public final class Admin extends User {
    public Admin(UUID id, String name, String email) {
        super(id, name, email);
    }

    @Override
    public Role getRole() {
        return Role.ADMIN;
    }
}
