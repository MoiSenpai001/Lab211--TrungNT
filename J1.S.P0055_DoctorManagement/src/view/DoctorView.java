package view;

import java.util.ArrayList; // dùng để lưu trữ danh sách các mục menu
import utils.Validator; // dùng để kiểm tra tính hợp lệ của dữ liệu nhập từ người dùng

// Lớp giao diện console chịu trách nhiệm nhập dữ liệu và hiển thị kết quả ra màn hình
public class DoctorView {

    private String header; // lưu chuỗi tiêu đề bảng danh sách bác sĩ
    private String body; // lưu chuỗi nội dung các dòng của bảng
    private String mess; // lưu chuỗi thông báo trạng thái thành công
    private String error; // lưu chuỗi thông báo lỗi
    ArrayList<String> menu = new ArrayList<>(); // danh sách lưu các lựa chọn của menu chính

    // thêm một mục lựa chọn mới vào danh sách menu
    public void addItem(String s) {
        menu.add(s);
    }

    // in tiêu đề chương trình và toàn bộ các mục menu ra màn hình
    public void showMenu() {
        System.out.println("========= Doctor Management Program ========="); // in tiêu đề chương trình
        // duyệt và in từng mục menu kèm số thứ tự bắt đầu từ 1
        for (int i = 0; i < menu.size(); i++) {
            System.out.println((i + 1) + ". " + menu.get(i));
        }
    }

    // yêu cầu người dùng nhập lựa chọn menu hợp lệ trong khoảng từ 1 đến số lượng mục menu
    public int getChoice() {
        return Validator.getInt(
                "Enter your choice: ",
                "Number must be in range [1, " + menu.size() + "].",
                "Invalid format! Please enter an integer.",
                1, menu.size());
    }

    // yêu cầu người dùng nhập mã bác sĩ đúng định dạng "DOC <số>" (ví dụ: DOC 1)
    public String getCode() {
        return Validator.getString(
                "Enter Code: ",
                "Input does not match the required format.",
                "DOC\\s\\d+"); // biểu thức chính quy yêu cầu chữ DOC, một khoảng trắng và các chữ số
    }

    // yêu cầu người dùng nhập tên bác sĩ (không được để trống hoặc chỉ chứa dấu cách)
    public String getName() {
        return Validator.getString(
                "Enter Name: ",
                "Error: Name cannot be empty",
                "^(?!\\s*$).+"); // biểu thức chính quy đảm bảo chuỗi có ít nhất một ký tự không phải khoảng trắng
    }

    // yêu cầu người dùng nhập chuyên khoa (không được để trống hoặc chỉ chứa dấu cách)
    public String getSpecialization() {
        return Validator.getString(
                "Enter Specialization: ",
                "Error: Specialization cannot be empty",
                "^(?!\\s*$).+");
    }

    // yêu cầu người dùng nhập số lượng lịch trống hợp lệ (số nguyên không âm >= 0)
    public int getAvailability() {
        return Validator.getInt(
                "Enter Availability: ",
                "Error: Availability must be a non-negative number!",
                "Error: Availability must be a non-negative number!",
                0, Integer.MAX_VALUE);
    }

    // yêu cầu người dùng nhập từ khóa tìm kiếm (không được để trống)
    public String getKeySearch() {
        return Validator.getString(
                "Enter search term: ",
                "Error: Search term cannot be empty",
                "^(?!\\s*$).+");
    }

    // cập nhật chuỗi tiêu đề bảng
    public void setHeader(String header) {
        this.header = header;
    }

    // cập nhật chuỗi nội dung bảng
    public void setBody(String body) {
        this.body = body;
    }

    // cập nhật nội dung thông báo thông thường
    public void setMess(String mess) {
        this.mess = mess;
    }

    // cập nhật nội dung thông báo lỗi
    public void setError(String error) {
        this.error = error;
    }

    // cập nhật danh sách menu
    public void setMenu(ArrayList<String> menu) {
        this.menu = menu;
    }

    // in thông báo thành công hoặc thông tin ra màn hình
    public void displayMessages() {
        System.out.println(mess);
    }

    // in thông báo lỗi ra màn hình
    public void displayErrorMessages() {
        System.out.println(error);
    }

    // in tiêu đề và nội dung bảng danh sách bác sĩ ra màn hình
    public void displayDoctors() {
        System.out.println(header); // in dòng tiêu đề cột
        System.out.println(body); // in toàn bộ dữ liệu các hàng
    }
}
}