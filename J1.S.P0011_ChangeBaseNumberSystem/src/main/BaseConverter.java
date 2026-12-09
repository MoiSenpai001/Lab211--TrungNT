package main;

// Lop chuyen xu ly thuat toan chuyen doi qua lai giua cac he co so (2, 10, 16)
public class BaseConverter {

    // Chuoi chua 16 ky tu chuan cua cac he co so tu 0 den 15 (0-9 va A-F)
    private static final String HEX_CHARS = "0123456789ABCDEF";

    // Ham 1: Chuyen tu he co so bat ky (2, 10, 16) sang he Thap phan (DEC - he 10)
    // Input: chuoi gia tri can doi va he co so goc -> Output: gia tri he 10 (kieu long)
    public long otherToDec(String value, int base) {
        long decValue = 0; // Bien luu tong ket qua he 10 (ban dau = 0)
        long power = 1;    // Luy thua cua co so (ban dau = base^0 = 1)

        // Duyet nguoc chuoi tu ky tu cuoi cung (hang don vi) ve dau
        for (int i = value.length() - 1; i >= 0; i--) {
            char currentChar = value.charAt(i);              // Lay tung ky tu tai vi tri i
            int digitValue = HEX_CHARS.indexOf(currentChar); // Doi ky tu sang gia tri so (vi du 'A' -> 10)

            // Cong don: gia tri = chu so * luy thua (vi du: 10 * 16^0)
            decValue = decValue + (digitValue * power);

            // Tang luy thua cho vi tri tiep theo ben trai: power = power * base
            power = power * base;
        }
        return decValue; // Tra ve gia tri o he 10
    }

    // Ham 2: Chuyen tu he Thap phan (DEC - he 10) sang he co so bat ky (2, 10, 16)
    // Input: gia tri he 10 va he co so dich -> Output: chuoi ket qua o he co so dich
    public String decToOther(long decValue, int base) {
        // Truong hop dac biet neu gia tri bang 0 thi tra ve "0" ngay
        if (decValue == 0) {
            return "0";
        }

        String result = "";

        // Chia lay du lien tuc cho base cho den khi thuong bang 0
        while (decValue > 0) {
            // Buoc 1: Chia lay phan du bang toan tu %
            int remainder = (int) (decValue % base);

            // Buoc 2: Doi phan du thanh ky tu tuong ung (0-9, A-F) va ghep vao dau chuoi ket qua
            char hexChar = HEX_CHARS.charAt(remainder);
            result = hexChar + result;

            // Buoc 3: Chia lay phan nguyen bang toan tu / de cap nhat lai thuong cho luot sau
            decValue = decValue / base;
        }
        return result; // Tra ve chuoi ket qua da chuyen doi
    }

    // Ham dieu phoi chuyen doi giua 2 he co so bat ky thong qua he 10 lam trung gian
    // Input: chuoi dau vao, he co so vao, he co so ra -> Output: chuoi ket qua
    public String convertBase(String inputValue, int baseIn, int baseOut) {
        if (baseIn == baseOut) {
            return inputValue; // Neu 2 he giong nhau thi tra ve nguyen ban
        }
        long decValue = otherToDec(inputValue, baseIn); // Buoc 1: Doi sang he 10
        return decToOther(decValue, baseOut);           // Buoc 2: Tu he 10 doi sang he dich
    }
}