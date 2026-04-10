import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MainTask1 {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();

        //обычный конструктор + сеттеры
        Student student1 = new Student();
        student1.setName("Nikita");
        student1.setAge(18);
        student1.setGender("Male");
        students.add(student1);

        //конструктор с параметрами
        Student student2 = new Student("Sofia", 21, "Female");
        students.add(student2);

        //builder
        Student student3 = Student.builder()
                .setName("Max")
                .setAge(23)
                .setGender("Male")
                .build();
        students.add(student3);

        Student student4 = Student.builder()
                .setName("Lina")
                .setAge(19)
                .setGender("Female")
                .build();
        students.add(student4);

        Student student5 = Student.builder()
                .setName("Artem")
                .setAge(24)
                .setGender("Male")
                .build();
        students.add(student5);

        Student student6 = Student.builder()
                .setName("Mia")
                .setAge(20)
                .setGender("Female")
                .build();
        students.add(student6);

        System.out.println("Initial student list:");
        for (Student student : students) {
            System.out.println(student);
        }
        System.out.println();

        try {
            StudentManager.saveStudentsToFile(students);
        } catch (IOException e) {
            System.err.println("Error saving students: " + e.getMessage());
        }

        try {
            List<Student> loadedStudents = StudentManager.loadStudentsFromFile();
            System.out.println("Students loaded from students.dat:");
            for (Student student : loadedStudents) {
                System.out.println(student);
            }
            System.out.println();

            Scanner scanner = new Scanner(System.in, "UTF-8");
            System.out.print("Enter gender to filter (Male/Female): ");
            String gender = scanner.nextLine();

            //фильтрация студентов по полу
            List<Student> filteredStudents = StudentManager.filterByGender(loadedStudents, gender);

            if (filteredStudents.isEmpty()) {
                System.out.println("No students found with gender '" + gender + "'");
            } else {
                System.out.println("Students with gender '" + gender + "':");
                for (Student student : filteredStudents) {
                    System.out.println(student);
                }
            }

            scanner.close();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading students: " + e.getMessage());
        }
    }
}
