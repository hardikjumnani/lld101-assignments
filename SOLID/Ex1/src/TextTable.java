public class TextTable {
    public static String render3(FakeDb db) {
        StringBuilder sb = new StringBuilder();
        sb.append("| ID             | NAME | PROGRAM |\n");
        for (StudentRecord r : db.getAll()) {
            sb.append(String.format("| %-14s | %-4s | %-7s |\n", r.getId(), r.getName(), r.getProgram()));
        }
        return sb.toString();
    }
}
