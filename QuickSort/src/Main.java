/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Admin
 */


import java.util.Random; // dùng để tạo số ngẫu nhiên
import java.util.Scanner; // dùng để đọc dữ liệu nhập từ người dùng qua console

// Lớp chính thực hiện tạo, hiển thị và sắp xếp mảng bằng Quick Sort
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

        // sắp xếp mảng theo thứ tự tăng dần bằng thuật toán Quick Sort
        int[] sortedArray = sortArray(array);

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

    // trả về mảng mới đã sắp xếp bằng Quick Sort, giữ nguyên mảng gốc
    public static int[] sortArray(int[] array) {
        int[] sortedArray = array.clone(); // nhân bản ra mảng mới để sắp xếp
        quickSort(sortedArray, 0, sortedArray.length - 1);
        return sortedArray; // trả về mảng mới đã sắp xếp
    }

    // hàm đệ quy phân hoạch và sắp xếp từng phần của mảng
    public static void quickSort(int[] array, int left, int right) {
        if (left < right) {
            // tìm vị trí chính xác của chốt (pivot) sau khi phân hoạch
            int pivotIndex = partition(array, left, right);

            // đệ quy sắp xếp các phần tử bên trái và bên phải của chốt
            quickSort(array, left, pivotIndex - 1);
            quickSort(array, pivotIndex + 1, right);
        }
    }

    // hàm phân hoạch: chọn phần tử cuối làm chốt, đưa số nhỏ hơn sang trái, lớn hơn sang phải
    private static int partition(int[] array, int left, int right) {
        int pivot = array[right]; // chọn phần tử cuối cùng làm chốt (pivot)
        int i = left - 1; // chỉ số của vùng chứa các phần tử nhỏ hơn chốt
        int temp; // biến tạm dùng để hoán đổi hai phần tử

        for (int j = left; j < right; j++) {
            // nếu phần tử hiện tại nhỏ hơn hoặc bằng chốt thì hoán đổi vào vùng bên trái
            if (array[j] <= pivot) {
                i++;
                temp = array[i];
                array[i] = array[j];
                array[j] = temp;
            }
        }

        // đưa chốt (pivot) về đúng vị trí giữa hai vùng
        temp = array[i + 1];
        array[i + 1] = array[right];
        array[right] = temp;

        return i + 1; // trả về chỉ số mới của chốt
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
