
import java.util.Scanner;
import java.util.InputMismatchException;


//   CRUDE MENU!


public class EmployeeOptions {

    public void options(Scanner sc) {

        DOA op = new DOA();

        while (true) {

            try {

                System.out.println("Your options are below");
                System.out.println("----------------------------");
                System.out.println("1. Add an employee");
                System.out.println("2. View employees");
                System.out.println("3. Delete an employee");
                System.out.println("4. Edit an employee");
                System.out.println("5. Exit");
                System.out.println("----------------------------");
                System.out.print("Enter your option: ");

                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {

                    case 1:
                        op.empadd(sc);
                        break;

                    case 2:
                        op.empview();
                        break;

                    case 3:
                        op.empdelete(sc);
                        break;

                    case 4:
                        op.empedit(sc);
                        break;

                    case 5:
                        System.out.println("Exiting Employee Management System...");
                        System.exit(0);

                    default:
                        System.out.println("Please enter a valid option (1-5).");
                }

            } catch (InputMismatchException e) {

                System.out.println("Invalid input! Please enter a number.");
                sc.nextLine();

            } catch (Exception e) {

                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
