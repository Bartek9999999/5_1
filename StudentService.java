import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class StudentService {
    private final List<Student> students = new ArrayList<>(); // Tu możesz podpiąć bazę / DAO / JDBC

    public void addStudent(Student student) {
        students.add(student);
    }

    public List<Student> getAllStudents() {
        return Collections.unmodifiableList(students);
    }
}