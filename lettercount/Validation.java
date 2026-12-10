package lettercount; // Ten package cua bai

import java.util.Scanner; // Dung Scanner de doc ban phim

// Class kiem tra du lieu nguoi dung nhap vao
public class Validation {

    private static final Scanner SCANNER = new Scanner(System.in); // Tao Scanner 1 lan, dung chung

    // Nhap chuoi khong duoc de trong
    // Vi du: "hello" -> "hello", "" hoac "   " -> bao rong, nhap lai
    public static String inputString(String message) {
        while (true) { // Lap cho den khi nhap dung
            System.out.println(message); // In cau hoi
            String input = SCANNER.nextLine().trim(); // Doc dong nguoi dung nhap, bo khoang trang thua
            if (!input.isEmpty()) { // Co nhap noi dung
                return input; // Tra chuoi ra
            }
            System.out.println("Input cannot be empty. Please enter again."); // Nguoi dung khong nhap gi
        }
    }
}
