public interface StudentRepository {
    void save(StudentRecord rec);
    int count();
    java.util.List<StudentRecord> getAll();
}
