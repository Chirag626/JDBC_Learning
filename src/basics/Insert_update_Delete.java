package basics;

import db.DBConnection;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Insert_update_Delete {

    static Connection connection() {
        Connection con = null;
        try {
            // Establish the connection
            con = DBConnection.getConnection();
            System.out.println("Connection Established");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return con;
    }
    
    static void Insertion() {
        Connection con = connection(); // Use Connection object
        if (con != null) {
            Statement stmt = null;
            try {
                // Create the SQL INSERT query
                String query = "INSERT INTO employee (eId, eName, age) VALUES " +
                        "(1, 'Chirag', 22), " +
                        "(2, 'Nilabh', 21), " +
                        "(3, 'Sarthak', 23), " +
                        "(4, 'Suyash', 23), " +
                        "(5, 'Rupesh', 27), " +
                        "(6, 'Saurabh', 25)";

                stmt = con.createStatement();
                int rowsAffected = stmt.executeUpdate(query);

                System.out.println("Data Inserted Successfully. Rows affected: " + rowsAffected);
            } catch (SQLException e1) {
                System.err.println("Data Not Inserted: \n" + e1.getLocalizedMessage());
            }

            finally {
                // Close resources
                try {
                    if (stmt != null)
                        stmt.close();
                    if (con != null)
                        con.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        } else {
            System.err.println("Failed to establish connection.");
        }
    }

    static void getResult() {
        Connection con = connection();
        String query = "select * from employee";
        try {
            Statement st = con.createStatement();
            ResultSet result = st.executeQuery(query);

            while (result.next()) {
                int id = result.getInt(1);
                String name = result.getString(2);
                int Age = result.getInt(3);

                System.out.println(id + " " + name + " " + Age);
                System.out.println("===================");

            }
        } catch (SQLException e) {

            e.printStackTrace();
        }
    }

    static void Delete_data() {
        Connection con = connection();
        String query = "DELETE FROM employee WHERE eid IN (2,3)";

        try {
            Statement st = con.createStatement();
            int rowsAffected = st.executeUpdate(query);

            System.out.println("Deleted rows Successfully." + rowsAffected + " rows affected.");
        } catch (Exception e) {
            System.out.println(e.getLocalizedMessage());
        }
    }


    static void Update()
    {
        Connection con = connection(); // Use Connection object
            Statement stmt = null;
            try {
                // Create the SQL INSERT query
                String query = "UPDATE employee SET eName = 'Mayank' WHERE age = 25";
                stmt = con.createStatement();
                int rowsAffected = stmt.executeUpdate(query);

                if(rowsAffected > 0)
                System.out.println("Data Updated Successfully "+ rowsAffected +" Row(s) affected." );

                else
                {
                    System.out.println("Data Updation Failed..");
                }
                con.close();
            } 
            catch (SQLException e1)
            {
                System.err.println( e1.getLocalizedMessage());
            }
    }
    public static void main(String[] args) {

        // Insertion();

        // Delete_data();

        // Update();
        getResult();
    }
}
