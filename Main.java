import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StudentService studentService = new StudentService();
        boolean running = true;

        while (running) {
            System.out.println("\n=== MENU ===");
            System.out.println("1 - Dodaj studenta");
            System.out.println("2 - Wypisz wszystkich studentow");
            System.out.println("0 - Wyjscie");
            System.out.print("Wybierz opcje: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> {
                    System.out.print("Podaj imie: ");
                    String firstName = scanner.nextLine().trim();

                    System.out.print("Podaj nazwisko: ");
                    String lastName = scanner.nextLine().trim();

                    System.out.print("Podaj wiek: ");
                    int age = Integer.parseInt(scanner.nextLine().trim());

                    System.out.print("Podaj email: ");
                    String email = scanner.nextLine().trim();

                    System.out.print("Podaj numer indeksu: ");
                    String indexNumber = scanner.nextLine().trim();

                    System.out.print("Podaj kierunek studiow: ");
                    String fieldOfStudy = scanner.nextLine().trim();

                    Student student = new Student(
                            firstName, lastName, age, email, indexNumber, fieldOfStudy
                    );
                    studentService.addStudent(student);
                    System.out.println("Dodano studenta: " + student);
                }
                case "2" -> {
                    List<Student> students = studentService.getAllStudents();
                    System.out.println("\n--- LISTA STUDENTOW ---");
                    if (students.isEmpty()) {
                        System.out.println("Brak studentow w bazie.");
                    } else {
                        for (Student s : students) {
                            System.out.println(s);
                        }
                    }
                }
                case "0" -> running = false;
                default -> System.out.println("Nieprawidlowa opcja.");
            }
        }

        scanner.close();
    }
}