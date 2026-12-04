/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controller;

import model.Account;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import utils.Helper;
import utils.IConstant;
import utils.Validate;

/**
 *
 * @author win
 */
public class Controller {

    public List<Account> listAccount = new ArrayList<Account>() {
        {
            add(new Account("1029817261", "tuan26062002"));
            add(new Account("1039817261", "minh12345677"));
            add(new Account("1049817261", "chung3245677"));
            add(new Account("1059817261", "dhdi129YIUQWIE"));
        }
    };

    public void login(ResourceBundle resourceBundle) {
        while (true) {
            String account = Validate.getString(
                    resourceBundle.getString("account"),
                    resourceBundle.getString("accountInvalid"),
                    IConstant.ACCOUNT_NUMBER);

            String password = Validate.getString(
                    resourceBundle.getString("password"),
                    resourceBundle.getString("passwordInvalid"),
                    IConstant.PASSWORD);
            if (authentication(account, password)) {
                String captchaGenerate = Helper.generateCaptcha(IConstant.CAPTCHA_LENGTH);
                System.out.println(resourceBundle.getString("captcha") + captchaGenerate);
                if (Validate.verifyCaptcha(
                        resourceBundle.getString("inputCaptcha"),
                        resourceBundle.getString("captchaInvalid"),
                        captchaGenerate
                )) {
                    System.out.println(resourceBundle.getString("loginSuccess"));
                }
                break;
            } else {
                System.out.println(resourceBundle.getString("loginFailed"));
            }
        }

    }

    public boolean authentication(String account, String password) {
        for (Account a : listAccount) {
            if (account.equals(a.getAccount()) && password.equals(a.getPassword())) {
                return true;
            }
        }
        return false;
    }
}
