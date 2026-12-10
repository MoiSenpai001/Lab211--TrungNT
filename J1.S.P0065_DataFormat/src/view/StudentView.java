package view; // khai báo package chứa lớp giao diện

import java.util.HashMap; // dùng để nhận bảng thống kê phần trăm
import java.util.List; // dùng để nhận danh sách sinh viên
import model.Student; // nhập lớp Student để hiển thị thông tin
import utils.Validator; // nhập lớp Validator để kiểm tra dữ liệu nhập

// Lớp giao diện chịu trách nhiệm nhập dữ liệu và hiển thị kết quả ra màn hình
public class StudentView {

    // nhập thông tin và điểm số của một sinh viên mới
    public Student inputStudent() {
        String name = Validator.getString("Name: ", "Invalid name!", "^[A-Za-z0-9\\s]+$"); // nhập tên sinh viên
        String className = Validator.getString("Classes: ", "Invalid class name!", "^[A-Za-z0-9]+$"); // nhập tên lớp
        double maths = Validator.getDouble("Maths: ", "Maths is less than equal ten",
                "Maths is greater than equal zero", "Maths is digit", 0, 10); // nhập điểm Toán [0..10]
        double chemistry = Validator.getDouble("Chemistry: ", "Chemistry is less than equal ten",
                "Chemistry is greater than equal zero", "Chemistry is digit", 0, 10); // nhập điểm Hóa [0..10]
        double physics = Validator.getDouble("Physics: ", "Physics is less than equal ten",
                "Physics is greater than equal zero", "Physics is digit", 0, 10); // nhập điểm Lý [0..10]
        return new Student(name, className, maths, chemistry, physics);
    }

    // hỏi người dùng có muốn tiếp tục nhập thêm sinh viên hay không (Y/N)
    public boolean askContinue() {
        String choose = Validator.getString("Do you want to enter more student information?(Y/N): ",
                "Just be Y or N", "[YNyn]");
        return choose.equalsIgnoreCase("Y"); // trả về true nếu người dùng chọn Y
    }

    // hiển thị thông tin chi tiết của danh sách sinh viên
    public void displayStudents(List<Student> students) {
        int count = 0; // biến đếm số thứ tự sinh viên
        for (Student student : students) {
            System.out.println("------ Student" + (++count) + " Info ------");
            System.out.println("Name: " + student.getName());
            System.out.println("Class: " + student.getClassName());
            System.out.printf("AVG: %.1f\n", student.getAverage()); // in điểm trung bình làm tròn 1 chữ số thập phân
            System.out.println("Type: " + student.getType());
        }
    }

    // hiển thị thống kê phần trăm từng loại học lực
    public void displayClassification(HashMap<String, Double> stats) {
        System.out.println("--------Classification Info -----");
        for (String key : stats.keySet()) {
            System.out.println(key + ": " + String.format("%.1f", stats.get(key)) + "%"); // in phần trăm từng loại
        }
    }

    // in thông báo ra màn hình console
    public void displayMessage(String message) {
        System.out.println(message);
    }
}
