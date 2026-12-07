package view; // khai báo package view chứa các lớp xử lý giao diện nhập xuất

import java.util.List; // giao diện danh sách chuẩn trong Java
import model.Shape; // lớp trừu tượng/cơ sở đại diện cho các hình học
import utils.Validator; // lớp tiện ích kiểm tra và đọc dữ liệu nhập hợp lệ

// Lớp giao diện console dùng để nhập thông tin hình học và hiển thị kết quả
public class ShapeView {

    // hiển thị tiêu đề chương trình tính toán hình học
    public void showHeader() {
        System.out.println("=====Calculator Shape Program=====");
    }

    // yêu cầu người dùng nhập chiều rộng hợp lệ của hình chữ nhật
    public double inputRectangleWidth() {
        return Validator.getDouble(
                "Please input side width of Rectangle: ", // lời nhắc nhập chiều rộng
                "Please enter number >0", // thông báo lỗi khi giá trị ngoài khoảng cho phép
                "Invalid!", // thông báo lỗi khi nhập sai định dạng số thực
                Double.MIN_VALUE, Double.MAX_VALUE); // giới hạn số thực dương hợp lệ
    }

    // yêu cầu người dùng nhập chiều dài của hình chữ nhật, phải lớn hơn hoặc bằng chiều rộng
    public double inputRectangleLength(double width) {
        return Validator.getDouble(
                "Please input side length of Rectangle: ", // lời nhắc nhập chiều dài
                "Please enter number >= " + width, // thông báo lỗi khi chiều dài nhỏ hơn chiều rộng
                "Invalid!", // thông báo lỗi khi nhập sai định dạng số thực
                width, Double.MAX_VALUE); // giới hạn tối thiểu bằng chiều rộng đã nhập
    }

    // yêu cầu người dùng nhập bán kính hợp lệ của hình tròn
    public double inputCircleRadius() {
        return Validator.getDouble(
                "Please input radius of Circle: ", // lời nhắc nhập bán kính
                "Please enter number >0", // thông báo lỗi khi bán kính không hợp lệ
                "Invalid!", // thông báo lỗi khi nhập sai định dạng số thực
                Double.MIN_VALUE, Double.MAX_VALUE); // giới hạn số thực dương hợp lệ
    }

    // yêu cầu người dùng nhập độ dài một cạnh (theo tên cạnh) của hình tam giác
    public double inputTriangleSide(String sideName) {
        return Validator.getDouble(
                "Please input side " + sideName + " of Triangle: ", // lời nhắc nhập cạnh tương ứng
                "Please enter number >0", // thông báo lỗi khi độ dài cạnh không hợp lệ
                "Invalid!", // thông báo lỗi khi nhập sai định dạng số thực
                Double.MIN_VALUE, Double.MAX_VALUE); // giới hạn số thực dương hợp lệ
    }

    // duyệt danh sách và in kết quả chi tiết của từng hình
    public void displayShapes(List<Shape> shapes) {
        for (Shape shape : shapes) {
            shape.printResult(); // gọi phương thức đa hình để in thông tin từng loại hình
        }
    }

    // hiển thị một thông báo văn bản ra màn hình console
    public void displayMessage(String message) {
        System.out.println(message);
    }
}