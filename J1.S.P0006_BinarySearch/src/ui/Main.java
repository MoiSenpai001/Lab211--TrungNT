package ui;

import java.util.Random; // dùng để tạo số ngẫu nhiên
import java.util.Scanner; // dùng để đọc dữ liệu nhập từ người dùng qua console

// Lớp chính thực hiện tạo, sắp xếp và tìm kiếm trong mảng số nguyên
public class Main {

    // điểm bắt đầu của ứng dụng
    public static void main(String[] args) {
        // lấy kích thước mảng hợp lệ từ người dùng
        int number = getInt("Enter number of array: ", "Please enter number > 0",
                "Please enter integer number", 1, Integer.MAX_VALUE);

        int[] randomArray = null; // lưu trữ mảng số nguyên được tạo
        randomArray = generateRandomArray(number); // điền các số ngẫu nhiên vào mảng

        // sắp xếp mảng và hiển thị kết quả đã sắp xếp
        bubbleSort(randomArray);
        System.out.println("Sorted array: ");
        display(randomArray);

        // lấy giá trị mục tiêu cần tìm từ người dùng
        int key = getInt("Enter search value: ", "Error range!",
                "Please enter integer number", Integer.MIN_VALUE, Integer.MAX_VALUE);

        // tìm kiếm giá trị mục tiêu bằng thuật toán tìm kiếm nhị phân
        int index = binarySearch(randomArray, key); // chỉ số của phần tử tìm thấy hoặc -1

        // hiển thị kết quả tìm kiếm
        if (index == -1) {
            System.out.println("Can not found key!"); // giá trị mục tiêu không có trong mảng
        } else {
            System.out.println("Found " + key + " at index: " + index); // in ra chỉ số tìm thấy
        }
    }

    // thực hiện tìm kiếm nhị phân trên mảng đã sắp xếp để tìm giá trị key mục tiêu
    public static int binarySearch(int array[], int key) {
        int left = 0; // chỉ số bắt đầu của phạm vi tìm kiếm
        int right = array.length - 1; // chỉ số kết thúc của phạm vi tìm kiếm

        // thu hẹp phạm vi tìm kiếm cho đến khi tìm thấy key hoặc hết phạm vi
        while (left <= right) {
            int mid = (left + right) / 2; // chỉ số ở giữa của phạm vi hiện tại

            if (array[mid] == key) {
                return mid; // tìm thấy key tại chỉ số giữa
            } else if (array[mid] < key) {
                left = mid + 1; // tìm kiếm ở nửa bên phải
            } else {
                right = mid - 1; // tìm kiếm ở nửa bên trái
            }
        }

        return -1; // không tìm thấy key
    }

    // tạo một mảng các số nguyên ngẫu nhiên với kích thước được chỉ định
    public static int[] generateRandomArray(int number) {
        int[] array = new int[number]; // cấp phát mảng với kích thước yêu cầu
        Random random = new Random(); // bộ tạo số ngẫu nhiên

        // điền vào mỗi phần tử một số nguyên ngẫu nhiên từ 0 đến number - 1
        for (int i = 0; i < array.length; i++) {
            array[i] = random.nextInt(array.length);
        }

        return array; // trả về mảng đã điền dữ liệu
    }

    // hiển thị tất cả các phần tử của mảng dưới dạng trong dấu ngoặc vuông
    public static void display(int array[]) {
        String str = "["; // dấu ngoặc vuông mở đầu cho chuỗi xuất mảng

        // nối từng phần tử với dấu phẩy ngăn cách
        for (int i = 0; i < array.length; i++) {
            str += array[i];
            if (i == array.length - 1) {
                str += "]"; // dấu ngoặc vuông đóng sau phần tử cuối cùng
            } else {
                str += ", "; // dấu phẩy ngăn cách giữa các phần tử
            }
        }

        System.out.println(str); // in chuỗi mảng đã định dạng
    }

    // sắp xếp mảng theo thứ tự tăng dần
    public static void bubbleSort(int array[]) {
        int temp; // biến tạm dùng để hoán đổi các phần tử

        // so sánh các cặp phần tử và hoán đổi nếu không đúng thứ tự
        for (int i = 0; i < array.length - 1; i++) {
            for (int j = i + 1; j < array.length; j++) {
                if (array[i] > array[j]) {
                    temp = array[i];
                    array[i] = array[j];
                    array[j] = temp;
                }
            }
        }
    }

    // yêu cầu người dùng nhập cho đến khi nhận được một số nguyên hợp lệ trong khoảng [min, max]
    public static int getInt(String messageInfo, String messsageErrorOutOfRange,
            String messageErrorNumber, int min, int max) {
        Scanner sc = new Scanner(System.in); // đối tượng Scanner để đọc dữ liệu nhập từ console

        // lặp cho đến khi nhận được dữ liệu nhập hợp lệ
        do {
            try {
                System.out.print(messageInfo); // hiển thị thông báo yêu cầu nhập
                int number = Integer.parseInt(sc.nextLine()); // chuyển đổi dữ liệu nhập của người dùng sang số nguyên

                // kiểm tra xem số có nằm trong phạm vi cho phép không
                if (number >= min && number <= max) {
                    return number; // trả về số nguyên hợp lệ
                } else {
                    System.out.println(messsageErrorOutOfRange); // thông báo lỗi ngoài phạm vi
                }
            } catch (NumberFormatException e) {
                System.out.println(messageErrorNumber); // thông báo lỗi định dạng số không hợp lệ
            }
        } while (true);
    }
}