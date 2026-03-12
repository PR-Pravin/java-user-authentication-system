import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class RegisterUser extends DBconnection {

	public void registerUser() {

		Scanner ip = new Scanner(System.in);

		try {

			System.out.println("*******************************************");
			System.out.println("=====            PN Solution          =====");
			System.out.println("*******************************************\n");
			System.out.println("======      User Registration Page    =====\n");

			System.out.print("Enter Name : ");
			String name = ip.nextLine();

			System.out.print("Enter Email : ");
			String email = ip.nextLine();

			System.out.print("Enter Username : ");
			String username = ip.nextLine();

			System.out.print("Enter Password : ");
			String password = ip.nextLine();

			Connection conn = getConnection();

			String query = "INSERT INTO users(name,email,username,password) VALUES(?,?,?,?)";

			PreparedStatement ps = conn.prepareStatement(query);

			ps.setString(1, name);
			ps.setString(2, email);
			ps.setString(3, username);
			ps.setString(4, password);

			int result = ps.executeUpdate();

			if (result > 0) {
				System.out.print("\nRegistration Successful! :)\n");
				System.out.print("\nIf you Want Login Click (y/n) : ");
				char log = Character.toLowerCase(ip.next().charAt(0));
				switch (log) {
				case 'y':
					LoginPage lp = new LoginPage();
					lp.loginUser();
					break;
				case 'n':
					System.out.println("Exiting... Thank you!");
					break;
				default:
					System.out.println("Invalid choice");
				}

			} else {
				System.out.println("\nRegistration Failed!");
			}

			conn.close();

		} catch (Exception e) {
			e.printStackTrace();
		}
		ip.close();
	}
}