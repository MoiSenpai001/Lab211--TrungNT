package main;

import java.util.Random; // dùng để sinh số ngẫu nhiên
import java.util.Scanner; // dùng để đọc dữ liệu người dùng nhập từ bàn phím

// Lớp chính dùng để tạo, hiển thị và sắp xếp mảng bằng thuật toán Insertion Sort
public class Main {

    // điểm bắt đầu của chương trình
    public static void main(String[] args) {
        // lấy kích thước mảng hợp lệ (số nguyên dương) từ người dùng
        int size = getInt("Enter number of array:",
                "Error range(number>0)", "Invalid!", 1, Integer.MAX_VALUE);

        int[] array = generateRandomArray(size); // tạo mảng số nguyên ngẫu nhiên

        // hiển thị mảng trước khi sắp xếp
        System.out.print("Unsorted array:");
        display(array);

        // sắp xếp mảng theo thứ tự tăng dần bằng thuật toán insertion sort
        insertionSort(array);

        // hiển thị mảng sau khi sắp xếp
        System.out.print("Sorted array:");
        display(array);
    }

    // tạo mảng chứa các số nguyên ngẫu nhiên trong phạm vi độ dài của mảng
    public static int[] generateRandomArray(int size) {
        int[] array = new int[size]; // cấp phát mảng với kích thước đã cho
        Random randomObj = new Random(); // đối tượng sinh số ngẫu nhiên

        // gán cho từng phần tử một số nguyên ngẫu nhiên từ 0 đến size - 1
        for (int i = 0; i < array.length; i++) {
            array[i] = randomObj.nextInt(array.length);
        }

        return array; // trả về mảng đã được điền dữ liệu
    }

    // hiển thị tất cả phần tử của mảng theo định dạng có dấu ngoặc vuông
    public static void display(int[] array) {
        String string = " ["; // dấu ngoặc mở đầu cho chuỗi kết quả

        // nối từng phần tử kèm dấu phẩy phân cách
        for (int i = 0; i < array.length; i++) {
            string += array[i];

            if (i < array.length - 1) {
                string += ", "; // dấu phẩy phân cách giữa các phần tử
            } else {
                string += "]"; // dấu ngoặc đóng sau phần tử cuối cùng
            }
        }

        System.out.println(string); // in chuỗi mảng đã định dạng ra màn hình
    }

    // sắp xếp mảng theo thứ tự tăng dần bằng thuật toán Insertion Sort
    public static void insertionSort(int[] array) {
        int j; // chỉ số dùng để duyệt ngược qua đoạn đã được sắp xếp
        int key; // phần tử hiện tại cần chèn vào đoạn đã sắp xếp

        // duyệt qua đoạn chưa sắp xếp bắt đầu từ phần tử thứ hai
        for (int i = 1; i < array.length; i++) {
            key = array[i]; // lưu giá trị phần tử hiện tại
            j = i - 1; // bắt đầu so sánh với phần tử cuối cùng của đoạn đã sắp xếp

            // dịch các phần tử lớn hơn key sang phải một vị trí
            while (j >= 0 && array[j] > key) {
                array[j + 1] = array[j];
                j--;
            }

            array[j + 1] = key; // chèn key vào đúng vị trí đã sắp xếp
        }
    }

    // yêu cầu người dùng nhập cho đến khi nhận được số nguyên hợp lệ trong đoạn [min, max]
    public static int getInt(
            String messageInfo,
            String messageErrorOutOfRange,
            String messageErrorInvalidNumber,
            int min, int max) {
        Scanner scanner = new Scanner(System.in); // đối tượng đọc dữ liệu nhập từ console

        // lặp lại cho đến khi nhập đúng định dạng và nằm trong khoảng cho phép
        do {
            try {
                System.out.println(messageInfo); // hiển thị lời nhắc nhập liệu
                int number = Integer.parseInt(scanner.nextLine()); // chuyển chuỗi nhập vào thành số nguyên

                // kiểm tra số có nằm trong khoảng cho phép hay không
                if (number >= min && number <= max) {
                    return number; // trả về số nguyên hợp lệ
                }
                System.out.println(messageErrorOutOfRange); // thông báo lỗi ngoài phạm vi cho phép
            } catch (NumberFormatException e) {
                System.out.println(messageErrorInvalidNumber); // thông báo lỗi nhập sai định dạng số
            }
        } while (true);
    }
}