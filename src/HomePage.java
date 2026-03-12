import java.util.Scanner;

public class HomePage {

    public static void main(String[] args) {

        Scanner ip = new Scanner(System.in);

        System.out.println("*******************************************");
        System.out.println("*****                                 *****");
        System.out.println("=====      Welcome to PN Solutions    =====");
        System.out.println("*****                                 *****");
        System.out.println("*******************************************\n");

        System.out.println("======   USER AUTHENTICATION SYSTEM   =====\n");

        System.out.println("\t\t1 Register");
        System.out.println("\t\t2 Login");
        System.out.println("\t\t3 Exit");

        System.out.print("\nEnter Process: ");

        if (ip.hasNextInt()) {

            int process = ip.nextInt();

            switch (process) {

                case 1:
                    System.out.println("\n--- Registration Page ---\n");
                    RegisterUser ru = new RegisterUser();
                    ru.registerUser();
                    
                    break;

                case 2:
                    System.out.println("\n--- Login Page ---\n");
                    LoginPage lp = new LoginPage();
                    lp.loginUser();
                    break;

                case 3:
                    System.out.println("Exiting... Thank you!");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } 
        else {
            System.out.println("Invalid input. Enter number.");
        }

        ip.close();
    }
}