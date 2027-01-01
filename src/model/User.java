package model;

import java.util.Locale;
import java.util.Objects;
import java.util.UUID;

public abstract class User {
    public enum Role { STUDENT, PROVIDER, ADMIN }

    private final UUID id;
    private String name;
    private final String email;

    protected User(UUID id, String name, String email) {
        this.id = Objects.requireNonNull(id, "User ID is required");
        setName(name);
        String normalized = requireText(email, "Email").toLowerCase(Locale.ROOT);
        if (!normalized.matches("[^\\s@]+@[^\\s@]+\\.[^\\s@]+")) {
            throw new IllegalArgumentException("Enter a valid email address");
        }
        this.email = normalized;
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public final void setName(String name) {
        this.name = requireText(name, "Name");
    }

    public String getEmail() {
        return email;
    }

    protected static String requireText(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(field + " is required");
        }
        return value.strip();
    }

    public abstract Role getRole();
}
