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
public class CourseCRUD {
    private static final Logger logger = Logger.getLogger(CourseCRUD.class.getName());
    
    public static void initializeDatabase() {
        try (Connection connection = DB_Connection.getConnection();
             Statement statement = connection.createStatement()) {
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void add_course(Course crs) {
        String sql = "INSERT INTO Course (crs_id,dept_id,crs_code,crs_name)"
                + "VALUES (?, ?, ?, ?)";

        try (Connection con = DB_Connection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, crs.getCrs_id());
            ps.setInt(2, crs.getDept_id());
            ps.setString(3, crs.getCrs_code());
            ps.setString(4, crs.getCrs_name());

            ps.executeUpdate();
        } catch (SQLException ex) {
            throw new RuntimeException(ex);
        }
    }
    
    public static void edit_course(int id,int dId, String cr_no,String cName){
        String sql = "UPDATE Course SET crs_id = ?, dept_id = ?, crs_name = ?"
                + "WHERE crs_code = ?";

        try (Connection connection = DB_Connection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            statement.setInt(2, dId);
            statement.setString(3, cName);
            statement.setString(4, cr_no);

            int rowsUpdated = statement.executeUpdate();
            if (rowsUpdated == 0) {
                System.out.println("No course found with Course Code: " + cr_no);
            } else {
                System.out.println("Course with Course Code " + cr_no + " updated successfully.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public static void delete_course(String crs_code) {
        String sql = "DELETE FROM Course WHERE crs_code = ?";
        try (Connection connection = DB_Connection.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setString(1, crs_code);

            preparedStatement.executeUpdate();
            
            System.out.println("Course with Course Code " + crs_code + " deleted successfully.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void list_course(){
        List<Course> Courses = list_all_courses();

        // Print table header
        System.out.println("+----+--------------+------------------+------------------+");
        System.out.println("| ID | Dept. ID     | Course Code      | Course Name      |");
        System.out.println("+----+--------------+------------------+------------------+");

        // Print table data
        for (Course course : Courses) {
            System.out.printf("\n%3s %10s %15s %20s \n",
             course.getCrs_id(),course.getDept_id(),course.getCrs_code(),course.getCrs_name());
        }

        // Print table footer
        System.out.println("+----+--------------+-------------------+------------------+");
    }
    public static List<Course> list_all_courses(){
        List<Course> courses= new ArrayList<>();
        try(Connection connection= DB_Connection.getConnection();
            Statement statement= connection.createStatement();
            ResultSet resultSet= statement.executeQuery("SELECT * from Course")){

            while (resultSet.next()){
                int crs_id= resultSet.getInt("crs_id");
                int dept_id= resultSet.getInt("dept_id");
                String crs_code= resultSet.getString("crs_code");
                String crs_name= resultSet.getString("crs_name");
                
                courses.add(new Course(crs_id, dept_id, crs_code, crs_name));
            }
        }catch (SQLException e){
            e.printStackTrace();
            throw new RuntimeException(e);
        }
        return courses;
    }
    public static void BackupCourses() {
        try {
            // Get the path to the executing JAR file
            CodeSource codeSource = CourseCRUD.class.getProtectionDomain().getCodeSource();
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
            String savePath = jarDir + "\\backup\\backup2.sql";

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
    public static void RestoreCourse(String s) {
    try {
        /* Get the path to the JAR file being executed */
        CodeSource codeSource = CourseCRUD.class.getProtectionDomain().getCodeSource();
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
