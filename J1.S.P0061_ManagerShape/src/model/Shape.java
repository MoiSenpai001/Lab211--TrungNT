/*
- To change this license header, choose License Headers in Project Properties.
- To change this template file, choose Tools | Templates
- and open the template in the editor.
 */
package model; // khai báo package model chứa các lớp mô hình hình học

/**
 *
- @author win
 */
// Lớp trừu tượng đại diện cho một hình học chung, định nghĩa các hành vi bắt buộc cho lớp con
public abstract class Shape {

    // phương thức trừu tượng tính chu vi của hình
    public abstract double getPerimeter();

    // phương thức trừu tượng tính diện tích của hình
    public abstract double getArea();

    // phương thức trừu tượng in thông tin và kết quả tính toán của hình
    public abstract void printResult();
    
}