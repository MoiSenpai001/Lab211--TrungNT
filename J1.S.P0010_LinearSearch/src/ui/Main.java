package ui;

import java.util.Arrays; // dùng để định dạng mảng thành chuỗi
import java.util.Random; // dùng để tạo số ngẫu nhiên
import java.util.Scanner; // dùng để đọc dữ liệu nhập từ người dùng qua console

// Lớp chính thực hiện tìm kiếm tuyến tính trong mảng số nguyên ngẫu nhiên
public class Main {

    // điểm bắt đầu của ứng dụng
    public static void main(String[] args) {
        // lấy kích thước mảng và giá trị cần tìm từ người dùng
        int number = getInt("Enter number of array: ", "Please enter number > 0",
                "Please enter integer number", 1, Integer.MAX_VALUE);
        int key = getInt("Enter search value: ", "Error range!",
                "Please enter integer number", Integer.MIN_VALUE, Integer.MAX_VALUE);

        int[] randomArray = generateRandomArray(number); // tạo mảng số nguyên ngẫu nhiên
        System.out.println("The array: ");
        display(randomArray);

        // tìm và hiển thị vị trí xuất hiện đầu tiên của key
        int firstIndex = linearSearch(randomArray, key);
        if (firstIndex == -1) {
            System.out.println("Can not found key!");
        } else {
            System.out.println("Found " + key + " at index: " + firstIndex);
        }
    }

    // tìm kiếm và trả về chỉ số đầu tiên của key, hoặc -1 nếu không tìm thấy
    public static int linearSearch(int[] array, int key) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == key) {
                return i; // trả về ngay lập tức khi tìm thấy kết quả khớp đầu tiên
            }
        }
        return -1; // không tìm thấy key
    }


    // tạo một mảng các số nguyên ngẫu nhiên với kích thước được chỉ định
    public static int[] generateRandomArray(int number) {
        int[] array = new int[number]; // cấp phát mảng với kích thước yêu cầu
        Random random = new Random(); // bộ tạo số ngẫu nhiên

        for (int i = 0; i < array.length; i++) {
            array[i] = random.nextInt(array.length);
        }

        return array;
    }

    // hiển thị tất cả các phần tử của mảng dưới dạng trong dấu ngoặc vuông
    public static void display(int array[]) {
        String str = "["; // dấu ngoặc vuông mở đầu cho chuỗi xuất mảng

        for (int i = 0; i < array.length; i++) {
            str += array[i];
            if (i == array.length - 1) {
                str += "]"; // dấu ngoặc vuông đóng sau phần tử cuối cùng
            } else {
                str += ", "; // dấu phẩy ngăn cách giữa các phần tử
            }
        }

        System.out.println(str);
    }

    // yêu cầu người dùng nhập cho đến khi nhận được một số nguyên hợp lệ trong khoảng [min, max]
    public static int getInt(String messageInfo, String messsageErrorOutOfRange,
            String messageErrorNumber, int min, int max) {
        Scanner sc = new Scanner(System.in); // đối tượng Scanner để đọc dữ liệu nhập từ console

        do {
            try {
                System.out.print(messageInfo);
                int number = Integer.parseInt(sc.nextLine());
                if (number >= min && number <= max) {
                    return number;
                } else {
                    System.out.println(messsageErrorOutOfRange);
                }
            } catch (NumberFormatException e) {
                System.out.println(messageErrorNumber);
            }
        } while (true);
    }
}