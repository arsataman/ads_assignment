import java.util.Scanner;

public class Task8 {
    static String checkDigits(String s, int index) {
        if (index == s.length()) {
            return "Yes";
        }
        char c = s.charAt(index);
        if (c < '0' || c > '9') {
            return "No";
        }
        return checkDigits(s, index + 1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter string: ");
        String s = sc.next();
        System.out.println(checkDigits(s, 0));
    }
}