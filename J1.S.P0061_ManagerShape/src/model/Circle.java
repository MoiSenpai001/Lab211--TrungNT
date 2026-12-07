/*
- To change this license header, choose License Headers in Project Properties.
- To change this template file, choose Tools | Templates
- and open the template in the editor.
 */
package model; // khai báo package model chứa các lớp dữ liệu hình học

/**
 *
- @author win
 */
// Lớp mô hình hình tròn, kế thừa từ lớp trừu tượng/cơ sở Shape
public class Circle extends Shape{
    private double radius; // bán kính của hình tròn

    // constructor mặc định không tham số
    public Circle() {
    }

    // constructor khởi tạo hình tròn với bán kính cho trước
    public Circle(double radius) {
        this.radius = radius; // gán giá trị bán kính
    }

    // lấy giá trị bán kính hiện tại
    public double getRadius() {
        return radius; // trả về bán kính
    }

    // cập nhật giá trị bán kính mới
    public void setRadius(double radius) {
        this.radius = radius; // gán bán kính mới
    }
    
    // tính chu vi hình tròn theo công thức 2 * pi * r
    @Override
    public double getPerimeter() {
        return 2*Math.PI*radius;
    }

    // tính diện tích hình tròn theo công thức pi * r^2
    @Override
    public double getArea() {
        return Math.PI*radius*radius;
    }

    // in thông tin chi tiết gồm bán kính, diện tích và chu vi của hình tròn
    @Override
    public void printResult() {
        System.out.println("-----Circle-----"); // tiêu đề thông tin hình tròn
        System.out.println("Radius: "+radius); // in bán kính
        System.out.println("Area: "+getArea()); // in diện tích
        System.out.println("Perimeter: "+getPerimeter()); // in chu vi
    }
    
}