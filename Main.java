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
            System.out.println("3 - Znajdz studenta po imieniu / nazwisku");
            System.out.println("4 - Usun studenta");
            System.out.println("5 - Zaktualizuj dane studenta (wiek)");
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

                    System.out.print("Podaj date urodzenia (np. 2004-05-12): ");
                    String birthDate = scanner.nextLine().trim();

                    System.out.print("Podaj email: ");
                    String email = scanner.nextLine().trim();

                    System.out.print("Podaj numer indeksu: ");
                    String indexNumber = scanner.nextLine().trim();

                    System.out.print("Podaj kierunek studiow: ");
                    String fieldOfStudy = scanner.nextLine().trim();

                    Student student = new Student(
                            firstName, lastName, age, birthDate, email, indexNumber, fieldOfStudy
                    );
                    studentService.addStudent(student);
                    System.out.println("Dodano studenta i zapisano do db.txt.");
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
                case "3" -> {
                    System.out.print("Podaj imie, nazwisko lub pelne imie i nazwisko: ");
                    String query = scanner.nextLine().trim();
                    List<Student> found = studentService.findStudentByName(query);
                    if (found.isEmpty()) {
                        System.out.println("Nie znaleziono studenta.");
                    } else {
                        for (Student s : found) {
                            System.out.println(s);
                        }
                    }
                }
                case "4" -> {
                    System.out.print("Podaj imie studenta do usuniecia: ");
                    String firstName = scanner.nextLine().trim();
                    System.out.print("Podaj nazwisko studenta do usuniecia: ");
                    String lastName = scanner.nextLine().trim();

                    if (studentService.deleteStudent(firstName, lastName)) {
                        System.out.println("Usunieto studenta i zaktualizowano db.txt.");
                    } else {
                        System.out.println("Nie znaleziono takiego studenta.");
                    }
                }
                case "5" -> {
                    System.out.print("Podaj imie studenta: ");
                    String firstName = scanner.nextLine().trim();
                    System.out.print("Podaj nazwisko studenta: ");
                    String lastName = scanner.nextLine().trim();
                    System.out.print("Podaj nowy wiek: ");
                    int newAge = Integer.parseInt(scanner.nextLine().trim());

                    if (studentService.updateStudentAge(firstName, lastName, newAge)) {
                        System.out.println("Zaktualizowano wiek i zapisano db.txt.");
                    } else {
                        System.out.println("Nie znaleziono takiego studenta.");
                    }
                }
                case "0" -> running = false;
                default -> System.out.println("Nieprawidlowa opcja.");
            }
        }

        scanner.close();
    }
}0