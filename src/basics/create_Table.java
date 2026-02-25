package basics;

import db.DBConnection;
import java.sql.Connection;

public class create_Table {
    public static void main(String[] args) {

        try {
            // Establish a connection to the database
            Connection connect = DBConnection.getConnection();

            System.out.println("Connection Established Successfully..");

            // SQL query to create a new table
            String Query = "create table Employee(eId int(10), eName varchar(25), Salary decimal(10,2))";

            // Create a statement object to execute the query
//            Statement st = connect.createStatement();

            // Execute the query
//            st.executeUpdate(Query);

            System.out.println("Table Created in Database...");

            // Close the connection
            connect.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}