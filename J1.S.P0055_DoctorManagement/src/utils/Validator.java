package utils;

import java.util.Scanner; // dùng để đọc dữ liệu nhập từ người dùng qua console

// Lớp tiện ích kiểm tra và xác thực dữ liệu đầu vào từ bàn phím
public class Validator {

    private static final Scanner SCANNER = new Scanner(System.in); // đối tượng Scanner dùng chung cho toàn bộ lớp

    // ngăn không cho khởi tạo đối tượng từ bên ngoài vì chỉ dùng các phương thức tĩnh
    private Validator() {
    }

    // yêu cầu người dùng nhập cho đến khi nhận được một số nguyên hợp lệ trong khoảng [min, max]
    public static int getInt(String messageInfo, String messsageErrorOutOfRange,
            String messageErrorNumber, int min, int max) {
        int number = 0; // lưu giá trị số nguyên sau khi chuyển đổi
        boolean isValid = false; // cờ đánh dấu trạng thái nhập hợp lệ

        // lặp cho đến khi nhận được dữ liệu nhập hợp lệ
        while (!isValid) {
            try {
                System.out.print(messageInfo); // hiển thị thông báo yêu cầu nhập
                number = Integer.parseInt(SCANNER.nextLine()); // chuyển đổi dữ liệu nhập sang số nguyên

                // kiểm tra xem số có nằm trong phạm vi cho phép không
                if (number >= min && number <= max) {
                    isValid = true; // đánh dấu hợp lệ để thoát vòng lặp
                } else {
                    System.out.println(messsageErrorOutOfRange); // thông báo lỗi ngoài phạm vi
                }
            } catch (NumberFormatException e) {
                System.out.println(messageErrorNumber); // thông báo lỗi định dạng số không hợp lệ
            }
        }
        return number; // trả về số nguyên hợp lệ
    }

    // yêu cầu người dùng nhập cho đến khi nhận được một số thực hợp lệ trong khoảng [min, max]
    public static double getDouble(String messageInfo, String messsageErrorOutOfRange,
            String messageErrorNumber, double min, double max) {
        double number = 0; // lưu giá trị số thực sau khi chuyển đổi
        boolean isValid = false; // cờ đánh dấu trạng thái nhập hợp lệ

        // lặp cho đến khi nhận được dữ liệu nhập hợp lệ
        while (!isValid) {
            try {
                System.out.print(messageInfo); // hiển thị thông báo yêu cầu nhập
                number = Double.parseDouble(SCANNER.nextLine()); // chuyển đổi dữ liệu nhập sang số thực

                // kiểm tra xem số có nằm trong phạm vi cho phép không
                if (number >= min && number <= max) {
                    isValid = true; // đánh dấu hợp lệ để thoát vòng lặp
                } else {
                    System.out.println(messsageErrorOutOfRange); // thông báo lỗi ngoài phạm vi
                }
            } catch (NumberFormatException e) {
                System.out.println(messageErrorNumber); // thông báo lỗi định dạng số không hợp lệ
            }
        }
        return number; // trả về số thực hợp lệ
    }

    // yêu cầu người dùng nhập cho đến khi nhận được chuỗi khớp với biểu thức chính quy (REGEX)
    public static String getString(String messageInfo, String messageError,
            final String REGEX) {
        String str = ""; // lưu chuỗi người dùng nhập vào
        boolean isValid = false; // cờ đánh dấu trạng thái chuỗi hợp lệ

        // lặp cho đến khi chuỗi nhập vào khớp với định dạng yêu cầu
        while (!isValid) {
            System.out.print(messageInfo); // hiển thị thông báo yêu cầu nhập
            str = SCANNER.nextLine(); // đọc cả dòng văn bản từ bàn phím

            // kiểm tra chuỗi có khớp với biểu thức chính quy hay không
            if (str.matches(REGEX)) {
                isValid = true; // đánh dấu hợp lệ để thoát vòng lặp
            } else {
                System.out.println(messageError); // thông báo lỗi sai định dạng chuỗi
            }
        }

        return str; // trả về chuỗi hợp lệ
    }
}