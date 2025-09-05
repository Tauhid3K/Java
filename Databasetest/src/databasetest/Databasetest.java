/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package databasetest;

/**
 *
 * @author Tauhid
 */
import java.sql.*;
import java.sql.DriverManager;
public class Databasetest {

   public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/ts3k";
        String username = "root";
        String password = "";
    try{
        Class.forName("com.mysql.cj.jdbc.Driver");
        java.sql.Connection connection = DriverManager.getConnection(url, username, password);
        
        Statement statement=connection.createStatement();
        ResultSet resultSet=statement.executeQuery("SELECT * FROM student"); 
        
         while(resultSet.next())
    {
        System.out.println(resultSet.getString(1)+ " "+resultSet.getInt(2)+" "+resultSet.getInt(3));
    }
        connection.close();

    }
    catch(Exception e)
    {
        System.out.println(e);
    }



    }
}