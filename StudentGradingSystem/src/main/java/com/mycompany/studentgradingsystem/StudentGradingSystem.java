/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.studentgradingsystem;

import java.text.ParseException;  
/**
 *
 * @author 15702111 Olayinka V. Babatunde
 */

public class StudentGradingSystem {
    
    public static void main(String[] args) throws ParseException {
        // Initialize the database for all classes
        StudentCRUD studentcrud;
        StudentCRUD.initializeDatabase();
        //CourseCRUD coursecrud;
        //CourseCRUD.initializeDatabase();
        DepartmentCRUD departmentcrud;
        DepartmentCRUD.initializeDatabase();
        //GradesCRUD gradescrud;
        //GradesCRUD.initializeDatabase();
        //AttendanceCRUD attendancecrud;
        //AttendanceCRUD.initializeDatabase();

        studentcrud = new StudentCRUD();
        //coursecrud = new CourseCRUD();
        departmentcrud = new DepartmentCRUD();
        //gradescrud = new GradesCRUD();
        //attendancecrud = new AttendanceCRUD();

        // Test Student Class
        Student student1 = new Student(1, "12345", "John", "Smith", "M".charAt(0), "USA", java.sql.Date.valueOf("2002-02-02") );
        Student student2 = new Student(2, "65283", "Philip", "Ade", "M".charAt(0), "Nigeria",java.sql.Date.valueOf("2003-10-10") );
        Student student3 = new Student(3, "78965", "Kemal", "Salih", "M".charAt(0), "TRNC",java.sql.Date.valueOf("2000-12-12") );
        Student student4 = new Student(4, "32154", "Ayse", "Cengiz", "F".charAt(0), "Turkey",java.sql.Date.valueOf("2000-01-01") );
        Student student5 = new Student(5, "98745", "Jasmin", "Faruq", "F".charAt(0), "Egypt",java.sql.Date.valueOf("2002-11-07") );
        //Add students
        StudentCRUD.add_student(student1);
        StudentCRUD.add_student(student2);
        StudentCRUD.add_student(student3);
        StudentCRUD.add_student(student4);
        StudentCRUD.add_student(student5);
        
        System.out.println("Before update:");
        StudentCRUD.list_student();
        //Backup students
        StudentCRUD.BackupStudents();
        // Edit student
        StudentCRUD.edit_student( 1, "12345", "John", "Snow", "M".charAt(0), "UK", java.sql.Date.valueOf("2001-09-09"));
        System.out.println("After update:");
        StudentCRUD.list_student();
        // Delete student
        StudentCRUD.delete_student("78965");
        // Print table after delete
        System.out.println("After delete:");
        StudentCRUD.list_student();
        //Restore students to original table
        //StudentCRUD.Restoredbfromsql("backup1.sql");
        
        //System.out.println("After Backup:");
        //StudentCRUD.list_student();
        
        // Test Course Class
        //Course crs1 = new Course(1,1,"ITEC314","Java");
        //Course crs2 = new Course(2,2,"CMPE115","Algebra");
        //Course crs3 = new Course(3,3,"ECON101","Economics");
        //Course crs4 = new Course(4,4,"BUSS103","Business");
        //Course crs5 = new Course(5,5,"LAW522","Ethics");
        //Add courses
        //CourseCRUD.add_course(crs1);
        //CourseCRUD.add_course(crs2);
        //CourseCRUD.add_course(crs3);
        //CourseCRUD.add_course(crs4);
        //CourseCRUD.add_course(crs5);
        
        //System.out.println("Before update:");
        //CourseCRUD.list_course();
        // Edit course
        //CourseCRUD.edit_course(1, 1, "ITEC215", "C++");
        //System.out.println("After update:");
        //CourseCRUD.list_course();
        // Delete course
        //CourseCRUD.delete_course("ECON101");
        // Print table after delete
        //System.out.println("After delete:");
        //CourseCRUD.list_course();
        
        // Test Department Class
        Department dept1 = new Department(1,"Information Technology");
        Department dept2 = new Department(2,"Computer Science");
        Department dept3 = new Department(3,"Economics");
        Department dept4 = new Department(4,"Business");
        Department dept5 = new Department(5,"Law");
        //Add departments
        DepartmentCRUD.add_department(dept1);
        DepartmentCRUD.add_department(dept2);
        DepartmentCRUD.add_department(dept3);
        DepartmentCRUD.add_department(dept4);
        DepartmentCRUD.add_department(dept5);
        
        System.out.println("Before update:");
        DepartmentCRUD.list_department();
        // Edit department
        DepartmentCRUD.edit_department(3, "Business");
        System.out.println("After update:");
        DepartmentCRUD.list_department();
        // Delete department
        DepartmentCRUD.delete_department(3);
        // Print table after delete
        System.out.println("After delete:");
        DepartmentCRUD.list_department();
        
        // Test Grades Class
        //Grades grd1 = new Grades(1,1,1,90f,98f,96f,"PASS");
        //Grades grd2 = new Grades(2,2,2,80f,78f,76f,"PASS");
        //Grades grd3 = new Grades(3,3,3,50f,58f,56f,"PASS");
        //Grades grd4 = new Grades(4,4,4,40f,48f,46f,"FAIL");
        //Grades grd5 = new Grades(5,5,5,30f,38f,36f,"FAIL");
        //Add grades
        //GradesCRUD.add_grades(grd1);
        //GradesCRUD.add_grades(grd2);
        //GradesCRUD.add_grades(grd3);
        //GradesCRUD.add_grades(grd4);
        //GradesCRUD.add_grades(grd5);
        
        //System.out.println("Before update:");
        //GradesCRUD.list_grades();
        // Edit grade
        //GradesCRUD.edit_gradees(3, 3, 3, 20f, 40f, 50f, "FAIL");
        //System.out.println("After update:");
        //GradesCRUD.list_grades();
        // Delete grade
        //GradesCRUD.delete_grades(3);
        // Print table after delete
        //System.out.println("After delete:");
        //GradesCRUD.list_grades();
        
        // Test Attendance Class
        //Attendance att1 = new Attendance(1,1,1,java.sql.Date.valueOf("2024-12-12"));
        //Attendance att2 = new Attendance(2,2,2,java.sql.Date.valueOf("2024-12-12"));
        //Attendance att3 = new Attendance(3,3,3,java.sql.Date.valueOf("2024-12-12"));
        //Attendance att4 = new Attendance(4,4,4,java.sql.Date.valueOf("2024-11-12"));
        //Attendance att5 = new Attendance(5,5,5,java.sql.Date.valueOf("2024-10-10"));
        //Add attendance
        //AttendanceCRUD.add_attendance(att1);
        //AttendanceCRUD.add_attendance(att2);
        //AttendanceCRUD.add_attendance(att3);
        //AttendanceCRUD.add_attendance(att4);
        //AttendanceCRUD.add_attendance(att5);
        
        //System.out.println("Before update:");
        //AttendanceCRUD.list_attendance();
        // Edit attendance
        //AttendanceCRUD.edit_attendance(3, 3, 3, java.sql.Date.valueOf("2024-09-11"));
        //System.out.println("After update:");
        //AttendanceCRUD.list_attendance();
        // Delete attendance
        //AttendanceCRUD.delete_attendance(3);
        // Print table after delete
        //System.out.println("After delete:");
        //AttendanceCRUD.list_attendance();
    }
}
