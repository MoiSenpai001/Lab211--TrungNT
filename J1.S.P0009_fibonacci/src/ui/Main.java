package main;

import java.util.Scanner; // Thu vien ho tro nhap du lieu tu ban phim


public class Main {

    // Diem bat dau thuc thi ung dung
    public static void main(String[] args) {
        display(); // goi ham hien thi ket qua 
    }

    // Phuong thuc de quy tim gia tri Fibonacci tai vi tri n
    public static int getFibonacci(int n) {
        // Truong hop co so de dung de quy
        if (n < 2) {
            return n;
        }

        // Cong don hai phan tu dung lien truoc no
        return getFibonacci(n - 1) + getFibonacci(n - 2);
    }

    // Phuong thuc xu ly nhap so luong va in ra day Fibonacci
    public static void display() {
        Scanner sc = new Scanner(System.in); // Tao doi tuong Scanner de doc input
        System.out.print("Enter the amount of sequence: ");
        int n = sc.nextInt(); // Nhan gia tri nguyen n tu nguoi dung
        System.out.println("The " + n + " sequence fibonacci:");

        // Duyet qua tung vi tri de tinh va xuat ra man hinh
        for (int i = 0; i < n; i++) {
            System.out.print(getFibonacci(i) + ", ");
        }
    }
}