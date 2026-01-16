// import java.util.ArrayList;

public class StudentManager {

    private Student[] students = new Student[10]; // capacity
    private int count = 0; // number of students currently stored
    
    // ADD STUDENT
    public void addStudent(Student student) {
        if (count == students.length) {
            System.out.println("Student list is full!");
            return;
        }
        students[count++] = student;
        System.out.println("Student added successfully!");
    }

    public void viewStudents() {
        if (count == 0) {
            System.out.println("No students available.");
            return;
        }
        for (int i = 0; i < count; i++) {
            // System.out.println(students[i].displayStudent());
            students[i].displayStudent();
        }
    }

    public Student searchStudent(int id) {
        for (int i = 0; i < count; i++) {
            if (students[i].getId() == id) {
                students[i].displayStudent();
                return students[i];
            }
        }
        return null;
    }

    // Delete Student by Id
    public void deleteStudent(int id) {
        int index = -1;

        // find index
        for (int i = 0; i < count; i++) {
            if (students[i].getId() == id) {
                index = i;
                break;
            }
        }

        if (index == -1) {
            System.out.println("Student not found.");
            return;
        }

        // shift elements left
        for (int i = index; i < count - 1; i++) {
            students[i] = students[i + 1];
        }

        students[count - 1] = null;
        count--;
        
        System.out.println("Student deleted successfully!");
    }
}


