import java.util.Scanner;

public class Dashboard {

	public static void viewProfile(String usname, String usemail, String uslname, String uslpass) {

		System.out.println("\n===== USER PROFILE =====");
		System.out.println("Name : " + usname);
		System.out.println("Email : " + usemail);
		System.out.println("UserName : " + uslname);
		System.out.println("Password : " + uslpass);
		System.out.println("========================");
	}

	Scanner ip = new Scanner(System.in);

	public void showDashboard(String username, String email, String userlname, String userlpassword) {

		int choice;

		while (true) {

			System.out.println("\n=================================");
			System.out.println("           USER DASHBOARD        ");
			System.out.println("=================================");
			System.out.println("\t1 View Profile");
			System.out.println("\t2 Update Profile");
			System.out.println("\t3 Delete Account");
			System.out.println("\t4 Logout");

			System.out.print("\nEnter Choice: ");
			choice = ip.nextInt();
			ip.nextLine();

			switch (choice) {

			case 1:
				System.out.println("\n--- Your Profile ---\n");
				viewProfile(username, email, userlname, userlpassword);
				break;

			case 2:
				System.out.println("\n--- UpDate Profile ---\n");
				updateProfile up = new updateProfile();
				up.updateUser(username);
				break;

			case 3:
				System.out.println("\n--- Delete Profile ---\n");
				DeleteProfile delp = new DeleteProfile();
				delp.deleteUser(username);
				return;

			case 4:
				System.out.println("\nLogged out successfully!");
				return;

			default:
				System.out.println("Invalid choice");
			}
		}
	}
}