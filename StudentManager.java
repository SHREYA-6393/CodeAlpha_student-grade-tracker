import java.util.ArrayList;

public class StudentManager {

    final private ArrayList<Student> students = new ArrayList<>();

    // Add Student
    public void addStudent(Student student) {
        students.add(student);
    }

    // Get All Students
    public ArrayList<Student> getStudents() {
        return students;
    }

    // Delete Student
    public void deleteStudent(int id) {
        students.removeIf(student -> student.getId() == id);
    }

    // Search Student
    public Student searchStudent(int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }
        return null;
    }

    // Check if an ID is already used
    public boolean idExists(int id) {
        return searchStudent(id) != null;
    }

    // Update Student
    public void updateStudent(int id, String name, String rollNo,
                              String subject, double marks) {

        Student student = searchStudent(id);

        if (student != null) {
            student.setName(name);
            student.setRollNo(rollNo);
            student.setSubject(subject);
            student.setMarks(marks);
        }
    }

    // =========================
    // Statistics
    // =========================

    // Average marks of all students
    public double getAverageMarks() {
        if (students.isEmpty()) {
            return 0;
        }
        double total = 0;
        for (Student student : students) {
            total += student.getMarks();
        }
        return total / students.size();
    }

    // Student with the highest marks
    public Student getTopStudent() {
        Student top = null;
        for (Student student : students) {
            if (top == null || student.getMarks() > top.getMarks()) {
                top = student;
            }
        }
        return top;
    }

    // Student with the lowest marks
    public Student getLowestStudent() {
        Student lowest = null;
        for (Student student : students) {
            if (lowest == null || student.getMarks() < lowest.getMarks()) {
                lowest = student;
            }
        }
        return lowest;
    }
}
