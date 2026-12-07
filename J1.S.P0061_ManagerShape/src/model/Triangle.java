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
// Lớp mô hình hình tam giác, kế thừa từ lớp trừu tượng Shape
public class Triangle extends Shape {

    private double sideA; // độ dài cạnh A của tam giác
    private double sideB; // độ dài cạnh B của tam giác
    private double sideC; // độ dài cạnh C của tam giác

    // constructor mặc định không tham số
    public Triangle() {
    }

    // constructor khởi tạo hình tam giác với 3 cạnh cho trước
    public Triangle(double sideA, double sideB, double sideC) {
        this.sideA = sideA; // gán độ dài cạnh A
        this.sideB = sideB; // gán độ dài cạnh B
        this.sideC = sideC; // gán độ dài cạnh C
    }

    // lấy độ dài cạnh A
    public double getSideA() {
        return sideA; // trả về cạnh A
    }

    // cập nhật độ dài cạnh A mới
    public void setSideA(double sideA) {
        this.sideA = sideA; // gán cạnh A mới
    }

    // lấy độ dài cạnh B
    public double getSideB() {
        return sideB; // trả về cạnh B
    }

    // cập nhật độ dài cạnh B mới
    public void setSideB(double sideB) {
        this.sideB = sideB; // gán cạnh B mới
    }

    // lấy độ dài cạnh C
    public double getSideC() {
        return sideC; // trả về cạnh C
    }

    // cập nhật độ dài cạnh C mới
    public void setSideC(double sideC) {
        this.sideC = sideC; // gán cạnh C mới
    }

    // tính chu vi tam giác bằng tổng độ dài 3 cạnh
    @Override
    public double getPerimeter() {
        return (sideA + sideB + sideC);
    }

    // tính diện tích tam giác theo công thức Heron
    @Override
    public double getArea() {
        double p = getPerimeter() / 2; // tính nửa chu vi tam giác
        return Math.sqrt(p * (p - sideA) * (p - sideB) * (p - sideC)); // áp dụng công thức Heron
    }

    // in thông tin chi tiết gồm độ dài 3 cạnh, diện tích và chu vi của tam giác
    @Override
    public void printResult() {
        System.out.println("-----Triangle-----"); // tiêu đề thông tin hình tam giác
        System.out.println("Side A: " + sideA); // in cạnh A
        System.out.println("Side B: " + sideB); // in cạnh B
        System.out.println("Side C: " + sideC); // in cạnh C
        System.out.println("Area: " + getArea()); // in diện tích
        System.out.println("Perimeter: " + getPerimeter()); // in chu vi
    }

}