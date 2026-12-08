package main;

import java.util.Random; // dùng để tạo số ngẫu nhiên
import java.util.Scanner; // dùng để đọc dữ liệu nhập từ người dùng qua console

// Lớp chính thực hiện tạo, hiển thị và sắp xếp mảng bằng thuật toán Bubble Sort
public class Main {

    // điểm bắt đầu của ứng dụng
    public static void main(String[] args) {
        // lấy kích thước mảng hợp lệ (số nguyên dương) từ người dùng
        int size = getInt("Enter number of array:",
                "Error range(number>0)", "Invalid!", 1, Integer.MAX_VALUE);

        int[] array = generateRandomArray(size); // tạo mảng số nguyên ngẫu nhiên

        // hiển thị mảng trước khi sắp xếp
        System.out.print("Unsorted array:");
        display(array);

        // sắp xếp mảng theo thứ tự tăng dần bằng thuật toán sắp xếp nổi bọt
        int[] sortedArray = bubbleSort(array);

        // hiển thị mảng sau khi sắp xếp
        System.out.print("Sorted array:");
        display(sortedArray);
    }

    // tạo một mảng các số nguyên ngẫu nhiên nằm trong phạm vi độ dài của mảng
    public static int[] generateRandomArray(int size) {
        int[] array = new int[size]; // cấp phát mảng với kích thước được chỉ định
        Random randomObj = new Random(); // bộ tạo số ngẫu nhiên

        // điền vào mỗi phần tử một số nguyên ngẫu nhiên từ 0 đến size - 1
        for (int i = 0; i < array.length; i++) {
            array[i] = randomObj.nextInt(array.length);
        }

        return array; // trả về mảng đã điền dữ liệu
    }

    // hiển thị tất cả các phần tử của mảng dưới dạng trong dấu ngoặc vuông
    public static void display(int[] array) {
        String string = " ["; // dấu ngoặc vuông mở đầu cho chuỗi đầu ra đã định dạng

        // nối từng phần tử với dấu phẩy ngăn cách
        for (int i = 0; i < array.length; i++) {
            string += array[i];

            if (i < array.length - 1) {
                string += ", "; // dấu phẩy ngăn cách giữa các phần tử
            } else {
                string += "]"; // dấu ngoặc vuông đóng sau phần tử cuối cùng
            }
        }

        System.out.println(string); // in chuỗi mảng đã định dạng
    }

    /*
- Trả về một mảng mới được sắp xếp theo thứ tự tăng dần bằng thuật toán Bubble Sort,
- giữ nguyên mảng đầu vào ban đầu không bị thay đổi.
     */
    public static int[] bubbleSort(int[] array) {
        int temp; // biến tạm dùng để hoán đổi các phần tử
        int[] sortedArray = array.clone(); // nhân bản ra mảng mới để sắp xếp
        // vòng lặp ngoài điều khiển số lượt duyệt
        for (int i = 0; i < sortedArray.length - 1; i++) {
            // đưa phần tử lớn nhất chưa sắp xếp về cuối phần mảng chưa được sắp xếp
            for (int j = 0; j < sortedArray.length - 1 - i; j++) {
                if (sortedArray[j] > sortedArray[j + 1]) {
                    temp = sortedArray[j];
                    sortedArray[j] = sortedArray[j + 1];
                    sortedArray[j + 1] = temp;
                }
            }
        }
        return sortedArray;
    }

    // yêu cầu người dùng nhập cho đến khi nhận được một số nguyên hợp lệ trong khoảng [min, max]
    public static int getInt(
            String messageInfo,
            String messageErrorOutOfRange,
            String messageErrorInvalidNumber,
            int min, int max) {
        Scanner scanner = new Scanner(System.in); // đối tượng Scanner để đọc dữ liệu nhập từ console

        // lặp cho đến khi nhận được dữ liệu nhập hợp lệ
        do {
            try {
                System.out.println(messageInfo); // hiển thị thông báo yêu cầu nhập
                int number = Integer.parseInt(scanner.nextLine()); // chuyển đổi dữ liệu nhập của người dùng sang số nguyên

                // kiểm tra xem số có nằm trong phạm vi cho phép không
                if (number >= min && number <= max) {
                    return number; // trả về số nguyên hợp lệ
                }
                System.out.println(messageErrorOutOfRange); // thông báo lỗi ngoài phạm vi
            } catch (NumberFormatException e) {
                System.out.println(messageErrorInvalidNumber); // thông báo lỗi định dạng số không hợp lệ
            }
        } while (true);
    }
}