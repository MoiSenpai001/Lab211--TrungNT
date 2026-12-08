package main;

import java.util.Random; // dùng để sinh số ngẫu nhiên
import java.util.Scanner; // dùng để đọc dữ liệu người dùng nhập từ bàn phím

// Lớp chính dùng để tạo, hiển thị và sắp xếp mảng bằng thuật toán Selection Sort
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

        // sắp xếp mảng theo thứ tự tăng dần bằng thuật toán selection sort
        int[]sortArray = selectionSort(array);

        // hiển thị mảng sau khi sắp xếp
        System.out.print("Sorted array:");
        display(sortArray);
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

    // sắp xếp mảng theo thứ tự tăng dần bằng thuật toán Selection Sort
    public static int[] selectionSort(int[] array) {
        int temp; // biến tạm dùng để hoán đổi giá trị hai phần tử
        int[] sortedArray = array.clone(); // nhân bản ra mảng mới để sắp xếp
        int minIndex; // chỉ số của phần tử nhỏ nhất trong đoạn chưa được sắp xếp

        // dịch chuyển ranh giới của đoạn chưa sắp xếp từng bước một
        for (int i = 0; i < sortedArray.length - 1; i++) {
            minIndex = i; // giả sử phần tử tại vị trí hiện tại là nhỏ nhất

            // tìm chỉ số của phần tử nhỏ nhất trong các phần tử còn lại
            for (int j = i + 1; j < sortedArray.length; j++) {
                if (sortedArray[minIndex] > sortedArray[j]) {
                    minIndex = j; // cập nhật lại chỉ số nhỏ nhất
                }
            }

            // hoán đổi phần tử nhỏ nhất tìm được với phần tử tại vị trí ranh giới hiện tại
            if (minIndex != i) {
                temp = sortedArray[minIndex];
                sortedArray[minIndex] = sortedArray[i];
                sortedArray[i] = temp;
            }
        }
        return sortedArray; // tra ve mang da sap xep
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