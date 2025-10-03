package com.nit;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;

import com.nit.DataBaseUtil.DataBaseCon;
import com.nit.DataBaseUtil.DbCreation;

public class Main {
    public static void main(String[] args) {
        DataBaseCon dbConn = new DataBaseCon();
        DbCreation dbCreation = new DbCreation();
        Connection conn = dbConn.getConnection();

        dbCreation.createTables(conn);

        
        findInfo(conn);
    
        findGrades(conn);
        
        dbConn.closeConnection(conn);
    }
    public static void findInfo(Connection conn){
        try (Statement stmt = conn.createStatement()){
            ResultSet rs = stmt.executeQuery("SELECT id, name FROM student");
            while(rs.next()){
                int id = rs.getInt("id");
                String name = rs.getString("name");
                System.out.println("Student id: " + id + " Student Name: "+ name);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void findGrades(Connection conn){
        ArrayList<String> existingStudent = new ArrayList<String>();
        HashMap<String, HashMap<String, ArrayList<Integer>>> studentList= new HashMap();
        try (Statement stmt = conn.createStatement()){
            ResultSet rs = stmt.executeQuery("SELECT student.name, course.name, grade FROM grade JOIN student ON student_id = student.id JOIN course ON course_id = course.id");

            while (rs.next()){
                String studentName = rs.getString("student.name");
                int studentGrade = rs.getInt("grade");
                String courseName = rs.getString("course.name");

                HashMap<String,ArrayList<Integer>> courseGrade = studentList.get(studentName);
                if (courseGrade == null){
                    courseGrade = new HashMap<>();
                    studentList.put(studentName, courseGrade);
                }
                
                ArrayList<Integer> grades = courseGrade.get(courseName);
                if(grades == null){
                    grades = new ArrayList<>();
                    courseGrade.put(courseName, grades);
                }

                grades.add(studentGrade);
    
                System.out.println("Student name: " + studentName + " student grade: " + studentGrade + " course name: "+ courseName);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        for (String student : studentList.keySet()){
            System.out.println("Student: "+student + "Grades: " + studentList.get(student));
        }
    }
}