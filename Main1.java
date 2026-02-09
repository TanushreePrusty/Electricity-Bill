import java.sql.*;
import java.util.Scanner;

public class Main1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/forjdbc";
        String user = "root";
        String password = "#pradeepjhili1907";

        try {
            // Load Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Create Connection
            Connection con = DriverManager.getConnection(url, user, password);

            // Input
            System.out.print("Enter Customer ID: ");
            int id = sc.nextInt();

            System.out.print("Enter Units Consumed: ");
            int units = sc.nextInt();

            // Call Stored Procedure
            CallableStatement cs =
                    con.prepareCall("{call CalculateBill(?, ?)}");

            cs.setInt(1, id);
            cs.setInt(2, units);
            cs.execute();

            // Fetch Updated Data
            PreparedStatement ps =
                    con.prepareStatement(
                            "SELECT customer_id, customer_name, units, bill_amount " +
                                    "FROM customers WHERE customer_id=?"
                    );

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("\n--- Electricity Bill ---");
                System.out.println("Customer ID   : " + rs.getInt("customer_id"));
                System.out.println("Customer Name : " + rs.getString("customer_name"));
                System.out.println("Units Used    : " + rs.getInt("units"));
                System.out.println("Bill Amount   : ₹" + rs.getDouble("bill_amount"));
            } else {
                System.out.println("Customer not found!");
            }

            rs.close();
            ps.close();
            cs.close();
            con.close();
            sc.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
