import java.util.*;

public class OnboardingService {
    private final StudentRepository repository;
    private final StudentParser parser;
    private final StudentValidator validator;
    private final OnboardingUI ui;

    public OnboardingService(StudentRepository repository, StudentParser parser, StudentValidator validator,
            OnboardingUI ui) {
        this.repository = repository;
        this.parser = parser;
        this.validator = validator;
        this.ui = ui;
    }

    public void registerFromRawInput(String raw) {
        ui.printInput(raw);

        Map<String, String> data = parser.parse(raw);

        String name = data.getOrDefault("name", "");
        String email = data.getOrDefault("email", "");
        String phone = data.getOrDefault("phone", "");
        String program = data.getOrDefault("program", "");

        List<String> errors = validator.validate(name, email, phone, program);

        if (!errors.isEmpty()) {
            ui.printErrors(errors);
            return;
        }

        String id = IdUtil.nextStudentId(repository.count());
        StudentRecord rec = new StudentRecord(id, name, email, phone, program);

        repository.save(rec);

        ui.printSuccess(id, repository.count(), rec);
    }
}
