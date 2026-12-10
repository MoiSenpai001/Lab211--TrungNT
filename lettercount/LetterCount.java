package lettercount; // Ten package cua bai

import java.util.LinkedHashMap; // Map giu dung thu tu xuat hien lan dau
import java.util.Map; // Kieu Map: luu cap (khoa = so lan)
import java.util.StringTokenizer; // Dung StringTokenizer de cat chuoi thanh tung tu (de goi y)

// Class dem so lan xuat hien cua tung tu va tung ky tu trong 1 chuoi
public class LetterCount {

    private static final String WORD_DELIMITERS = " \t\n\r\f.,!?;:@#$%^&*()-_=+[]{}<>/\\|\"'`~"; // Cac ky tu dung de cat tu: khoang trang, dau cau va ky tu dac biet

    // Dem moi tu xuat hien bao nhieu lan
    // Cach lam: StringTokenizer cat chuoi theo khoang trang va dau cau, doi tung tu ve chu thuong,
    //           tu chua co trong Map thi ghi 1, co roi thi cong them 1
    // Vi du: "Hi, hi ha" -> [hi, hi, ha] -> {hi=2, ha=1}
    public Map<String, Integer> countWords(String content) {
        StringTokenizer tokenizer = new StringTokenizer(content, WORD_DELIMITERS); // Cat chuoi thanh cac tu
        Map<String, Integer> wordCount = new LinkedHashMap<>(); // Map luu cap tu = so lan
        while (tokenizer.hasMoreTokens()) { // Con tu chua lay thi lay tiep
            String word = tokenizer.nextToken().toLowerCase(); // Lay tu tiep theo, doi ve chu thuong de "Hi" va "hi" la 1
            int count = wordCount.getOrDefault(word, 0); // So lan da dem cua tu nay, chua co thi la 0
            wordCount.put(word, count + 1); // Cong them 1 lan roi luu lai
        }
        return wordCount; // Tra Map ket qua ra
    }

    // Dem moi ky tu xuat hien bao nhieu lan (khong tinh khoang trang)
    // Cach lam: StringTokenizer cat chuoi theo khoang trang, doi tung tu ve chu thuong,
    //           xet tung ky tu cua tu: chua co trong Map thi ghi 1, co roi thi cong them 1
    // Vi du: "hi Ha" -> [hi, ha] -> h, i, h, a -> {h=2, i=1, a=1}
    public Map<Character, Integer> countCharacters(String content) {
        StringTokenizer tokenizer = new StringTokenizer(content); // Cat chuoi theo khoang trang nen khoang trang bi bo qua
        Map<Character, Integer> characterCount = new LinkedHashMap<>(); // Map luu cap ky tu = so lan
        while (tokenizer.hasMoreTokens()) { // Con tu chua lay thi lay tiep
            String word = tokenizer.nextToken().toLowerCase(); // Lay tu tiep theo, doi ve chu thuong
            for (int i = 0; i < word.length(); i++) { // Xet tung ky tu trong tu
                char character = word.charAt(i); // Lay ky tu o vi tri i
                int count = characterCount.getOrDefault(character, 0); // So lan da dem cua ky tu nay, chua co thi la 0
                characterCount.put(character, count + 1); // Cong them 1 lan roi luu lai
            }
        }
        return characterCount; // Tra Map ket qua ra
    }
}
