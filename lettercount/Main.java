package lettercount; // Ten package cua bai

// Bai J1.S.P0008 - Letter and character count
// Nhap 1 chuoi, in so lan xuat hien cua tung tu va tung ky tu
public class Main {

    public static void main(String[] args) {
        LetterCount letterCount = new LetterCount(); // Tao doi tuong de goi cac ham dem
        String content = Validation.inputString("Enter your content:"); // Nhap chuoi
        System.out.println(letterCount.countWords(content)); // In so lan cua tung tu, vi du {hello=1, world=1}
        System.out.println(letterCount.countCharacters(content)); // In so lan cua tung ky tu, vi du {h=1, e=1, l=3, ...}
    }
}
