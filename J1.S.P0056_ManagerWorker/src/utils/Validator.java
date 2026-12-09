/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package utils; // khai báo package chứa lớp tiện ích

import java.text.ParseException; // bắt lỗi khi phân tích chuỗi ngày tháng không hợp lệ
import java.text.SimpleDateFormat; // dùng để định dạng và phân tích ngày tháng
import java.util.Date; // dùng để làm việc với kiểu dữ liệu ngày tháng
import java.util.Scanner; // dùng để đọc dữ liệu nhập từ bàn phím

/**
 *
 * @author win
 */
// Lớp tiện ích kiểm tra và đọc dữ liệu hợp lệ từ bàn phím
public class Validator {
    private static final Scanner SCANNER = new Scanner(System.in); // đối tượng Scanner dùng chung cho toàn lớp

    // hàm khởi tạo private để ngăn việc tạo đối tượng từ bên ngoài
    private Validator(){
        
    }

    // yêu cầu người dùng nhập số nguyên hợp lệ trong khoảng [min, max]
    public static int getInt(String messageInfo,String messsageErrorOutOfRange,
            String messageErrorNumber,int min,int max){
        do { // lặp cho đến khi nhập được số nguyên hợp lệ
            try {
                System.out.print(messageInfo); // in thông báo yêu cầu nhập
                int number = Integer.parseInt(SCANNER.nextLine()); // đọc dòng nhập và ép kiểu sang int
                if(number>=min&&number<=max){ // kiểm tra giá trị có nằm trong [min, max] không
                    return number; // trả về số nguyên hợp lệ
                }else{
                    System.out.println(messsageErrorOutOfRange); // báo lỗi nếu nằm ngoài phạm vi
                }
            } catch (NumberFormatException e) { // bắt lỗi nếu người dùng không nhập số nguyên
                System.out.println(messageErrorNumber); // báo lỗi sai định dạng số
            }
        } while (true); // tiếp tục lặp nếu chưa hợp lệ
    }
    
    // yêu cầu người dùng nhập số thực hợp lệ trong khoảng [min, max]
    public static double getDouble(String messageInfo,String messsageErrorOutOfRange,
            String messageErrorNumber,double min,double max){
        do { // lặp cho đến khi nhập được số thực hợp lệ
            try {
                System.out.print(messageInfo); // in thông báo yêu cầu nhập
                double number = Double.parseDouble(SCANNER.nextLine()); // đọc dòng nhập và ép kiểu sang double
                if(number>=min&&number<=max){ // kiểm tra giá trị có nằm trong [min, max] không
                    return number; // trả về số thực hợp lệ
                }else{
                    System.out.println(messsageErrorOutOfRange); // báo lỗi nếu nằm ngoài phạm vi
                }
            } catch (NumberFormatException e) { // bắt lỗi nếu người dùng không nhập số thực
                System.out.println(messageErrorNumber); // báo lỗi sai định dạng số
            }
        } while (true); // tiếp tục lặp nếu chưa hợp lệ
    }
    
    // yêu cầu người dùng nhập chuỗi khớp với biểu thức chính quy REGEX
    public static String getString(String messageInfo, String messageError, final String REGEX){
        do { // lặp cho đến khi chuỗi nhập khớp với REGEX
            System.out.print(messageInfo); // in thông báo yêu cầu nhập
            String str = SCANNER.nextLine(); // đọc chuỗi người dùng nhập từ bàn phím
            if(str.matches(REGEX)){ // kiểm tra chuỗi có khớp biểu thức chính quy không
                return str; // trả về chuỗi hợp lệ
            }
            System.out.println(messageError); // thông báo lỗi không khớp định dạng
        } while (true); // tiếp tục lặp nếu chưa hợp lệ
    }
    
    // yêu cầu người dùng nhập ngày tháng hợp lệ theo định dạng REGEX và trong khoảng [min, max]
    public static Date getDate(String messageInfo,String messsageErrorOutOfRange,
            String messageErrorDate,final String REGEX,
            Date min,Date max){
        SimpleDateFormat dateFormat = new SimpleDateFormat(REGEX); // tạo bộ định dạng ngày theo mẫu REGEX
        dateFormat.setLenient(false); // bắt buộc kiểm tra ngày tháng nghiêm ngặt (không tự sửa ngày sai)
        do { // lặp cho đến khi nhập được ngày hợp lệ
            System.out.print(messageInfo); // in thông báo yêu cầu nhập
            try {
                Date date = dateFormat.parse(SCANNER.nextLine()); // phân tích chuỗi nhập thành đối tượng Date
                if(date.compareTo(min)>=0&&date.compareTo(max)<=0){ // kiểm tra ngày có nằm trong [min, max] không
                    return date; // trả về ngày hợp lệ
                }
                System.out.println(messsageErrorOutOfRange); // thông báo ngày nằm ngoài khoảng cho phép
            } catch (ParseException e) { // bắt lỗi nếu chuỗi không đúng định dạng ngày
                System.out.println(messageErrorDate); // thông báo lỗi sai định dạng ngày
            }
        } while (true); // tiếp tục lặp nếu chưa hợp lệ
    }
    
}
