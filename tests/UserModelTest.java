import model.Admin;
import model.ServiceProvider;
import model.Student;
import model.User;

import java.util.List;
import java.util.UUID;

public class UserModelTest {
    private static int checks;

    public static void main(String[] args) {
        UUID studentId = UUID.randomUUID();
        Student student = new Student(studentId, " Demo Student ", " STUDENT@example.com ", " DEMO-001 ");
        ServiceProvider provider = new ServiceProvider(UUID.randomUUID(), "Demo Provider", "provider@example.com", " Campus Books ");
        Admin admin = new Admin(UUID.randomUUID(), "Demo Admin", "admin@example.com");

        check(studentId.equals(student.getId()), "User identity is retained");
        check(student.getName().equals("Demo Student"), "Name is trimmed");
        check(student.getEmail().equals("student@example.com"), "Email is normalized");
        check(student.getRegistrationNumber().equals("DEMO-001"), "Registration number is trimmed");
        check(provider.getBusinessName().equals("Campus Books"), "Business name is trimmed");

        student.setName("Updated Student");
        check(student.getName().equals("Updated Student"), "Name can be updated");
        provider.setBusinessName("Updated Books");
        check(provider.getBusinessName().equals("Updated Books"), "Business profile can be updated");

        List<User.Role> roles = List.of(student, provider, admin).stream().map(User::getRole).toList();
        check(roles.equals(List.of(User.Role.STUDENT, User.Role.PROVIDER, User.Role.ADMIN)),
                "Role behavior is dispatched polymorphically");

        expectInvalid(() -> student.setName(" "), "Blank name is rejected");
        check(student.getName().equals("Updated Student"), "Failed update preserves name");
        expectInvalid(() -> provider.setBusinessName(null), "Missing business name is rejected");
        check(provider.getBusinessName().equals("Updated Books"), "Failed update preserves business name");
        expectInvalid(() -> new Admin(UUID.randomUUID(), "Admin", "invalid"), "Invalid email is rejected");
        expectInvalid(() -> new Student(UUID.randomUUID(), "Student", "s@example.com", ""), "Blank registration is rejected");

        System.out.println("PASS: " + checks + " user model checks");
    }

    private static void check(boolean result, String description) {
        if (!result) throw new AssertionError(description);
        checks++;
    }

    private static void expectInvalid(Runnable action, String description) {
        try {
            action.run();
        } catch (IllegalArgumentException expected) {
            checks++;
            return;
        }
        throw new AssertionError(description);
    }
}
