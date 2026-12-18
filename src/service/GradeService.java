
package service;

import model.Student;

public class GradeService {

    public int calculateTotal(Student student) {
        int total = 0;

        for (int mark : student.getMarks()) {
            total += mark;
        }

        return total;
    }

    public double calculatePercentage(Student student) {
        int total = calculateTotal(student);
        return total / 5.0;
    }

    public String calculateGrade(Student student) {
        double percentage = calculatePercentage(student);

        if (percentage >= 90) {
            return "A";
        } else if (percentage >= 75) {
            return "B";
        } else if (percentage >= 60) {
            return "C";
        } else if (percentage >= 40) {
            return "D";
        } else {
            return "F";
        }
    }
}
