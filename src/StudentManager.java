import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
public class StudentManager {
    public void addStudent(Map<Integer, String> students, Integer studentId, String name) {
        if (studentId == null || studentId <= 0) {
            throw new IllegalArgumentException("Student ID cannot be null, zero, or negative!");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Student name cannot be null or empty!");
        }

        students.put(studentId, name);
        System.out.println("Student added: ID = " + studentId + ", Name = " + name);
    }

    public TreeMap<Integer, String> sortStudents(Map<Integer, String> students) {
        TreeMap<Integer, String> sorted = new TreeMap<>();
        for (Map.Entry<Integer, String> entry : students.entrySet()) {
            if (entry.getKey() != null) { // ignore null keys
                sorted.put(entry.getKey(), entry.getValue());
            }
        }
        return sorted;
    }


    // Search student by ID
    public void searchStudent(Map<Integer, String> students, Integer studentId) {
        if (students.containsKey(studentId)) {
            System.out.println("Student found: ID = " + studentId + ", Name = " + students.get(studentId));
        } else {
            System.out.println("Student not found with ID: " + studentId);
        }
    }

    // Remove student by ID
    public void removeStudent(Map<Integer, String> students, Integer studentId) {
        if (students.remove(studentId) != null) {
            System.out.println("Student removed with ID: " + studentId);
        } else {
            System.out.println("Cannot remove. Student ID not found: " + studentId);
        }
    }

    // Find student with highest ID
    public void findStudentWithHighestId(Map<Integer, String> students) {
        TreeMap<Integer, String> sorted = sortStudents(students);
        if (!sorted.isEmpty()) {
            int id = sorted.lastKey();
            System.out.println("Highest ID Student: ID = " + id + ", Name = " + sorted.get(id));
        } else {
            System.out.println("No valid students to find highest ID.");
        }
    }

    // Find student with lowest ID
    public void findStudentWithLowestId(Map<Integer, String> students) {
        TreeMap<Integer, String> sorted = sortStudents(students);
        if (!sorted.isEmpty()) {
            int id = sorted.firstKey();
            System.out.println("Lowest ID Student: ID = " + id + ", Name = " + sorted.get(id));
        } else {
            System.out.println("No valid students to find lowest ID.");
        }
    }

}
