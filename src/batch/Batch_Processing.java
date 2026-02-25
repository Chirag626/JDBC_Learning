package batch;

import db.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class Batch_Processing 
{
    public static void main(String[] args) 
    {
        try 
        {
            // Database se connection bana rahe hain
            Connection con = DBConnection.getConnection(); // changed here
            System.out.println("Connection Created Successfully...");
            con.setAutoCommit(false);
            
            String query = "INSERT into person(pName,city) values(?,?)";
            PreparedStatement pst = con.prepareStatement(query);
            Scanner sc = new Scanner(System.in);


            while(true)
            {
                System.out.println("Enter Name : ");
                String pName = sc.nextLine();
                System.out.println("Enter City : ");
                String city = sc.nextLine();

                // 1 and 2 shows the placeholder's(?) no. pehle (?) pe name or dusre(?) pe city
                pst.setString(1, pName);
                pst.setString(2, city);
                pst.addBatch();
                
                System.out.println("Add More Details (Y/N) : ");
                String choice  = sc.nextLine();

                if(choice.toUpperCase().equals("N"))
                {
                    break;
                }  
            }
/*
Humara jo batch banke ayega wo ek array me store hoga "integer" form me .
for Ex: kisi query ke execute hone pe hum dekhte the ki kitne rows affected hue hai generally 1 hote the 
but agar humare pass 5 or more queries hai to 5 or more rows affected hongi to un queries ko humne batches me rakh dia hai
agar 5 query hai to 5 query array me [1,1,1,0,1] ese store hongi.
Agar koi query successfully execute ho gyi hai to wo 1 return kregi otherwise 0.or array me 1 ya 0 ki form me store ho jaegi.
 */
            int []batchResult = pst.executeBatch();
            con.commit();
            System.out.println("Batch Executed Successfully..");

            pst.close();
            con.close();
       }

       catch(Exception s)
       {
        System.out.println(s.getLocalizedMessage());
       }
    }    
}