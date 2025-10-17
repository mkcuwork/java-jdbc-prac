package jdbc;

import java.sql.*;
import java.util.Scanner;

public class ProductCRUD {
    static String url = "jdbc:mysql://localhost:3306/yourDatabase";
    static String user = "root";
    static String password = "yourPassword";
    static Connection con;

    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(url, user, password);
            Scanner sc = new Scanner(System.in);
            int choice;

            do {
                System.out.println("1. Create  2. Read  3. Update  4. Delete  5. Exit");
                choice = sc.nextInt();
                switch(choice) {
                    case 1: createProduct(sc); break;
                    case 2: readProducts(); break;
                    case 3: updateProduct(sc); break;
                    case 4: deleteProduct(sc); break;
                }
            } while(choice != 5);

            con.close();
            sc.close();
        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    static void createProduct(Scanner sc) throws SQLException {
        System.out.print("Product ID: "); int id = sc.nextInt();
        System.out.print("Product Name: "); String name = sc.next();
        System.out.print("Price: "); double price = sc.nextDouble();
        System.out.print("Quantity: "); int qty = sc.nextInt();

        String sql = "INSERT INTO Product (ProductID, ProductName, Price, Quantity) VALUES (?, ?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, id); ps.setString(2, name); ps.setDouble(3, price); ps.setInt(4, qty);
        ps.executeUpdate();
        System.out.println("Product added!");
        ps.close();
    }

    static void readProducts() throws SQLException {
        Statement stmt = con.createStatement();
        ResultSet rs = stmt.executeQuery("SELECT * FROM Product");
        System.out.println("ID\tName\tPrice\tQty");
        while(rs.next()) {
            System.out.println(rs.getInt("ProductID") + "\t" +
                               rs.getString("ProductName") + "\t" +
                               rs.getDouble("Price") + "\t" +
                               rs.getInt("Quantity"));
        }
        rs.close();
        stmt.close();
    }

    static void updateProduct(Scanner sc) throws SQLException {
        con.setAutoCommit(false);
        try {
            System.out.print("Enter Product ID to update: "); int id = sc.nextInt();
            System.out.print("Enter new Price: "); double price = sc.nextDouble();
            String sql = "UPDATE Product SET Price=? WHERE ProductID=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setDouble(1, price);
            ps.setInt(2, id);
            ps.executeUpdate();
            con.commit();
            System.out.println("Product updated!");
            ps.close();
        } catch(Exception e) {
            con.rollback();
            System.out.println("Update failed, rolled back.");
        }
        con.setAutoCommit(true);
    }

    static void deleteProduct(Scanner sc) throws SQLException {
        con.setAutoCommit(false);
        try {
            System.out.print("Enter Product ID to delete: "); int id = sc.nextInt();
            String sql = "DELETE FROM Product WHERE ProductID=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
            con.commit();
            System.out.println("Product deleted!");
            ps.close();
        } catch(Exception e) {
            con.rollback();
            System.out.println("Delete failed, rolled back.");
        }
        con.setAutoCommit(true);
    }
}
