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
// Lớp mô hình hình chữ nhật, kế thừa từ lớp Shape
public class Rectangle extends Shape{
    private double width; // chiều rộng của hình chữ nhật
    private double length; // chiều dài của hình chữ nhật

    // constructor mặc định không tham số
    public Rectangle() {
    }

    // constructor khởi tạo hình chữ nhật với chiều rộng và chiều dài cho trước
    public Rectangle(double width, double length) {
        this.width = width; // gán giá trị chiều rộng
        this.length = length; // gán giá trị chiều dài
    }

    // lấy giá trị chiều rộng hiện tại
    public double getWidth() {
        return width; // trả về chiều rộng
    }

    // cập nhật giá trị chiều rộng mới
    public void setWidth(double width) {
        this.width = width; // gán chiều rộng mới
    }

    // lấy giá trị chiều dài hiện tại
    public double getLength() {
        return length; // trả về chiều dài
    }

    // cập nhật giá trị chiều dài mới
    public void setLength(double length) {
        this.length = length; // gán chiều dài mới
    }
    
    // tính chu vi hình chữ nhật theo công thức 2 * (chiều rộng + chiều dài)
    @Override
    public double getPerimeter() {
        return 2*(width+length);
    }

    // tính diện tích hình chữ nhật theo công thức chiều rộng * chiều dài
    @Override
    public double getArea() {
        return width*length;
    }

    // in thông tin chi tiết gồm chiều rộng, chiều dài, diện tích và chu vi của hình chữ nhật
    @Override
    public void printResult() {
        System.out.println("-----Rectangle-----"); // tiêu đề thông tin hình chữ nhật
        System.out.println("Width: "+width); // in chiều rộng
        System.out.println("Length: "+length); // in chiều dài
        System.out.println("Area: "+getArea()); // in diện tích
        System.out.println("Perimeter: "+getPerimeter()); // in chu vi
    }
}