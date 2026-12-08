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
       int[] insertionSortedArray = insertionSort(array);
        // hiển thị mảng sau khi sắp xếp
        System.out.print("Sorted array:");
        display(sortedArray);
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
    public static int[] insertionSort(int[] array) {
        int[] sortedArray = array.clone(); // nhân bản ra mảng mới để sắp xếp
        int key; // biến lưu giá trị phần tử đang cần chèn vào đúng vị trí
        int j; // chỉ số dùng để duyệt ngược về phần mảng đã sắp xếp

        // duyệt từ phần tử thứ hai (chỉ số 1) đến hết mảng
        for (int i = 1; i < sortedArray.length; i++) {
            key = sortedArray[i]; // lấy phần tử hiện tại làm mốc để chèn
            j = i - 1;

            // dịch chuyển các phần tử lớn hơn key sang phải một vị trí
            while (j >= 0 && sortedArray[j] > key) {
                sortedArray[j + 1] = sortedArray[j];
                j--;
            }

            // chèn key vào đúng vị trí đã tìm được
            sortedArray[j + 1] = key;
        }
        return sortedArray; // trả về mảng mới đã sắp xếp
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