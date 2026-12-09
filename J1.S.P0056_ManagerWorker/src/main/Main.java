package main; // khai báo package chứa lớp chính

import controller.Manager; // nhập lớp Manager để điều khiển nghiệp vụ
import view.WorkerView; // nhập lớp WorkerView để hiển thị và nhập liệu

// Lớp chính khởi chạy chương trình quản lý công nhân
public class Main {

    // điểm bắt đầu của ứng dụng
    public static void main(String[] args) {
        WorkerView view = new WorkerView(); // khởi tạo đối tượng giao diện nhập/xuất
        Manager control = new Manager(view); // khởi tạo bộ điều khiển xử lý nghiệp vụ với view

        // vòng lặp vô hạn hiển thị menu và xử lý lựa chọn của người dùng
        do {
            int choice = view.showMenuAndGetChoice(); // hiển thị menu và nhận lựa chọn (1-5)
            try {
                // rẽ nhánh theo lựa chọn người dùng nhập
                switch (choice) {
                    case 1:
                        control.addWorker(); // gọi hàm thêm công nhân mới
                        break; // thoát khỏi switch
                    case 2:
                        control.upSalary(); // gọi hàm tăng lương cho công nhân
                        break; // thoát khỏi switch
                    case 3:
                        control.downSalary(); // gọi hàm giảm lương cho công nhân
                        break; // thoát khỏi switch
                    case 4:
                        control.showHistory(); // gọi hàm hiển thị lịch sử thay đổi lương
                        break; // thoát khỏi switch
                    case 5:
                        System.exit(0); // kết thúc chương trình với mã thoát 0
                }
            } catch (Exception ex) {
                view.displayMessage(ex.getMessage()); // in thông báo lỗi nếu có ngoại lệ xảy ra
            }
        } while (true); // lặp lại liên tục cho đến khi người dùng chọn thoát
    }
}