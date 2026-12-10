package model; // khai báo package chứa các lớp mô hình và xử lý nghiệp vụ

import java.util.ArrayList; // dùng để lưu danh sách sinh viên
import java.util.HashMap; // dùng để lưu thống kê phần trăm theo từng loại
import java.util.List; // dùng giao diện List cho danh sách

// Lớp xử lý nghiệp vụ quản lý danh sách, phân loại và thống kê phần trăm sinh viên
public class MarkCalculator {

    private final List<Student> students; // danh sách lưu trữ sinh viên

    // khởi tạo danh sách sinh viên rỗng
    public MarkCalculator() {
        this.students = new ArrayList<>();
    }

    // trả về bản sao danh sách sinh viên để tránh sửa trực tiếp từ bên ngoài
    public List<Student> getStudents() {
        return new ArrayList<>(students);
    }

    // thêm một sinh viên mới vào danh sách
    public boolean add(String name, String classes, double maths, double chemistry, double physics) {
        Student newStudent = new Student(name, classes, maths, chemistry, physics);
        return students.add(newStudent);
    }

    // phân loại học lực cho từng sinh viên dựa trên điểm trung bình
    public void classifyStudents() {
        for (Student student : students) {
            double avg = student.getAverage(); // lấy điểm trung bình của sinh viên
            if (avg > 7.5) {
                student.setType("A"); // loại A nếu điểm TB > 7.5
            } else if (avg >= 6) {
                student.setType("B"); // loại B nếu 6 <= điểm TB <= 7.5
            } else if (avg >= 4) {
                student.setType("C"); // loại C nếu 4 <= điểm TB < 6
            } else {
                student.setType("D"); // loại D nếu điểm TB < 4
            }
        }
    }

    // tính phần trăm số lượng sinh viên theo từng loại A, B, C, D
    public HashMap<String, Double> getPercentTypeStudent() throws Exception {
        if (students.isEmpty()) {
            throw new Exception("List student is empty!"); // báo lỗi nếu danh sách rỗng
        }
        HashMap<String, Double> typeStatistics = new HashMap<>(); // bảng lưu kết quả phần trăm
        int total = students.size(); // tổng số sinh viên
        int countA = 0, countB = 0, countC = 0, countD = 0; // biến đếm số lượng từng loại

        try {
            // đếm số lượng sinh viên thuộc mỗi loại
            for (Student student : students) {
                switch (student.getType()) {
                    case "A":
                        countA++;
                        break;
                    case "B":
                        countB++;
                        break;
                    case "C":
                        countC++;
                        break;
                    case "D":
                        countD++;
                        break;
                }
            }
        } catch (Exception e) {
            throw new Exception("You must classify Students before caculate type Statistics"); // báo lỗi nếu chưa phân loại
        }

        // tính phần trăm cho từng loại sinh viên
        typeStatistics.put("A", (countA * 100.0) / total);
        typeStatistics.put("B", (countB * 100.0) / total);
        typeStatistics.put("C", (countC * 100.0) / total);
        typeStatistics.put("D", (countD * 100.0) / total);
        return typeStatistics;
    }
}
