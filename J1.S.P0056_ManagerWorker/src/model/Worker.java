/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model; // khai báo package chứa các lớp mô hình dữ liệu

import java.io.Serializable; // dùng để hỗ trợ tuần tự hóa đối tượng
import utils.Validator; // nhập lớp Validator để kiểm tra dữ liệu nhập vào

/**
 *
 * @author win
 */
// Lớp mô tả thông tin của một công nhân
public class Worker implements Serializable {

    private String id; // mã công nhân
    private String name; // tên công nhân
    private int age; // tuổi công nhân
    private double salary; // mức lương hiện tại
    private String workLocation; // địa điểm làm việc

    // hàm khởi tạo mặc định
    public Worker() {
    }

    // hàm khởi tạo đầy đủ thông tin công nhân kèm kiểm tra hợp lệ
    public Worker(String id, String name, int age, double salary, String workLocation) {
        setId(id); // gọi setter để kiểm tra và gán mã công nhân
        setName(name); // gọi setter để kiểm tra và gán tên
        setAge(age); // gọi setter để kiểm tra và gán tuổi
        setSalary(salary); // gọi setter để kiểm tra và gán lương
        setWorkLocation(workLocation); // gọi setter để kiểm tra và gán địa điểm
    }

    // lấy mã công nhân
    public String getId() {
        return id; // trả về mã công nhân
    }

    // gán mã công nhân và chuẩn hóa thành chữ hoa
    public void setId(String id) {
        // Kiểm tra id có rỗng hoặc không đúng định dạng (bắt đầu bằng W/w theo sau là số)
        if (id == null || !id.matches("[Ww]\\d+")) {
            throw new IllegalArgumentException("Invalid ID. ID must start with 'W' or 'w' followed by numbers."); // ném lỗi nếu sai định dạng
        }
        this.id = id.toUpperCase(); // chuyển mã sang chữ hoa và lưu lại
    }

    // lấy tên công nhân
    public String getName() {
        return name; // trả về tên công nhân
    }

    // gán tên công nhân
    public void setName(String name) {
        // Kiểm tra tên có rỗng hoặc chứa ký tự không phải chữ cái và khoảng trắng
        if (name == null || !name.matches("[A-Za-z\\s]+")) {
            throw new IllegalArgumentException("Invalid Name. Name must contain only letters and spaces."); // ném lỗi nếu tên không hợp lệ
        }
        this.name = name; // gán tên hợp lệ
    }

    // lấy tuổi công nhân
    public int getAge() {
        return age; // trả về tuổi công nhân
    }

    // gán tuổi công nhân (trong khoảng 18 đến 50)
    public void setAge(int age) {
        // Kiểm tra tuổi có nằm trong khoảng [18, 50] không
        if (age < 18 || age > 50) {
            throw new IllegalArgumentException("Invalid Age. Age must be between 18 and 50."); // ném lỗi nếu tuổi ngoài phạm vi
        }
        this.age = age; // gán tuổi hợp lệ
    }

    // lấy mức lương hiện tại
    public double getSalary() {
        return salary; // trả về mức lương
    }

    // gán mức lương hiện tại (phải lớn hơn 0)
    public void setSalary(double salary) {
        // Kiểm tra lương có lớn hơn 0 không
        if (salary <= 0) {
            throw new IllegalArgumentException("Invalid Salary. Salary must be a positive number."); // ném lỗi nếu lương <= 0
        }
        this.salary = salary; // gán lương hợp lệ
    }

    // lấy địa điểm làm việc
    public String getWorkLocation() {
        return workLocation; // trả về địa điểm làm việc
    }

    // gán địa điểm làm việc
    public void setWorkLocation(String workLocation) {
        // Kiểm tra địa điểm làm việc có rỗng hoặc chứa ký tự đặc biệt không
        if (workLocation == null || !workLocation.matches("[A-Za-z0-9\\s]+")) {
            throw new IllegalArgumentException("Invalid Work Location. Work location must contain only letters, numbers, and spaces."); // ném lỗi nếu không hợp lệ
        }
        this.workLocation = workLocation; // gán địa điểm hợp lệ
    }

    // định dạng thông tin công nhân thành một dòng để hiển thị
    @Override
    public String toString() {
        return String.format("%7s%10s%10d%10.0f%15s\n", getId(), getName(),
                getAge(), getSalary(), getWorkLocation()); // căn cột các thuộc tính của công nhân
    }

    // nhập toàn bộ thông tin công nhân từ bàn phím
    public void input() {
        // Các hàm setter tự xử lý việc kiểm tra dữ liệu nên input() chỉ cần gọi Validator và truyền vào setter
        this.setId(Validator.getString("Enter id: ", "Invalid!", "[Ww]\\d+").toUpperCase()); // nhập và gán mã công nhân
        this.setName(Validator.getString("Enter Name: ", "Invalid!", "[A-Za-z\\s]+")); // nhập và gán tên công nhân
        this.setAge(Validator.getInt("Enter age: ", "age >= 18 and <=50 !", "Invalid!", 18, 50)); // nhập và gán tuổi từ 18-50
        this.setSalary(Validator.getDouble("Enter Salary: ", "salary must be > 0", "Invalid!", 0, Double.MAX_VALUE)); // nhập và gán lương > 0
        this.setWorkLocation(Validator.getString("Enter work location: ", "Invalid!", "[A-Za-z0-9\\s]+")); // nhập và gán địa điểm làm việc
    }
    
}