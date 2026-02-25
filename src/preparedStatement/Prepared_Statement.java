package preparedStatement;

import db.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;   // added


public class Prepared_Statement
{
    
    static void P_statement() // without user input only dynamic data inserted
    {
        try
        {
            Connection con = DBConnection.getConnection();   // changed
    
// if we don't know the values we should use "PreparedStatement Interface " and put ? in the place of values.

            String query = "Insert into Person(pName,city) values (?,?)"; 

//where prepareStatement is a Method and PreparedStatement is an Interface.
            PreparedStatement pst = con.prepareStatement(query);

            // set the values statically to the query.
            pst.setString(1, "Chris Hemsworth"); // here 1 is the column no. which is pName
            pst.setString(2, "Paris");// here 2 is the column no. which is City. id auto incremented.

            int rows = pst.executeUpdate();

            System.err.println(rows+" row(s) affected");
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }


      
    static void P_statement_userInput() 
    {
        Scanner sc = new Scanner(System.in);
        Connection con = null;
        PreparedStatement pst = null;
        Statement stmt = null;

        try 
        {
            con = DBConnection.getConnection();   // changed

            String insertQuery = "INSERT INTO Person (pName, city) VALUES (?, ?)";
            pst = con.prepareStatement(insertQuery);

            boolean continueLoop = true;

            while (continueLoop) {
                System.out.println("1: Enter More Details ");
                System.out.println("2: Exit ");
                System.out.print("Select Option : ");
                int option = sc.nextInt();

                switch(option) {
                    case 1:
                        System.out.print("Enter Name : ");
                        String name = sc.next();
                        System.out.print("Enter City : ");
                        String city = sc.next();
                        // Set the values to the query dynamically (by taking user Input)
                        pst.setString(1, name); // Here 1 is the column index which is pName
                        pst.setString(2, city); // Here 2 is the column index which is City
                        int rows = pst.executeUpdate();
                        System.out.println(rows + " row(s) affected");
                        break;

                    case 2:
                        System.out.println("Exiting...");
                        continueLoop = false;
                        break;
                        
                    default:
                        System.out.println("Invalid option. Please try again.");
                }
            }

            // For updating records, use a separate Statement
            stmt = con.createStatement();
            String updateQuery = "UPDATE Person SET city = 'Kanpur' WHERE pId = 3";
           
            stmt.executeUpdate(updateQuery);
            System.out.println("Updated Successfully...");


        } 
        catch (Exception e) {
            e.printStackTrace();
        } 
        finally 
        {
            try {
                if (pst != null) pst.close();
                if (stmt != null) stmt.close();
                if (con != null) con.close();
                sc.close();
            } 
            catch (SQLException e) 
            {
                e.printStackTrace();
            }
        }
    }
    public static void main(String[] args) 
    {
        // without taking user Input.
        // P_statement(); 

        // with giving user Input.
        P_statement_userInput();
    }    
}