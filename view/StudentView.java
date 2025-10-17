package view;

import java.util.Scanner;
import java.util.ArrayList;
import controller.StudentController;
import model.Student;

public class StudentView {
    StudentController controller = new StudentController();
    Scanner sc = new Scanner(System.in);

    public void mainMenu() {
        int choice;
        do {
            System.out.println("1. Add Student\n2. View Students\n3. Update Student\n4. Delete Student\n5. Exit");
            choice = sc.nextInt();
            switch(choice) {
                case 1: addStudent(); break;
                case 2: viewStudents(); break;
                case 3: updateStudent(); break;
                case 4: deleteStudent(); break;
            }
        } while(choice != 5);
    }

    void addStudent() {
        System.out.print("Student ID: "); int id = sc.nextInt();
        System.out.print("Name: "); String name = sc.next();
        System.out.print("Department: "); String dept = sc.next();
        System.out.print("Marks: "); double marks = sc.nextDouble();
        controller.addStudent(new Student(id, name, dept, marks));
    }

    void viewStudents() {
        ArrayList<Student> students = controller.viewStudents();
        System.out.println("ID\tName\tDept\tMarks");
        for(Student s : students) {
            System.out.println(s.getStudentID() + "\t" + s.getName() + "\t" + s.getDepartment() + "\t" + s.getMarks());
        }
    }

    void updateStudent() {
        System.out.print("Enter Student ID to update: "); int id = sc.nextInt();
        System.out.print("Name: "); String name = sc.next();
        System.out.print("Department: "); String dept = sc.next();
        System.out.print("Marks: "); double marks = sc.nextDouble();
        controller.updateStudent(new Student(id, name, dept, marks));
    }

    void deleteStudent() {
        System.out.print("Enter Student ID to delete: "); int id = sc.nextInt();
        controller.deleteStudent(id);
    }
}
