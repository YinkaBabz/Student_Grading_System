/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.studentgradingsystem;

import java.util.Date;
/**
 *
 * @author 15702111 Olayinka V. Babatunde
 */
public class Student {
    private int std_id;
    private String std_no;
    private String std_name;
    private String std_surname;
    private char gender;
    private String nationality;
    private Date birthday;
    
    public Student(int std_id, String std_no, String std_name, String std_surname, char gender, String nationality, Date birthday){
        this.std_id = std_id;
        this.std_no = std_no;
        this.std_name = std_name;
        this.std_surname = std_surname;
        this.gender = gender;
        this.nationality = nationality;
        this.birthday = birthday;
    }
    
    public int getStd_id(){
        return std_id;
    }
    
    public void setStd_id(int std_id) {
        this.std_id = std_id;
    }
 
    public String getStd_no() {
        return std_no;
    }

    public void setStd_no(String std_no) {
        this.std_no = std_no;
    }

    public String getStd_name() {
        return std_name;
    }

    public void setStd_name(String std_name) {
        this.std_name = std_name;
    }

    public String getStd_surname() {
        return std_surname;
    }

    public void setStd_surname(String std_surname) {
        this.std_surname = std_surname;
    }

    public char getGender() {
        return gender;
    }

    public void setGender(char gender) {
        this.gender = gender;
    }

    public String getNationality() {
        return nationality;
    }

    public void setNationality(String nationality) {
        this.nationality = nationality;
    }

    public Date getBirthday() {
        return birthday;
    }

    public void setBirthday(Date birthday) {
        this.birthday = birthday;
    }
}
