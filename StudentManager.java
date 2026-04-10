import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;

public class StudentManager {
    private static final String FILE_NAME = "students.dat";

    //сохраняем весь список студентов в бинарный файл
    public static void saveStudentsToFile(List<Student> students) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(students);
            System.out.println("Students saved to file successfully");
        }
    }

    @SuppressWarnings("unchecked")
    public static List<Student> loadStudentsFromFile() throws IOException, ClassNotFoundException {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return new ArrayList<>();
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            return (List<Student>) ois.readObject();
        }
    }

    public static List<Student> filterByGender(List<Student> students, String gender) {
        List<Student> filtered = new ArrayList<>();
        if (gender == null) {
            return filtered;
        }

        for (Student student : students) {
            if (student.getGender() != null && student.getGender().equalsIgnoreCase(gender.trim())) {
                filtered.add(student);
            }
        }
        return filtered;
    }
}
