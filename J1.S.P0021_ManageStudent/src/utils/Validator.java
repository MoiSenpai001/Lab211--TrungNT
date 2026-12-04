/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package utils;

import java.util.Scanner;

/**
 * @author Tuandz
 */
public class Validator {

    private static final Scanner SCANNER = new Scanner(System.in);

    private Validator() {
    }

    public static int getInt(String messageInfo, String messsageErrorOutOfRange,
            String messageErrorNumber, int min, int max) {
        int number = 0;
        boolean isValid = false; // Khởi tạo cờ kiểm tra

        while (!isValid) { // Vòng lặp sẽ tiếp tục chạy nếu isValid vẫn là false
            try {
                System.out.print(messageInfo);
                number = Integer.parseInt(SCANNER.nextLine());
                if (number >= min && number <= max) {
                    isValid = true; // Đánh dấu là đã nhập đúng để thoát vòng lặp
                } else {
                    System.out.println(messsageErrorOutOfRange);
                }
            } catch (NumberFormatException e) {
                System.out.println(messageErrorNumber);
            }
        }
        return number; // Chỉ return sau khi vòng lặp đã kết thúc
    }

    public static double getDouble(String messageInfo, String messsageErrorOutOfRange,
            String messageErrorNumber, double min, double max) {
        double number = 0;
        boolean isValid = false; // Khởi tạo cờ kiểm tra

        while (!isValid) { // Vòng lặp sẽ tiếp tục chạy nếu isValid vẫn là false
            try {
                System.out.print(messageInfo);
                number = Double.parseDouble(SCANNER.nextLine());
                if (number >= min && number <= max) {
                    isValid = true; // Đánh dấu là đã nhập đúng để thoát vòng lặp
                } else {
                    System.out.println(messsageErrorOutOfRange);
                }
            } catch (NumberFormatException e) {
                System.out.println(messageErrorNumber);
            }
        }
        return number; // Chỉ return sau khi vòng lặp đã kết thúc
    }

    public static String getString(String messageInfo, String messageError,
            final String REGEX) {
        String str = "";
        boolean isValid = false;

        while (!isValid) {
            System.out.print(messageInfo);
            str = SCANNER.nextLine();
            if (str.matches(REGEX)) {
                isValid = true;
            } else {
                System.out.println(messageError);
            }
        }

        return str;
    }
}
