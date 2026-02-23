import java.util.*;

public class StudentValidator {
    public List<String> validate(String name, String email, String phone, String program) {
        List<String> errors = new ArrayList<>();
        if (name == null || name.isBlank()) errors.add("name is required");
        if (email == null || email.isBlank() || !email.contains("@")) errors.add("email is invalid");
        if (phone == null || phone.isBlank() || !phone.chars().allMatch(Character::isDigit)) errors.add("phone is invalid");
        if (!(program.equals("CSE") || program.equals("AI") || program.equals("SWE"))) errors.add("program is invalid");
        return errors;
    }
}
