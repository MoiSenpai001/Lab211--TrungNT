package model; // khai báo package chứa các lớp mô hình dữ liệu

// Lớp mô tả thông tin và điểm số của một sinh viên
public class Student {

    private String name; // tên sinh viên
    private String className; // tên lớp học
    private double maths; // điểm môn Toán
    private double chemistry; // điểm môn Hóa
    private double physics; // điểm môn Lý
    private double average; // điểm trung bình 3 môn
    private String type; // xếp loại học lực (A, B, C, D)

    // hàm khởi tạo đầy đủ thông tin và tự động tính điểm trung bình
    public Student(String name, String className, double maths, double chemistry, double physics) {
        this.name = name;
        this.className = className;
        this.maths = maths;
        this.chemistry = chemistry;
        this.physics = physics;
        this.average = (maths + chemistry + physics) / 3; // tính điểm trung bình 3 môn
    }

    // lấy tên sinh viên
    public String getName() {
        return name;
    }

    // gán tên sinh viên
    public void setName(String name) {
        this.name = name;
    }

    // lấy tên lớp
    public String getClassName() {
        return className;
    }

    // gán tên lớp
    public void setClassName(String className) {
        this.className = className;
    }

    // lấy điểm Toán
    public double getMaths() {
        return maths;
    }

    // lấy điểm Hóa
    public double getChemistry() {
        return chemistry;
    }

    // lấy điểm Lý
    public double getPhysics() {
        return physics;
    }

    // lấy điểm trung bình
    public double getAverage() {
        return average;
    }

    // lấy xếp loại học lực
    public String getType() {
        return type;
    }

    // gán xếp loại học lực
    public void setType(String type) {
        this.type = type;
    }
}
