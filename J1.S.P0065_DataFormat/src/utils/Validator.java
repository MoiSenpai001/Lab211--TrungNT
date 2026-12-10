/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package utils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

/**
 *
 * @author win
 */
// Lớp tiện ích kiểm tra và đọc dữ liệu hợp lệ từ bàn phím
public class Validator {

    private static final Scanner SCANNER = new Scanner(System.in); // đối tượng Scanner dùng chung

    // hàm khởi tạo private để ngăn việc tạo đối tượng từ bên ngoài
    private Validator() {

    }

    // yêu cầu người dùng nhập số nguyên hợp lệ trong khoảng [min, max]
    public static int getInt(String messageInfo, String messsageErrorOutOfRange1, String messsageErrorOutOfRange2,
            String messageErrorNumber, int min, int max) {
        do {
            try {
                System.out.print(messageInfo);
                int number = Integer.parseInt(SCANNER.nextLine()); // ép kiểu chuỗi nhập sang số nguyên
                if (number >= min && number <= max) {
                    return number; // trả về số hợp lệ
                } else if (number > max) {
                    System.out.println(messsageErrorOutOfRange1); // thông báo lỗi vượt quá max
                } else {
                    System.out.println(messsageErrorOutOfRange2); // thông báo lỗi nhỏ hơn min
                }
            } catch (NumberFormatException e) {
                System.out.println(messageErrorNumber); // thông báo lỗi sai định dạng số
            }
        } while (true);
    }

    // yêu cầu người dùng nhập số thực hợp lệ trong khoảng [min, max]
    public static double getDouble(String messageInfo, String messsageErrorOutOfRange1,String messsageErrorOutOfRange2,
            String messageErrorNumber, double min, double max) {
        do {
            try {
                System.out.print(messageInfo);
                double number = Double.parseDouble(SCANNER.nextLine()); // ép kiểu chuỗi nhập sang số thực
                if (number >= min && number <= max) {
                    return number; // trả về số hợp lệ
                } else if (number > max) {
                    System.out.println(messsageErrorOutOfRange1); // thông báo lỗi vượt quá max
                } else {
                    System.out.println(messsageErrorOutOfRange2); // thông báo lỗi nhỏ hơn min
                }
            } catch (NumberFormatException e) {
                System.out.println(messageErrorNumber); // thông báo lỗi sai định dạng số
            }
        } while (true);
    }

    // yêu cầu người dùng nhập chuỗi khớp với biểu thức chính quy REGEX
    public static String getString(String messageInfo, String messageError, final String REGEX) {
        do {
            System.out.print(messageInfo);
            String str = SCANNER.nextLine();
            if (str.matches(REGEX)) {
                return str; // trả về chuỗi hợp lệ
            }
            System.out.println(messageError); // thông báo lỗi không khớp định dạng
        } while (true);
    }

    // yêu cầu người dùng nhập ngày tháng hợp lệ theo định dạng REGEX và trong khoảng [min, max]
    public static Date getDate(String messageInfo, String messsageErrorOutOfRange,
            String messageErrorDate, final String REGEX,
            Date min, Date max) {
        SimpleDateFormat dateFormat = new SimpleDateFormat(REGEX);
        dateFormat.setLenient(false); // kiểm tra ngày tháng nghiêm ngặt
        do {
            System.out.print(messageInfo);
            try {
                Date date = dateFormat.parse(SCANNER.nextLine()); // phân tích chuỗi thành đối tượng Date
                if (date.compareTo(min) >= 0 && date.compareTo(max) <= 0) {
                    return date; // trả về ngày hợp lệ
                }
                System.out.println(messsageErrorOutOfRange); // thông báo ngày ngoài khoảng cho phép
            } catch (ParseException e) {
                System.out.println(messageErrorDate); // thông báo lỗi sai định dạng ngày
            }
        } while (true);
    }

}
