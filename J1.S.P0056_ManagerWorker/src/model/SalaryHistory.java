/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model; // khai báo package chứa các lớp mô hình dữ liệu

import java.io.Serializable; // dùng để hỗ trợ tuần tự hóa đối tượng
import java.text.SimpleDateFormat; // dùng để định dạng ngày tháng thành chuỗi
import java.util.Date; // dùng để lưu thông tin ngày tháng

/**
 *
 * @author win
 */
// Lớp mô tả bản ghi lịch sử thay đổi lương của công nhân
public class SalaryHistory implements Comparable<SalaryHistory>, Serializable {

    // Trạng thái điều chỉnh lương (tăng hoặc giảm)
    public enum SalaryStatus {
        UP, DOWN; // UP: tăng lương, DOWN: giảm lương

        // trả về trạng thái tăng lương
        public static SalaryStatus getUP() {
            return UP; // trả về hằng số UP
        }

        // trả về trạng thái giảm lương
        public static SalaryStatus getDOWN() {
            return DOWN; // trả về hằng số DOWN
        }
    }

    private String workerID; // mã công nhân
    private double salaryUpdate; // mức lương sau khi cập nhật
    private SalaryStatus status; // trạng thái tăng/giảm lương
    private Date date; // ngày thực hiện điều chỉnh lương

    // hàm khởi tạo mặc định
    public SalaryHistory() {
    }

    // hàm khởi tạo đầy đủ thông tin lịch sử lương
    public SalaryHistory(String workerID, double salaryUpdate, SalaryStatus status, Date date) {
        this.workerID = workerID; // gán mã công nhân
        this.salaryUpdate = salaryUpdate; // gán mức lương cập nhật
        this.status = status; // gán trạng thái tăng/giảm
        this.date = date; // gán ngày điều chỉnh
    }

    // lấy mã công nhân
    public String getWorkerID() {
        return workerID; // trả về mã công nhân
    }

    // gán mã công nhân
    public void setWorkerID(String workerID) {
        this.workerID = workerID; // cập nhật mã công nhân
    }

    // lấy mức lương đã cập nhật
    public double getSalaryUpdate() {
        return salaryUpdate; // trả về mức lương cập nhật
    }

    // gán mức lương cập nhật (phải lớn hơn 0)
    public void setSalaryUpdate(double salaryUpdate) {
        // Kiểm tra lương có lớn hơn 0 không
        if (salaryUpdate <= 0) {
            throw new IllegalArgumentException("Invalid Salary. Salary must be a positive number."); // ném lỗi nếu lương <= 0
        }
        this.salaryUpdate = salaryUpdate; // cập nhật mức lương hợp lệ
    }

    // lấy trạng thái điều chỉnh lương
    public SalaryStatus getStatus() {
        return status; // trả về trạng thái UP hoặc DOWN
    }

    // gán trạng thái điều chỉnh lương
    public void setStatus(SalaryStatus status) {
        this.status = status; // cập nhật trạng thái
    }

    // lấy ngày điều chỉnh lương
    public Date getDate() {
        return date; // trả về đối tượng Date
    }

    // gán ngày điều chỉnh lương
    public void setDate(Date date) {
        this.date = date; // cập nhật ngày điều chỉnh
    }

    // trả về chuỗi biểu diễn bản ghi lịch sử lương
    @Override
    public String toString() {
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy"); // tạo bộ định dạng ngày dd/MM/yyyy
        return "SalaryHistory{" + workerID + ", " + salaryUpdate + ", " + status + ", " + dateFormat.format(date) + '}'; // ghép các thông tin thành chuỗi
    }

    // so sánh hai bản ghi lịch sử theo mã công nhân để sắp xếp
    @Override
    public int compareTo(SalaryHistory o) {
        return workerID.compareTo(o.workerID); // so sánh chuỗi workerID theo thứ tự từ điển
    }

}
