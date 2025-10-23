/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.studentgradingsystem;


import java.awt.HeadlessException;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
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
import java.util.Date;
import java.util.concurrent.TimeUnit;
import javax.swing.JOptionPane;

/**
 *
 * @author 15702111 Olayinka V. Babatunde
 */
public class StudentCRUD {
    private static final Logger logger = Logger.getLogger(StudentCRUD.class.getName());
    
    public static void initializeDatabase() {
        try (Connection connection = DB_Connection.getConnection();
             Statement statement = connection.createStatement()) {
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void add_student(Student std) {
        String sql = "INSERT INTO Students (std_id,std_no,std_name,std_surname,std_gender,std_nationality,std_birthday)"
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DB_Connection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, std.getStd_id());
            ps.setString(2, std.getStd_no());
            ps.setString(3, std.getStd_name());
            ps.setString(4, std.getStd_surname());
            ps.setString(5, String.valueOf(std.getGender()));
            ps.setString(6, std.getNationality());
            ps.setString(7, String.valueOf(std.getBirthday()));

            ps.executeUpdate();
        } catch (SQLException ex) {
            throw new RuntimeException(ex);
        }
    }
    
    public static void edit_student(int id,String std_no,String newName,String newSurname,
            char newGender, String newNationality, Date newBirthday){
        String sql = "UPDATE Students SET std_id = ?, std_name = ?, std_surname = ?, std_gender = ? ,std_nationality = ?, std_birthday = ? "
                + "WHERE std_no = ?";

        try (Connection connection = DB_Connection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            statement.setString(2, newName);
            statement.setString(3, newSurname);
            statement.setString(4, String.valueOf(newGender));
            statement.setString(5, newNationality);
            statement.setDate(6, (java.sql.Date) newBirthday);
            statement.setString(7, std_no);
            int rowsUpdated = statement.executeUpdate();
            if (rowsUpdated == 0) {
                System.out.println("No student found with Student Number: " + std_no);
            } else {
                System.out.println("Student with Student Number " + std_no + " updated successfully.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public static void delete_student(String std_no) {
        String sql = "DELETE FROM Students WHERE std_no = ?";
        try (Connection connection = DB_Connection.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setString(1, std_no);

            preparedStatement.executeUpdate();
            
            System.out.println("Student with Student Number " + std_no + " deleted successfully.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void list_student(){
        List<Student> Students = list_all_students();

        // Print table header
        System.out.println("+----+--------------+------------------+------------------+--------+-----------------+-------------+");
        System.out.println("| ID | Student No   | Student Name     | Student Surname  | Gender |    Nationality  |   Birthday  |");
        System.out.println("+----+--------------+------------------+------------------+--------+-----------------+-------------+");

        // Print table data
        for (Student student : Students) {
            System.out.printf("\n%3s %10s %15s %20s %12s %15s %17s\n",
             student.getStd_id(),student.getStd_no(),student.getStd_name(),student.getStd_surname(),student.getGender(),
             student.getNationality(),student.getBirthday());
        }

        // Print table footer
        System.out.println("+----+--------------+------------------+------------------+--------+-----------------+-------------+");
    }
    public static List<Student> list_all_students(){
        List<Student> students= new ArrayList<>();
        try(Connection connection= DB_Connection.getConnection();
            Statement statement= connection.createStatement();
            ResultSet resultSet= statement.executeQuery("SELECT * from Students")){

            while (resultSet.next()){
                int std_id= resultSet.getInt("std_id");
                String std_no= resultSet.getString("std_no");
                String std_name= resultSet.getString("std_name");
                String std_surname= resultSet.getString("std_surname");
                char gender= resultSet.getString("std_gender").charAt(0);
                String nationality= resultSet.getString("std_nationality");
                Date birthday= resultSet.getDate("std_birthday");
                
                students.add(new Student(std_id, std_no, std_name, std_surname, gender, nationality, birthday ));
            }
        }catch (SQLException e){
            e.printStackTrace();
            throw new RuntimeException(e);
        }
        return students;
    }
    
    public static void BackupStudents() {
        try {
            // Get the path to the executing JAR file
            CodeSource codeSource = StudentCRUD.class.getProtectionDomain().getCodeSource();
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
            String savePath = jarDir + "\\backup\\backup1.sql";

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
    public static void RestoreStudent(String s) {
    try {
        /* Get the path to the JAR file being executed */
        CodeSource codeSource = StudentCRUD.class.getProtectionDomain().getCodeSource();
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
