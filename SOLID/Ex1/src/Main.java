public class Main {
    public static void main(String[] args) {
        FakeDb db = new FakeDb();
        StudentParser parser = new StudentParser();
        StudentValidator validator = new StudentValidator();
        OnboardingUI ui = new OnboardingUI();

        OnboardingService svc = new OnboardingService(db, parser, validator, ui);

        ui.printWelcome();

        String raw = "name=Riya;email=riya@sst.edu;phone=9876543210;program=CSE";
        svc.registerFromRawInput(raw);

        ui.printDump(db.getAll());
    }
}
