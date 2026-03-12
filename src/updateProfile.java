

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class updateProfile extends DBconnection {

    Scanner ip = new Scanner(System.in);

    public void updateUser(String oldUsername) {

        try {

            Connection con = getConnection();

            System.out.println("\n===== UPDATE PROFILE =====");

            System.out.print("Enter New Name: ");
            String name = ip.nextLine();

            System.out.print("Enter New Email: ");
            String email = ip.nextLine();

            System.out.print("Enter New Username: ");
            String username = ip.nextLine();

            System.out.print("Enter New Password: ");
            String password = ip.nextLine();

            String query = "UPDATE users SET name=?, email=?, username=?, password=? WHERE username=?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, username);
            ps.setString(4, password);
            ps.setString(5, oldUsername);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("\nProfile Updated Successfully!");
            } else {
                System.out.println("\nUser not found!");
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}