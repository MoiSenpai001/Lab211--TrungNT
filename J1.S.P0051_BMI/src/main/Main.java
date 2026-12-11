/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main;

/**
 *
 * @author win
 */
import java.util.Scanner; // dùng để đọc dữ liệu nhập từ bàn phím

// Lớp chính thực hiện chương trình máy tính thường và tính chỉ số BMI
public class Main {

    // điểm bắt đầu của ứng dụng
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // khởi tạo đối tượng Scanner dùng chung

        // vòng lặp vô hạn hiển thị menu và xử lý lựa chọn của người dùng
        while (true) {
            System.out.println("========= Calculator Program ========="); // in tiêu đề chương trình
            System.out.println("1. Normal Calculator"); // lựa chọn 1: máy tính cơ bản
            System.out.println("2. BMI Calculator"); // lựa chọn 2: tính chỉ số BMI
            System.out.println("3. Exit"); // lựa chọn 3: thoát chương trình

            int choice = getInt(sc, "Please choice one option: ", 1, 3); // nhận lựa chọn hợp lệ từ 1 đến 3

            // rẽ nhánh theo lựa chọn người dùng nhập
            switch (choice) {
                case 1:
                    handleNormal(sc); // gọi hàm xử lý máy tính cơ bản
                    break; // thoát khỏi switch
                case 2:
                    handleBMI(sc); // gọi hàm xử lý tính chỉ số BMI
                    break; // thoát khỏi switch
                case 3:
                    System.exit(0); // kết thúc chương trình
                    break; // thoát khỏi switch
            }
        }
    }

    // yêu cầu người dùng nhập số nguyên hợp lệ trong khoảng [min, max]
    private static int getInt(Scanner sc, String msg, int min, int max) {
        while (true) { // lặp cho đến khi nhập được số nguyên hợp lệ
            try {
                System.out.print(msg); // in thông báo yêu cầu nhập
                int n = Integer.parseInt(sc.nextLine()); // đọc chuỗi nhập và ép kiểu sang int
                if (n >= min && n <= max) { // kiểm tra số có nằm trong [min, max] không
                    return n; // trả về số nguyên hợp lệ
                }
                System.out.println("Just be " + min + "->" + max); // thông báo lỗi nếu ngoài phạm vi
            } catch (NumberFormatException e) { // bắt lỗi khi người dùng nhập không phải số nguyên
                System.out.println("Invalid!"); // thông báo lỗi định dạng
            }
        }
    }

    // yêu cầu người dùng nhập một số thực (double) hợp lệ
    private static double getDouble(Scanner sc, String msg) {
        while (true) { // lặp cho đến khi nhập được số thực hợp lệ
            try {
                System.out.print(msg); // in thông báo yêu cầu nhập
                return Double.parseDouble(sc.nextLine()); // đọc chuỗi nhập và ép kiểu sang double
            } catch (NumberFormatException e) { // bắt lỗi khi người dùng nhập không phải số thực
                System.out.println("Invalid!"); // thông báo lỗi định dạng
            }
        }
    }

    // xử lý chức năng máy tính thường (tính liên tiếp theo bộ nhớ tạm)
    private static void handleNormal(Scanner sc) {
        System.out.println("----- Normal Calculator -----"); // in tiêu đề chức năng
        double a = getDouble(sc, "Enter number: "); // nhập số hạng đầu tiên (lưu kết quả tạm)

        while (true) { // lặp để nhập toán tử và số tiếp theo
            System.out.print("Enter Operator: "); // yêu cầu nhập toán tử
            String op = sc.nextLine().trim(); // đọc toán tử và xóa khoảng trắng thừa

            if (op.equals("=")) { // nếu nhập dấu "=" thì kết thúc phép tính
                System.out.println("Result: " + a); // in kết quả cuối cùng
                break; // thoát vòng lặp để quay về menu chính
            }

            if (!op.matches("^[\\+\\-\\*/\\^]$")) { // kiểm tra toán tử có thuộc (+, -, *, /, ^) không
                System.out.println("Please input (+, -, *, /, ^)"); // nhắc nhập lại đúng toán tử
                continue; // bỏ qua lượt hiện tại và yêu cầu nhập lại toán tử
            }

            double b = getDouble(sc, "Enter number: "); // nhập số hạng tiếp theo

            try {
                // thực hiện phép tính tương ứng với toán tử đã nhập
                switch (op) {
                    case "+":
                        a += b; // phép cộng
                        break;
                    case "-":
                        a -= b; // phép trừ
                        break;
                    case "*":
                        a *= b; // phép nhân
                        break;
                    case "/":
                        if (b == 0) { // kiểm tra chia cho 0
                            throw new ArithmeticException("Can not divide with 0!"); // ném ngoại lệ nếu mẫu số bằng 0
                        }
                        a /= b; // phép chia
                        break;
                    case "^":
                        a = Math.pow(a, b); // phép lũy thừa a^b
                        break;
                }
                System.out.println("Memory: " + a); // in kết quả tạm thời sau phép tính
            } catch (ArithmeticException e) { // bắt lỗi chia cho 0
                System.out.println(e.getMessage()); // in thông báo lỗi chia cho 0
            }
        }
    }

    // xử lý chức năng tính chỉ số BMI và phân loại thể trạng
    private static void handleBMI(Scanner sc) {
        System.out.println("----- BMI Calculator -----"); // in tiêu đề chức năng
        double weight = getDouble(sc, "Enter Weight(kg): "); // nhập cân nặng (kg)
        double height = getDouble(sc, "Enter Height(cm): "); // nhập chiều cao (cm)

        double bmi = weight / Math.pow(height / 100, 2); // đổi chiều cao sang mét và tính BMI = weight / (height/100)^2
        String status; // biến lưu trạng thái thể trạng theo chỉ số BMI

        // phân loại thể trạng dựa trên giá trị BMI
        if (bmi < 19) {
            status = "UNDER STANDARD"; // thiếu cân
        } else if (bmi <= 25) {
            status = "STANDARD"; // bình thường
        } else if (bmi <= 30) {
            status = "OVER WEIGHT"; // thừa cân
        } else if (bmi <= 40) {
            status = "FAT"; // béo phì
        } else {
            status = "VERY FAT"; // rất béo phì
        }

        System.out.printf("BMI Number: %.2f\n", bmi); // in chỉ số BMI làm tròn 2 chữ số thập phân
        System.out.println("BMI Status: " + status); // in kết quả phân loại thể trạng
    }
}
