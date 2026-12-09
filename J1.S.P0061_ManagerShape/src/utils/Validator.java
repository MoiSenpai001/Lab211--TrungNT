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
     * Trả về giá trị số thực (double) hợp lệ được nhập từ bàn phím.
     *
     * @param messageInfo Thông báo hướng dẫn người dùng nhập dữ liệu.
     * @param messageErrorOutOfRange Thông báo lỗi khi giá trị nằm ngoài khoảng cho phép.
     * @param messageErrorInvalidNumber Thông báo lỗi khi dữ liệu nhập không phải là số thực hợp lệ.
     * @param min Giá trị giới hạn nhỏ nhất.
     * @param max Giá trị giới hạn lớn nhất.
     * @return Giá trị số thực hợp lệ đã nhập.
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
