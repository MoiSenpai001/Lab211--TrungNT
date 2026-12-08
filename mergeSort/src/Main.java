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

// Lớp chính thực hiện tạo, hiển thị và sắp xếp mảng bằng Merge Sort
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

        // sắp xếp mảng theo thứ tự tăng dần bằng thuật toán Merge Sort
        int[] sortedArray = mergeSort(array);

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

    // trả về mảng mới đã sắp xếp bằng Merge Sort, giữ nguyên mảng gốc
    public static int[] mergeSort(int[] array) {
        int[] sortedArray = array.clone(); // nhân bản ra mảng mới để sắp xếp
        mergeSortHelper(sortedArray, 0, sortedArray.length - 1);
        return sortedArray; // trả về mảng mới đã sắp xếp
    }

    // hàm đệ quy chia đôi mảng thành các mảng con
    private static void mergeSortHelper(int[] array, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2; // tìm chỉ số ở giữa

            mergeSortHelper(array, left, mid); // sắp xếp nửa bên trái
            mergeSortHelper(array, mid + 1, right); // sắp xếp nửa bên phải

            merge(array, left, mid, right); // trộn hai nửa đã sắp xếp lại với nhau
        }
    }

    // hàm trộn hai mảng con đã sắp xếp: array[left..mid] và array[mid+1..right]
    private static void merge(int[] array, int left, int mid, int right) {
        int n1 = mid - left + 1; // kích thước mảng con bên trái
        int n2 = right - mid; // kích thước mảng con bên phải

        // tạo hai mảng tạm để lưu dữ liệu của hai nửa
        int[] leftArray = new int[n1];
        int[] rightArray = new int[n2];

        // sao chép dữ liệu vào hai mảng tạm
        for (int i = 0; i < n1; i++) {
            leftArray[i] = array[left + i];
        }
        for (int j = 0; j < n2; j++) {
            rightArray[j] = array[mid + 1 + j];
        }

        int i = 0, j = 0; // chỉ số duyệt của hai mảng tạm
        int k = left; // chỉ số bắt đầu ghi đè vào mảng chính

        // so sánh từng phần tử của hai mảng tạm và đưa phần tử nhỏ hơn vào mảng chính
        while (i < n1 && j < n2) {
            if (leftArray[i] <= rightArray[j]) {
                array[k] = leftArray[i];
                i++;
            } else {
                array[k] = rightArray[j];
                j++;
            }
            k++;
        }

        // sao chép các phần tử còn sót lại của leftArray (nếu có)
        while (i < n1) {
            array[k] = leftArray[i];
            i++;
            k++;
        }

        // sao chép các phần tử còn sót lại của rightArray (nếu có)
        while (j < n2) {
            array[k] = rightArray[j];
            j++;
            k++;
        }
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
