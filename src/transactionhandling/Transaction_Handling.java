package transactionhandling;

import db.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;   // added

public class Transaction_Handling
{
    public static void main(String[] args) 
    {
        String withdrawQuery = "UPDATE Accounts SET balance = balance - ? WHERE account_Number = ?";
        String depositQuery = "UPDATE Accounts SET balance = balance + ? WHERE account_Number = ?";

        try 
        {
            Connection con = DBConnection.getConnection();   // changed
            System.out.println("Connection Created Successfully...");
            con.setAutoCommit(false);
            
            try 
            {
                PreparedStatement withdrawStatement = con.prepareStatement(withdrawQuery);
                PreparedStatement depositStatement = con.prepareStatement(depositQuery);
                
                withdrawStatement.setDouble(1, 500.00);
                withdrawStatement.setString(2, "ACC/1");
                
                depositStatement.setDouble(1, 500.00);
                depositStatement.setString(2, "ACC/3");
                
                int withdrawal_Rows = withdrawStatement.executeUpdate();
                int deposited_Rows = depositStatement.executeUpdate();
                
                if(withdrawal_Rows > 0 && deposited_Rows > 0)
                {
                    con.commit();
                    System.out.println("Transaction Successfully Completed.");
                }
                else
                {
                    con.rollback();
                    System.out.println("Transaction Failed!!");
                }
            }
            catch(SQLException s)
            {
                System.out.println(s.getLocalizedMessage());
            }

        } 
        catch (Exception e) 
        {
            System.err.println(e.getLocalizedMessage());
        }
    }
}