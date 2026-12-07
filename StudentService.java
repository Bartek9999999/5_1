import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class StudentService {
    private static final String DB_FILE = "db.txt";
    private final List<Student> students = new ArrayList<>();

    public StudentService() {
        loadFromFile();
    }

    public void addStudent(Student student) {
        students.add(student);
        saveToFile();
    }

    public List<Student> getAllStudents() {
        return Collections.unmodifiableList(students);
    }

    public List<Student> findStudentByName(String name) {
        List<Student> matches = new ArrayList<>();
        if (name == null || name.isBlank()) {
            return matches;
        }
        String query = name.trim().toLowerCase();
        for (Student s : students) {
            String fullName = (s.getFirstName() + " " + s.getLastName()).toLowerCase();
            if (s.getFirstName().toLowerCase().equals(query)
                    || s.getLastName().toLowerCase().equals(query)
                    || fullName.equals(query)) {
                matches.add(s);
            }
        }
        return matches;
    }

    public boolean deleteStudent(String firstName, String lastName) {
        boolean removed = students.removeIf(s ->
                s.getFirstName().equalsIgnoreCase(firstName.trim())
                        && s.getLastName().equalsIgnoreCase(lastName.trim())
        );
        if (removed) {
            saveToFile();
        }
        return removed;
    }

    public boolean updateStudentAge(String firstName, String lastName, int newAge) {
        for (Student s : students) {
            if (s.getFirstName().equalsIgnoreCase(firstName.trim())
                    && s.getLastName().equalsIgnoreCase(lastName.trim())) {
                s.setAge(newAge);
                saveToFile();
                return true;
            }
        }
        return false;
    }

    private void loadFromFile() {
        students.clear();
        File file = new File(DB_FILE);
        if (!file.exists()) {
            return;
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.isBlank()) {
                    Student student = Student.fromFileString(line);
                    if (student != null) {
                        students.add(student);
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Blad odczytu z " + DB_FILE + ": " + e.getMessage());
        }
    }

    private void saveToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(DB_FILE, false))) {
            for (Student s : students) {
                writer.write(s.toFileString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Blad zapisu do " + DB_FILE + ": " + e.getMessage());
        }
    }
}