
import java.sql.*;
import java.util.InputMismatchException;
import java.util.Scanner;

public class DOA {

    //TO ADD A NEW EMPLOYEE DETAILS INSIDE THE TABLE.

    public void empadd(Scanner sc) {

        while (true) {
            try {
                System.out.println("Enter Employee ID:");
                int id = sc.nextInt();
                sc.nextLine(); // Consume leftover newline

                System.out.println("Enter Employee Name:");
                String name = sc.nextLine();

                System.out.println("Enter Employee Age:");
                int age = sc.nextInt();
                sc.nextLine();

                System.out.println("Enter Employee Department:");
                String dept = sc.nextLine();

                System.out.println("Enter Employee Salary:");
                double salary = sc.nextDouble();

                Connection con = DBConnection.getConnection();

                String query = "INSERT INTO employees (id, name, age, department, salary) VALUES (?, ?, ?, ?, ?)";

                PreparedStatement ps = con.prepareStatement(query);

                ps.setInt(1, id);
                ps.setString(2, name);
                ps.setInt(3, age);
                ps.setString(4, dept);
                ps.setDouble(5, salary);

                int result = ps.executeUpdate();

                if (result > 0) {
                    System.out.println("Employee Added Successfully!");
                }

                ps.close();
                con.close();

            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter the correct data type.");
                sc.nextLine();

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }

            System.out.println("Do you want to add another employee? (yes/no)");
            String choice = sc.next();

            if (!choice.equalsIgnoreCase("yes")) {
                break;
            }
        }
    }

    //TO VIEW THE ALL EMPLOYEES IN THE TABLE.

    public void empview() {

        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM employees";

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            boolean found = false;

            while (rs.next()) {
                found = true;

                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Age: " + rs.getInt("age"));
                System.out.println("Department: " + rs.getString("department"));
                System.out.println("Salary: " + rs.getDouble("salary"));
                System.out.println("----------------------------");
            }

            if (!found) {
                System.out.println("No employees found!");
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    //TO DELETE A PARTICULAR EMPLOYEE DETAILS WITH THE ID.

    public void empdelete(Scanner sc) {

        while (true) {
            try {
                System.out.println("Enter Employee ID to delete:");
                int key = sc.nextInt();

                Connection con = DBConnection.getConnection();

                String query = "DELETE FROM employees WHERE id = ?";

                PreparedStatement ps = con.prepareStatement(query);

                ps.setInt(1, key);

                int result = ps.executeUpdate();

                if (result > 0) {
                    System.out.println("Employee Deleted Successfully!");
                } else {
                    System.out.println("Employee ID Not Found!");
                }

                ps.close();
                con.close();

            } catch (InputMismatchException e) {
                System.out.println("Invalid ID! Enter a number.");
                sc.nextLine();

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }

            System.out.println("Do you want to delete another employee? (yes/no)");
            String choice = sc.next();

            if (!choice.equalsIgnoreCase("yes")) {
                break;
            }
        }
    }

    //TO EDIT THE ALREADY EXISTING EMPLOYEE DETAILS.


    public void empedit(Scanner sc) {

        while (true) {
            try {
                System.out.println("Enter Employee ID to edit:");
                int key = sc.nextInt();
                sc.nextLine();

                System.out.println("Enter New Employee Name:");
                String name = sc.nextLine();

                System.out.println("Enter New Employee Age:");
                int age = sc.nextInt();
                sc.nextLine();

                System.out.println("Enter New Employee Department:");
                String department = sc.nextLine();

                System.out.println("Enter New Employee Salary:");
                double salary = sc.nextDouble();

                Connection con = DBConnection.getConnection();

                String query = "UPDATE employees SET name = ?, age = ?, department = ?, salary = ? WHERE id = ?";

                PreparedStatement ps = con.prepareStatement(query);

                ps.setString(1, name);
                ps.setInt(2, age);
                ps.setString(3, department);
                ps.setDouble(4, salary);
                ps.setInt(5, key);

                int result = ps.executeUpdate();

                if (result > 0) {
                    System.out.println("Employee Updated Successfully!");
                } else {
                    System.out.println("Employee ID Not Found!");
                }

                ps.close();
                con.close();

            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter the correct data type.");
                sc.nextLine();

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }

            System.out.println("Do you want to edit another employee? (yes/no)");
            String choice = sc.next();

            if (!choice.equalsIgnoreCase("yes")) {
                break;
            }
        }
    }
}
