/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.studentgradingsystem;

import java.awt.HeadlessException;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URISyntaxException;
import java.security.CodeSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

/**
 *
 * @author 15702111 Olayinka V. Babatunde
 */
public class GradesCRUD {
    private static final Logger logger = Logger.getLogger(GradesCRUD.class.getName());
    
    public static void initializeDatabase() {
        try (Connection connection = DB_Connection.getConnection();
             Statement statement = connection.createStatement()) {
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void add_grades(Grades grd) {
        String sql = "INSERT INTO Grades (grd_id,std_id,crs_id,grd_mt,grd_hw,grd_final,grd_lgrade)"
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DB_Connection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, grd.getGrd_id());
            ps.setInt(2, grd.getStd_id());
            ps.setInt(3, grd.getCrs_id());
            ps.setFloat(4, grd.getGrd_mt());
            ps.setFloat(5, grd.getGrd_hw());
            ps.setFloat(6, grd.getGrd_final());
            ps.setString(7, grd.getGrd_lgrade());

            ps.executeUpdate();
        } catch (SQLException ex) {
            throw new RuntimeException(ex);
        }
    }
    
    public static void edit_gradees(int gId,int sId,int cId,float mt,float hw,float f,String lgrade){
        String sql = "UPDATE Grades SET grd_id = ?, crs_id = ?, grd_mt = ?, grd_hw = ?, grd_final = ?, grd_lgrade = ?"
                + "WHERE std_id = ?";
      
        try (Connection connection = DB_Connection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, gId);
            statement.setInt(2, cId);
            statement.setFloat(3, mt);
            statement.setFloat(4, hw);
            statement.setFloat(4, f);
            statement.setString(4, lgrade);
            statement.setInt(7, sId);

            int rowsUpdated = statement.executeUpdate();
            if (rowsUpdated == 0) {
                System.out.println("No Grades found for Student with ID: " + sId);
            } else {
                System.out.println("Grades for Student with ID " + sId + " updated successfully.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public static void delete_grades(int std_id) {
        String sql = "DELETE FROM Grades WHERE Std_id = ?";
        try (Connection connection = DB_Connection.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setInt(1, std_id);

            preparedStatement.executeUpdate();
            
            System.out.println("Grades for Student with ID " + std_id + " deleted successfully.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void list_grades(){
        List<Grades> Grade = list_all_grades();

        // Print table header
        System.out.println("+----+--------------+---------------+------------+----------+------------+-----------------+");
        System.out.println("| ID | Student ID   | Course ID     | Mid-Terms  | Homework |    Finals  |   Letter Grade  |");
        System.out.println("+----+--------------+---------------+------------+----------+------------+-----------------+");

        // Print table data
        for (Grades grade : Grade) {
            System.out.printf("\n%3s %10s %15s %20s %12s %15s %17s\n",
             grade.getGrd_id(),grade.getStd_id(),grade.getCrs_id(),grade.getGrd_mt(),grade.getGrd_hw(),
             grade.getGrd_final(),grade.getGrd_lgrade());
        }

        // Print table footer
        System.out.println("+----+--------------+---------------+------------+----------+------------+------------------+");
    }
    public static List<Grades> list_all_grades(){
        List<Grades> grades= new ArrayList<>();
        try(Connection connection= DB_Connection.getConnection();
            Statement statement= connection.createStatement();
            ResultSet resultSet= statement.executeQuery("SELECT * from Grades")){

            while (resultSet.next()){
                int grd_id= resultSet.getInt("grd_id");
                int std_id= resultSet.getInt("std_id");
                int crs_id= resultSet.getInt("crs_id");
                float grd_mt= resultSet.getFloat("grd_mt");
                float grd_hw= resultSet.getFloat("grd_hw");
                float grd_final= resultSet.getFloat("grd_final");
                String grd_lgrade= resultSet.getString("grd_lgrade");
                
                grades.add(new Grades(grd_id, std_id, crs_id, grd_mt, grd_hw, grd_final, grd_lgrade ));
            }
        }catch (SQLException e){
            e.printStackTrace();
            throw new RuntimeException(e);
        }
        return grades;
    }
    
    public static void BackupGrades() {
        try {
            // Get the path to the executing JAR file
            CodeSource codeSource = GradesCRUD.class.getProtectionDomain().getCodeSource();
            File jarFile = new File(codeSource.getLocation().toURI().getPath());
            String jarDir = jarFile.getParentFile().getPath();

            // Database credentials and name
            String dbName = "my_database";
            String dbUser = "root";
            String dbPass = "mrrobot007";

            // Create the backup folder if it doesn't exist
            String folderPath = jarDir + "\\backup";
            File backupFolder = new File(folderPath);
            if (!backupFolder.exists()) {
                backupFolder.mkdirs();
            }

            // Define the path to save the backup file
            String savePath = jarDir + "\\backup\\backup4.sql";

            // Define the command as a String array
            String[] executeCmd = {
                "C:\\Program Files\\MySQL\\MySQL Server 8.0\\bin\\mysqldump.exe", 
                "-u" + dbUser, 
                "-p" + dbPass, 
                dbName, 
                "-r", 
                savePath
            };

            // Run the process
            Process process = Runtime.getRuntime().exec(executeCmd);

            // Capture error and output streams
            BufferedReader errorReader = new BufferedReader(new InputStreamReader(process.getErrorStream()));
            String errorLine;
            while ((errorLine = errorReader.readLine()) != null) {
                System.err.println("Error: " + errorLine);
            }

            BufferedReader inputReader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            String inputLine;
            while ((inputLine = inputReader.readLine()) != null) {
                System.out.println("Output: " + inputLine);
            }

            // Wait for the process to complete
            int processComplete = process.waitFor();

            // Check if the process completed successfully
            if (processComplete == 0) {
                System.out.println("Database backup completed successfully.");
            } else {
                System.out.println("Could not create the backup. Process exit code: " + processComplete);
            }

        } catch (URISyntaxException | IOException | InterruptedException ex) {
            JOptionPane.showMessageDialog(null, "Error during backup: " + ex.getMessage());
        }
    }
    public static void RestoreGrades(String s) {
    try {
        /* Get the path to the JAR file being executed */
        CodeSource codeSource = GradesCRUD.class.getProtectionDomain().getCodeSource();
        File jarFile = new File(codeSource.getLocation().toURI().getPath());
        String jarDir = jarFile.getParentFile().getPath();

        /* Create Database Constraints */
        String dbName = "my_database";
        String dbUser = "root"; // Change to your database username
        String dbPass = JOptionPane.showInputDialog(null, "Enter MySQL Password:");

        /* Create Path Constraints for restoring */
        String restorePath = jarDir + "\\backup" + "\\" + s;

        /* Used to create a cmd command */
        String[] executeCmd = {"mysql", "-u" + dbUser, "-p" + dbPass, "--default-character-set=utf8mb4", dbName, "-e", "source " + restorePath};

        /* Start the process */
        ProcessBuilder processBuilder = new ProcessBuilder(executeCmd);
        Process runtimeProcess = processBuilder.start();

        /* Handle Streams */
        handleStream(runtimeProcess.getInputStream(), "OUTPUT");
        handleStream(runtimeProcess.getErrorStream(), "ERROR");

        /* Wait for process to finish and handle output */
        int processComplete = runtimeProcess.waitFor();

        if (processComplete == 0) {
            JOptionPane.showMessageDialog(null, "Successfully restored from SQL : " + s);
        } else {
            JOptionPane.showMessageDialog(null, "Error at restoring");
        }

    } catch (URISyntaxException | IOException | InterruptedException | HeadlessException ex) {
        JOptionPane.showMessageDialog(null, "Error at Restoredbfromsql: " + ex.getMessage());
        }
    }

    // Helper method to handle process streams (input and error)
    private static void handleStream(InputStream inputStream, String type) {
    new Thread(() -> {
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(type + ": " + line);
            }
        } catch (IOException e) {
            System.err.println(type + " Error: " + e.getMessage());
            }
        }).start();
    }
}
