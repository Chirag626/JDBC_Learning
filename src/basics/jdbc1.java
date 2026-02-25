// Using Normal Pattern to use JDBC and here i am not using any external DBConnection file.

package basics;
// import java.sql.*;
import java.sql.Connection;  // class for load the driver
import java.sql.DriverManager;    // interface for establish a connection
import java.sql.ResultSet;  // Interface for executing the query
import java.sql.SQLException; //class for handling sqlexceptions
import java.sql.Statement;   //  interface for calling the data from the database



public class jdbc1 {

	public static void main(String[] args) 
	{


		// jdbc:mysql://hostname:port/dbname
		final String url = "jdbc:mysql://localhost:3306/itm";
		final String username = "yourUserName"; // here u can add your DB Username
		final String password = "yourPassWord"; // here u can add your DB Password
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver"); // load driver
			System.out.println("Driver Loaded Successfully");

			Connection con = DriverManager.getConnection(url, username, password);
			System.out.println("\nConnection Created Successfully..");

			try
			{
				String query  = "Select * from student ";
				Statement st = con.createStatement(); // this helps us for running a query.

				// this helps us for executing a query like retrieval data from database.and store them in a var. of ResultSet interface
				ResultSet resultSet = st.executeQuery(query);

				while(resultSet.next())
				{
					int id = resultSet.getInt(1); // by giving Column's index no.
					String name = resultSet.getNString("s_name"); // by using column Name...
					String rollNumber = resultSet.getString("roll_no");

					// System.out.println();
					System.out.println("===================");

					System.out.println(id+" | "+name+" | "+rollNumber);

				}
					System.out.println("\nQuery/Statement Executed Successfully..");


				st.close(); // statement closed
				resultSet.close(); // ResultSet closed
			}
			catch(Exception e)
			{
				System.out.println(e.getLocalizedMessage());

				//				e.printStackTrace();
			}

			con.close(); //Closing the Connection
			if(con.isClosed())
			{
				System.out.println("\nConnection is Closed..");
			}
		} 
// by Using  "|" (OR) operator we can write two or more exception in a single catch block
		catch (ClassNotFoundException  | SQLException e)  
		{
			System.out.println(e.toString());
			//			e.printStackTrace();
		}

		System.out.println("\nProgram has Successfully Ended");
	}

}
