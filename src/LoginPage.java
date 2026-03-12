

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class LoginPage extends DBconnection {

    Scanner ip = new Scanner(System.in);

    public void loginUser() {

        try {

            System.out.println("*******************************************");
            System.out.println("=====             PN Solution         =====");
            System.out.println("*******************************************\n");
            System.out.println("======        Login Page              =====\n");

            System.out.print("Enter Username : ");
            String username = ip.nextLine();

            System.out.print("Enter Password : ");
            String password = ip.nextLine();

            Connection conn = getConnection();

            String query = "SELECT * FROM users WHERE username=? AND password=?";

            PreparedStatement ps = conn.prepareStatement(query);

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("\nLogin Successful ! :)\n");
                System.out.println("Welcome " + rs.getString("name"));
                Dashboard pr=new Dashboard();
                pr.showDashboard(rs.getString("name"),rs.getString("email"),rs.getString("username"),rs.getString("password"));
            } 
            else {
                System.out.println("\nInvalid Username or Password");
            }

            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}