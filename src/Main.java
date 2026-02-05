import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {

        StudentManager manager = new StudentManager();
        Map<Integer, String> students = new HashMap<>();

        // ===== Add Students =====
        try {
            manager.addStudent(students, 1, "Alice");    // valid
            manager.addStudent(students, 2, "Bob");      // valid
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // ===== Invalid Inputs =====
        try {
            manager.addStudent(students, -5, "Charlie"); // invalid ID
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            manager.addStudent(students, 3, "");         // empty name
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // ===== Null key/value test =====
        try {
            students.put(null, "NullKeyStudent"); // manually adding null key
            students.put(4, null);               // manually adding null value
        } catch (NullPointerException e) {
            System.out.println("Error: Null key or value not allowed!");
        }

        // ===== Search Students =====
        manager.searchStudent(students, 1);  // found
        manager.searchStudent(students, 10); // not found

        // ===== Remove Students =====
        manager.removeStudent(students, 2);  // removed
        manager.removeStudent(students, 20); // not found

        // ===== Sort Students =====
        System.out.println("Sorted students:");
        try {
            Map<Integer, String> sorted = manager.sortStudents(students);
            System.out.println(sorted);
        } catch (NullPointerException e) {
            System.out.println("Error: Cannot sort students because a null key exists!");
        }

        // ===== Highest & Lowest ID =====
        try {
            manager.findStudentWithHighestId(students);
            manager.findStudentWithLowestId(students);
        } catch (NullPointerException e) {
            System.out.println("Error: Cannot find highest/lowest ID due to null key!");
        }

        System.out.println("Program execution completed.");
    }
}
