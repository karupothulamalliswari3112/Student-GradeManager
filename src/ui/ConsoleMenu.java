
package ui;

import java.util.Scanner;
import model.Student;
import service.StudentService;
import service.GradeService;
import util.InputValidator;

public class ConsoleMenu {

    private Scanner scanner = new Scanner(System.in);
    private InputValidator validator = new InputValidator(scanner);
    private StudentService studentService = new StudentService();
    private GradeService gradeService = new GradeService();

    public void start() {

        int choice;

        do {
            System.out.println("\n================================");
            System.out.println("     STUDENT GRADE MANAGER");
            System.out.println("================================");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Display Class Topper");
            System.out.println("5. Exit");
            System.out.println("================================");

            choice = validator.readInteger("Enter your choice: ");

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewStudents();
                    break;
                case 3:
                    searchStudent();
                    break;
                case 4:
                    displayTopper();
                    break;
                case 5:
                    System.out.println("Thank you for using Student Grade Manager!");
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 5);
    }

    private void addStudent() {

        String name = validator.readName("Enter student name: ");
        int rollNumber = validator.readInteger("Enter roll number: ");

        int[] marks = new int[5];

        for (int i = 0; i < 5; i++) {
            marks[i] = validator.readMarks("Enter subject " + (i + 1) + " marks: ");
        }

        Student student = new Student(name, rollNumber, marks);

        if (studentService.addStudent(student)) {
            System.out.println("Student added successfully!");
        } else {
            System.out.println("Duplicate roll number! Student not added.");
        }
    }

    private void viewStudents() {

        if (studentService.getAllStudents().isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        System.out.printf("%-15s %-12s %-10s %-12s %-8s%n",
                "Name", "Roll Number", "Total", "Percentage", "Grade");

        System.out.println("--------------------------------------------------------------");

        for (Student student : studentService.getAllStudents()) {
            System.out.printf("%-15s %-12d %-10d %-12.2f %-8s%n",
                    student.getName(),
                    student.getRollNumber(),
                    gradeService.calculateTotal(student),
                    gradeService.calculatePercentage(student),
                    gradeService.calculateGrade(student));
        }
    }

    private void searchStudent() {

        int rollNumber = validator.readInteger("Enter roll number to search: ");

        Student student = studentService.searchStudent(rollNumber);

        if (student == null) {
            System.out.println("Student not found!");
        } else {
            System.out.println("Student Name: " + student.getName());
            System.out.println("Roll Number: " + student.getRollNumber());
            System.out.println("Total: " + gradeService.calculateTotal(student));
            System.out.println("Percentage: " + gradeService.calculatePercentage(student));
            System.out.println("Grade: " + gradeService.calculateGrade(student));
        }
    }

    private void displayTopper() {

        Student topper = studentService.getClassTopper();

        if (topper == null) {
            System.out.println("No students available.");
        } else {
            System.out.println("Class Topper: " + topper.getName());
            System.out.println("Roll Number: " + topper.getRollNumber());
            System.out.println("Total Marks: " + gradeService.calculateTotal(topper));
            System.out.println("Percentage: " + gradeService.calculatePercentage(topper));
            System.out.println("Grade: " + gradeService.calculateGrade(topper));
        }
    }
}
