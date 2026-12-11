package main; // khai báo package chứa lớp chính

import controller.Controller; // nhập lớp Controller để điều khiển chương trình

// Lớp chính khởi chạy chương trình quản lý và phân loại điểm sinh viên
public class Main {

    // điểm bắt đầu của ứng dụng
    public static void main(String[] args) {
        Controller controller = new Controller(); // khởi tạo bộ điều khiển
        controller.execute(); // thực thi luồng nhập sinh viên, phân loại và hiển thị kết quả
    }
}
