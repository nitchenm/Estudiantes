package com.nit.DataBaseUtil;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DataBaseCon {
    
    public Connection getConnection(){
        Connection conn = null;
        try {
            conn = DriverManager.getConnection("jdbc:h2:mem:testdb", "sa","");
            System.out.println("Connection succesful.");
        } catch (SQLException e) {
            System.out.println("Error connecting to the database : " + e.getMessage());
        }
        return conn;
    }

    public void closeConnection(Connection connection){
        if(connection != null){
            try {
                connection.close();
                System.out.println("Connection was closed.");
            } catch (SQLException e) {
                System.out.println("Error closing the connection: " + e.getMessage());
            }
        }
    }
}
