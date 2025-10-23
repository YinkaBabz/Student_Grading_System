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
import java.util.Date;

/**
 *
 * @author 15702111 Olayinka V. Babatunde
 */
public class AttendanceCRUD {
    private static final Logger logger = Logger.getLogger(AttendanceCRUD.class.getName());
    
    public static void initializeDatabase() {
        try (Connection connection = DB_Connection.getConnection();
             Statement statement = connection.createStatement()) {
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void add_attendance(Attendance att) {
        String sql = "INSERT INTO Attendance (att_id,std_id,crs_id,att_date)"
                + "VALUES (?, ?, ?, ?)";

        try (Connection con = DB_Connection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, att.getAtt_id());
            ps.setInt(2, att.getStd_id());
            ps.setInt(3, att.getCrs_id());
            ps.setString(4, String.valueOf(att.getAtt_date()));

            ps.executeUpdate();
        } catch (SQLException ex) {
            throw new RuntimeException(ex);
        }
    }
    
    public static void edit_attendance(int id,int sId, int cId, Date aDate){
        String sql = "UPDATE Attendance SET std_id = ?, crs_id = ?, att_date = ?"
                + "WHERE std_id = ?";

        try (Connection connection = DB_Connection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            statement.setInt(2, cId);
            statement.setDate(3, (java.sql.Date) aDate);
            statement.setInt(4, sId);

            int rowsUpdated = statement.executeUpdate();
            if (rowsUpdated == 0) {
                System.out.println("No attendance found for Student with ID: " + sId);
            } else {
                System.out.println("Attendance for Student with ID " + sId + " updated successfully.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public static void delete_attendance(int std_id) {
        String sql = "DELETE FROM Attendance WHERE std_id = ?";
        try (Connection connection = DB_Connection.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setInt(1, std_id);

            preparedStatement.executeUpdate();
            
            System.out.println("Attendance for Student with ID " + std_id + " deleted successfully.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void list_attendance(){
        List<Attendance> Attendances = list_all_attendance();

        // Print table header
        System.out.println("+----+--------------+----------------+---------------------+");
        System.out.println("| ID | Student ID   | Course ID      | Attendance Date     |");
        System.out.println("+----+--------------+----------------+---------------------+");

        // Print table data
        for (Attendance attendance : Attendances) {
            System.out.printf("\n%3s %10s %15s %20s \n",
             attendance.getAtt_id(),attendance.getStd_id(),attendance.getCrs_id(),attendance.getAtt_date());
        }

        // Print table footer
        System.out.println("+----+--------------+----------------+----------------------+");
    }
    public static List<Attendance> list_all_attendance(){
        List<Attendance> attendances= new ArrayList<>();
        try(Connection connection= DB_Connection.getConnection();
            Statement statement= connection.createStatement();
            ResultSet resultSet= statement.executeQuery("SELECT * from Attendance")){

            while (resultSet.next()){
                int att_id= resultSet.getInt("att_id");
                int std_id= resultSet.getInt("std_id");
                int crs_id= resultSet.getInt("crs_id");
                Date att_date= resultSet.getDate("att_date");
                
                attendances.add(new Attendance(att_id, std_id, crs_id, att_date));
            }
        }catch (SQLException e){
            e.printStackTrace();
            throw new RuntimeException(e);
        }
        return attendances;
    }
    
    public static void BackupAttendance() {
        try {
            // Get the path to the executing JAR file
            CodeSource codeSource = AttendanceCRUD.class.getProtectionDomain().getCodeSource();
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
            String savePath = jarDir + "\\backup\\backup5.sql";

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
    public static void RestoreAttendance(String s) {
    try {
        /* Get the path to the JAR file being executed */
        CodeSource codeSource = AttendanceCRUD.class.getProtectionDomain().getCodeSource();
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
