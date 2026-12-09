package main;

import java.util.Scanner; // Dung de nhap du lieu tu ban phim

// Lop chinh chiu trach nhiem giao tiep voi nguoi dung (nhap du lieu, validate va in ket qua)
public class Main {

    // Ham kiem tra va bat buoc nhap dung so nguyen trong khoang [min, max]
    public static int getInt(String mess, int min, int max) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            try {
                System.out.println(mess);
                int n = Integer.parseInt(sc.nextLine().trim());
                if (n >= min && n <= max) {
                    return n; // Tra ve so hop le
                }
                System.out.println("Please enter number in range [" + min + ", " + max + "]!");
            } catch (NumberFormatException e) {
                System.out.println("Invalid! Please enter an integer.");
            }
        }
    }

    // Ham nhap chuoi gia tri can chuyen doi va kiem tra dinh dang theo dung he co so dau vao
    public static String getInputValue(int baseIn) {
        Scanner sc = new Scanner(System.in);
        String regex = "";
        String errorMess = "";

        // Xac dinh bieu thuc chinh quy (Regex) tuong ung voi tung he co so
        if (baseIn == 2) {
            regex = "[01]+";
            errorMess = "Invalid Binary! Only 0 and 1 are allowed.";
        } else if (baseIn == 10) {
            regex = "[0-9]+";
            errorMess = "Invalid Decimal! Only digits 0-9 are allowed.";
        } else {
            regex = "[0-9a-fA-F]+";
            errorMess = "Invalid Hexadecimal! Only 0-9 and A-F are allowed.";
        }

        while (true) {
            System.out.println("Enter the input value:");
            String input = sc.nextLine().trim().toUpperCase(); // Chuyen chu thuong thanh chu hoa (a -> A)
            if (input.matches(regex)) {
                return input; // Tra ve chuoi hop le
            }
            System.out.println(errorMess);
        }
    }

    // Ham hien thi menu lua chon he co so va tra ve gia tri he co so thuc te (2, 10 hoac 16)
    public static int chooseBase(String mess) {
        System.out.println(mess);
        System.out.println("1. Binary (2)");
        System.out.println("2. Decimal (10)");
        System.out.println("3. Hexadecimal (16)");
        int choice = getInt("Enter your choice:", 1, 3);

        if (choice == 1) return 2;
        if (choice == 2) return 10;
        return 16;
    }

    // Ham xu ly luong chinh cua chuong trinh (chay lap lai cho den khi nguoi dung chon thoat)
    public static void display() {
        BaseConverter converter = new BaseConverter(); // Khoi tao doi tuong xu ly thuat toan

        while (true) {
            System.out.println("========= Change Base Number System =========");
            int baseIn = chooseBase("Choose the base number input:");
            int baseOut = chooseBase("Choose the base number output:");
            String inputValue = getInputValue(baseIn);

            // Goi ham chuyen doi tu lop BaseConverter va in ket qua
            String result = converter.convertBase(inputValue, baseIn, baseOut);
            System.out.println("Output value: " + result);

            // Hoi nguoi dung co muon tiep tuc chuong trinh khong
            int cont = getInt("Do you want to continue? (1. Yes / 2. No):", 1, 2);
            if (cont == 2) {
                System.out.println("Exiting program...");
                break;
            }
        }
    }

    // Diem khoi dau cua chuong trinh (chi goi duy nhat ham display)
    public static void main(String[] args) {
        display();
    }
}