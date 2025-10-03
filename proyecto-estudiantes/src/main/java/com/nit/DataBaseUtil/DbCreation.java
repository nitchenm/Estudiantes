package com.nit.DataBaseUtil;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DbCreation {
    
    public void createTables(Connection conn) {
        try(Statement stmt = conn.createStatement()) {
            
            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS student (id INT PRIMARY KEY, name VARCHAR(255))");
            stmt.executeUpdate("INSERT INTO student VALUES (1, 'Alice')");
            stmt.executeUpdate("INSERT INTO student VALUES (2, 'Domingo')");
            stmt.executeUpdate("INSERT INTO student VALUES (3, 'Sebastian')");
            stmt.executeUpdate("INSERT INTO student VALUES (4, 'Matias')");
            ResultSet rs = stmt.executeQuery("SELECT * FROM student");
            while (rs.next() ) {
                System.out.println("Student: " + rs.getString("name") );
            }
            rs.close();
            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS course (id INT PRIMARY KEY, name VARCHAR(255))");
            stmt.executeUpdate("INSERT INTO course VALUES (1, 'Mathematics')");
            stmt.executeUpdate("INSERT INTO course VALUES (2, 'Astronomy')");
            stmt.executeUpdate("INSERT INTO course VALUES (3, 'Programming')");
            stmt.executeUpdate("INSERT INTO course VALUES (4, 'Gaming')");
            ResultSet rs2 = stmt.executeQuery("SELECT * FROM course");
            while (rs2.next() ) {
                System.out.println("Course: " + rs2.getString("name"));
            }
            rs2.close();

            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS grade (id INT PRIMARY KEY, grade INT, student_id INT , course_id INT , CONSTRAINT fk_student FOREIGN KEY (student_id) REFERENCES student(id), CONSTRAINT fk_course FOREIGN KEY (course_id) REFERENCES course(id))");
            stmt.executeUpdate("INSERT INTO grade VALUES (1, 5, 1, 1)");
            stmt.executeUpdate("INSERT INTO grade VALUES (2, 5, 2, 2)");
            stmt.executeUpdate("INSERT INTO grade VALUES (3, 5, 3, 3)");
            stmt.executeUpdate("INSERT INTO grade VALUES (4, 5, 4, 4)");
            stmt.executeUpdate("INSERT INTO grade VALUES (5, 5, 2, 2)");
            ResultSet rs3 = stmt.executeQuery("SELECT * FROM grade");
            while (rs3.next() ) {
                System.out.println("Grade: "+ rs3.getInt("grade")+" Student id: " + rs3.getInt("student_id") + " Course id: "+rs3.getInt("course_id"));
            }
            rs3.close();
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
