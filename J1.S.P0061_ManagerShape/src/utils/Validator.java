/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package utils;

import java.util.Scanner;

/**
 *
 * @author win
 */
public class Validator {

    private static final Scanner SCANNER = new Scanner(System.in);

    private Validator() {

    }

    /**
     * Returns a valid double value scanned from the input.
     *
     * @param messageInfo The message to be printed instructing the user to
     * input.
     * @param messageErrorOutOfRange The message to be printed if the parsed
     * value is out of range.
     * @param messageErrorInvalidNumber The message to be printed if the input
     * does not contain a parsable double.
     * @param min The minimum limit value.
     * @param max The maximum limit value.
     * @return The valid double value scanned from the input.
     */
    public static double getDouble(
            String messageInfo,
            String messageErrorOutOfRange,
            String messageErrorInvalidNumber,
            double min, double max) {

        double number = 0;
        boolean isValid = false; // Khởi tạo cờ kiểm tra

        // Vòng lặp chạy chừng nào isValid vẫn còn là false nghĩa là nhập chưa thành công
        while (!isValid) {
            try {
                System.out.print(messageInfo);
                number = Double.parseDouble(SCANNER.nextLine());

                if (number >= min && number <= max) {
                    isValid = true; // Đánh dấu hợp lệ để thoát vòng lặp
                } else {
                    System.out.println(messageErrorOutOfRange);
                }
            } catch (NumberFormatException e) {
                System.out.println(messageErrorInvalidNumber);
            }
        }

        return number; // Chỉ return sau khi vòng lặp đã hoàn thành
    }
}
