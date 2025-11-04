import java.sql.*;
import java.util.Scanner;

public class MySQLJDBCFullExample {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/companydb";
        String user = "root";
        String password = "123456789";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, user, password);
            Scanner sc = new Scanner(System.in);

            System.out.println("Connected to Database Successfully!");

            while (true) {
                System.out.println("\n=== Employee Database Menu ===");
                System.out.println("1. Insert New Employee");
                System.out.println("2. View All Employees");
                System.out.println("3. Exit");
                System.out.print("Enter your choice: ");
                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        insertEmployee(con, sc);
                        break;
                    case 2:
                        fetchEmployees(con);
                        break;
                    case 3:
                        System.out.println("Exiting...Bye...");
                        con.close();
                        sc.close();
                        System.out.println("Connection closed successfully.");
                        return;
                    default:
                        System.out.println("Invalid choice! Please try again.");
                }
            }

        } catch (ClassNotFoundException e) {
            System.out.println("JDBC Driver not found! Add mysql-connector-j.jar to classpath.");
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    // Method to insert new employee
    private static void insertEmployee(Connection con, Scanner sc) {
        try {
            String sql = "INSERT INTO Employee (EmpID, Name, Salary) VALUES (?, ?, ?)";
            PreparedStatement pstmt = con.prepareStatement(sql);

            System.out.print("Enter EmpID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Salary: ");
            double salary = sc.nextDouble();

            pstmt.setInt(1, id);
            pstmt.setString(2, name);
            pstmt.setDouble(3, salary);

            int rows = pstmt.executeUpdate();

            if (rows > 0)
                System.out.println("Employee inserted successfully!");
            else
                System.out.println("Failed to insert employee.");

            pstmt.close();

        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println("EmpID already exists. Try again with a different ID.");
        } catch (SQLException e) {
            System.out.println("Error inserting data: " + e.getMessage());
        }
    }

    // Method to fetch and display all employees
    private static void fetchEmployees(Connection con) {
        try {
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM Employee");

            System.out.println("\n---- Employee Table Data ----");
            System.out.printf("%-10s %-20s %-10s%n", "EmpID", "Name", "Salary");
            System.out.println("----------------------------------------");

            while (rs.next()) {
                int id = rs.getInt("EmpID");
                String name = rs.getString("Name");
                double salary = rs.getDouble("Salary");
                System.out.printf("%-10d %-20s %-10.2f%n", id, name, salary);
            }

            rs.close();
            stmt.close();

        } catch (SQLException e) {
            System.out.println("Error fetching data: " + e.getMessage());
        }
    }
}
