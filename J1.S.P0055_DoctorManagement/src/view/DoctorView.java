/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package view;

import java.util.ArrayList;
import utils.Validator;

/**
 *
 * @author Tuan Tran
 */
public class DoctorView {

    private String header;
    private String body;
    private String mess;
    private String error;
    ArrayList<String> menu = new ArrayList<>();

    public void addItem(String s) {
        menu.add(s);
    }

    public void showMenu() {
        System.out.println("========= Doctor Management Program =========");
        for (int i = 0; i < menu.size(); i++) {
            System.out.println((i + 1) + ". " + menu.get(i));
        }
    }

    public int getChoice() {
        return Validator.getInt(
                "Enter your choice: ",
                "Number must be in range [1, " + menu.size() + "].",
                "Invalid format! Please enter an integer.",
                1, menu.size());
    }

    public String getCode() {
        // Regex handles "DOC" followed by whitespace and digits
        return Validator.getString(
                "Enter Code: ",
                "Input does not match the required format.",
                "DOC\\s\\d+");
    }

    public String getName() {
        return Validator.getString(
                "Enter Name: ",
                "Error: Name cannot be empty",
                "^(?!\\s*$).+");
    }

    public String getSpecialization() {
        return Validator.getString(
                "Enter Specialization: ",
                "Error: Specialization cannot be empty",
                "^(?!\\s*$).+");
    }

    public int getAvailability() {
        return Validator.getInt(
                "Enter Availability: ",
                "Error: Availability must be a non-negative number!",
                "Error: Availability must be a non-negative number!",
                0, Integer.MAX_VALUE);
    }

    public String getKeySearch() {
        return Validator.getString(
                "Enter search term: ",
                "Error: Search term cannot be empty",
                "^(?!\\s*$).+");
    }

    public void setHeader(String header) {
        this.header = header;
    }

    public void setBody(String body) {
        this.body = body;
    }

    public void setMess(String mess) {
        this.mess = mess;
    }

    public void setError(String error) {
        this.error = error;
    }

    public void setMenu(ArrayList<String> menu) {
        this.menu = menu;
    }

    public void displayMessages() {
        System.out.println(mess);
    }

    public void displayErrorMessages() {
        System.out.println(error);
    }

    public void displayDoctors() {
        System.out.println(header);
        System.out.println(body);
    }

}