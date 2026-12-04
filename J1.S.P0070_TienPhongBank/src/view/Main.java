/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package view;

import controller.Controller;
import java.util.Locale;
import java.util.ResourceBundle;
import model.Account;
import utils.Helper;
import utils.IConstant;
import utils.Validate;

/**
 *
 * @author win
 */

public class Main {
    public static void main(String[] args) {
        Controller control = new Controller();
        Helper.menu();
        int choice = Validate.getInt("Please enter 1-3: ", "Just 1->3", "Invalid!", 1, 3);

        switch (choice) {
            case 1:
                Locale.setDefault(new Locale("vi", "VN"));
                break;
            case 2:
                Locale.setDefault(new Locale("en", "US"));
                break;
            case 3:
                System.exit(0);
                break;
        }

        ResourceBundle resourceBundle = ResourceBundle.getBundle("resources/Language");
        control.login(resourceBundle);    
    }

}
