import java.util.Scanner;

public class Main {
    static void printDigits(int n) {
        if (n == 0) return;          // база: нечего печатать
        printDigits(n / 10);         // сначала идём вглубь
        System.out.println(n % 10);  // печатаем на обратном пути
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        printDigits(n);
    }
}