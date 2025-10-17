package controller;
import java.sql.*;
import java.util.ArrayList;
import model.Student;

public class StudentController {
    private Connection con;

    public StudentController() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/yourDatabase", "root", "yourPassword");
        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    public void addStudent(Student s) {
        try {
            String sql = "INSERT INTO Student (StudentID, Name, Department, Marks) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, s.getStudentID());
            ps.setString(2, s.getName());
            ps.setString(3, s.getDepartment());
            ps.setDouble(4, s.getMarks());
            ps.executeUpdate();
            ps.close();
            System.out.println("Student added!");
        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    public ArrayList<Student> viewStudents() {
        ArrayList<Student> students = new ArrayList<>();
        try {
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM Student");
            while(rs.next()) {
                students.add(new Student(rs.getInt("StudentID"),
                                         rs.getString("Name"),
                                         rs.getString("Department"),
                                         rs.getDouble("Marks")));
            }
            rs.close();
            stmt.close();
        } catch(Exception e) {
            e.printStackTrace();
        }
        return students;
    }

    public void updateStudent(Student s) {
        try {
            String sql = "UPDATE Student SET Name=?, Department=?, Marks=? WHERE StudentID=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, s.getName());
            ps.setString(2, s.getDepartment());
            ps.setDouble(3, s.getMarks());
            ps.setInt(4, s.getStudentID());
            ps.executeUpdate();
            ps.close();
            System.out.println("Student updated!");
        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteStudent(int id) {
        try {
            String sql = "DELETE FROM Student WHERE StudentID=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
            ps.close();
            System.out.println("Student deleted!");
        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}
