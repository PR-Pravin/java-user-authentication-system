
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class DeleteProfile extends DBconnection {

	 Scanner ip = new Scanner(System.in);

	public  void deleteUser(String username) {

		try {

			Connection con = getConnection();

			System.out.println("\n===== DELETE ACCOUNT =====\n");

			System.out.print("Are you sure you want to delete account ( y /n ): ");
			char confirm = Character.toLowerCase(ip.next().charAt(0));

			if (confirm == 'y') {

				String query = "DELETE FROM users WHERE username=?";

				PreparedStatement ps = con.prepareStatement(query);
				ps.setString(1, username);

				int rows = ps.executeUpdate();

				if (rows > 0) {
					System.out.println("\nAccount Deleted Successfully!\n");
				} else {
					System.out.println("User not found!\n");
				}

			} else {
				System.out.println("Deletion Cancelled.\n");
			}

		} catch (Exception e) {
			System.out.println(e);
		}
	}
	

}