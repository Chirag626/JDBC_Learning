package db;

import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

/*
 This class is responsible for creating and returning
 a database connection using values stored in db.properties file.

 We are not hardcoding username and password here
 so that our project remains secure and GitHub safe.
*/

public class DBConnection {

     // Properties object is used to read key-value pairs from properties file
    private static Properties props = new Properties();

    static 
    {
        // FileInputStream is used to read the db.properties file
        try (FileInputStream fis = new FileInputStream("db.properties")) 
        {
            // Loading all the properties from file into props object
            props.load(fis);
        } 
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    /*
     getConnection() method reads database configuration
     from db.properties file and returns a Connection object.
    */

     // this function is for ITM named database Connection.
    public static Connection getConnection() throws Exception 
    {
        // Fetching database credentials from properties file
        String url = props.getProperty("db.url");
        String username = props.getProperty("db.username");
        String password = props.getProperty("db.password");

        // Establishing connection using DriverManager
        return DriverManager.getConnection(url, username, password);
    }


     // Hotel database connection
    public static Connection getHotelConnection() throws Exception {
        String url = props.getProperty("db.hotel.url");
        String username = props.getProperty("db.username");
        String password = props.getProperty("db.password");

        return DriverManager.getConnection(url, username, password); // detecting mySQL Driver and load here.
    }
}