
package service;

import java.util.ArrayList;
import java.util.List;

import model.Student;

public class StudentService {

    private List<Student> students = new ArrayList<>();

    public boolean addStudent(Student student) {

        if (searchStudent(student.getRollNumber()) != null) {
            return false;
        }

        students.add(student);
        return true;
    }

    public Student searchStudent(int rollNumber) {

        for (Student student : students) {
            if (student.getRollNumber() == rollNumber) {
                return student;
            }
        }

        return null;
    }

    public List<Student> getAllStudents() {
        return students;
    }

    public Student getClassTopper() {

        if (students.isEmpty()) {
            return null;
        }

        GradeService gradeService = new GradeService();

        Student topper = students.get(0);

        for (Student student : students) {

            if (gradeService.calculateTotal(student)
                    > gradeService.calculateTotal(topper)) {
                topper = student;
            }
        }

        return topper;
    }
}
