/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mymavenproject.connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author manga
 */
public class DBConnection {
    public static Connection derbyConnection() throws SQLException
{
  
String DATABASE_URL = "jdbc:mysql://localhost:3306/University";
String username = "root";
String password = "@Khizo14251";

Connection connection = DriverManager.getConnection(DATABASE_URL,
username, password);
return connection;
}

    
}
