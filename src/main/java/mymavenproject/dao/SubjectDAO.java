/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mymavenproject.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import mymavenproject.connection.DBConnection;
import mymavenproject.domain.Subject;

/**
 *
 * @author manga
 */
public class SubjectDAO {

    private static Connection con;
    private static Statement stmt;
    private static PreparedStatement pstmt;

    public SubjectDAO() {
        try {
            this.con = DBConnection.derbyConnection();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            }
    }
    
    public ArrayList<Subject> getAll() {
        ArrayList<Subject> subjectsList = new ArrayList<>();
        try {
            String getAllSql = "SELECT * FROM SUBJECT";
            pstmt = this.con.prepareStatement(getAllSql);
            ResultSet rs = pstmt.executeQuery();
              if (rs != null) {
                while (rs.next()) {
                    System.out.println("DB table Record: "
                            + rs.getString(1) + " " + rs.getString(2));
                    subjectsList.add(new Subject(rs.getString(1), rs.getString(2)));
                    }
                rs.close();
                }
            }
        catch (Exception exception) {
            JOptionPane.showMessageDialog(null, exception.getMessage());
        } finally {
            try {
                if (pstmt != null) {
                    pstmt.close();
                     }
                  } catch (Exception exception) {
                }
             }
              return subjectsList;
    }

    public void save(Subject subject) {
        int ok;
        String sql = "INSERT INTO Subject values (?,?)";
        try {
            pstmt = con.prepareStatement(sql);
            pstmt.setString(1,subject.getSubCode());
            pstmt.setString(2,subject.getSubjectDescription());
            ok = pstmt.executeUpdate();
            
         if(ok>0) 
             JOptionPane.showMessageDialog(null, "Subject seccessfully saved");
            else
             JOptionPane.showMessageDialog(null, "Could not save subject");
        } catch (SQLException sqlException) {
            JOptionPane.showMessageDialog(null, "SQL Error: "
                    + sqlException.getMessage());
        }
    }

    
    public static boolean delete(String code)  {
        String sql = "DELETE FROM subject WHERE subject_Code = ?";
         try
             {
                 pstmt = con.prepareStatement(sql) ;
             pstmt.setString(1, code.trim());
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;

         } catch (SQLException e) {
             e.printStackTrace();
            return false;
            
        }
             
    }
       

    
} 

