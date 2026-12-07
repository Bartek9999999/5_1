public class Student {
    private String firstName;
    private String lastName;
    private int age;
    private String birthDate;
    private String email;
    private String indexNumber;
    private String fieldOfStudy;

    public Student(String firstName, String lastName, int age, String birthDate,
                   String email, String indexNumber, String fieldOfStudy) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.birthDate = birthDate;
        this.email = email;
        this.indexNumber = indexNumber;
        this.fieldOfStudy = fieldOfStudy;
    }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getBirthDate() { return birthDate; }
    public void setBirthDate(String birthDate) { this.birthDate = birthDate; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getIndexNumber() { return indexNumber; }
    public void setIndexNumber(String indexNumber) { this.indexNumber = indexNumber; }

    public String getFieldOfStudy() { return fieldOfStudy; }
    public void setFieldOfStudy(String fieldOfStudy) { this.fieldOfStudy = fieldOfStudy; }

    public String toFileString() {
        return firstName + ";" + lastName + ";" + age + ";" + birthDate + ";"
                + email + ";" + indexNumber + ";" + fieldOfStudy;
    }

    public static Student fromFileString(String line) {
        String[] parts = line.split(";", -1);
        if (parts.length < 7) {
            return null;
        }
        return new Student(
                parts[0],
                parts[1],
                Integer.parseInt(parts[2]),
                parts[3],
                parts[4],
                parts[5],
                parts[6]
        );
    }

    @Override
    public String toString() {
        return "Student{" +
                "firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", age=" + age +
                ", birthDate='" + birthDate + '\'' +
                ", email='" + email + '\'' +
                ", indexNumber='" + indexNumber + '\'' +
                ", fieldOfStudy='" + fieldOfStudy + '\'' +
                '}';
    }
}