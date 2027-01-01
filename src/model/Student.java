package model;

import java.util.UUID;

public final class Student extends User {
    private final String registrationNumber;

    public Student(UUID id, String name, String email, String registrationNumber) {
        super(id, name, email);
        this.registrationNumber = requireText(registrationNumber, "Registration number");
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    @Override
    public Role getRole() {
        return Role.STUDENT;
    }
}
