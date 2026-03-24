import java.util.Scanner;

public class Task7 {
    static void reverse(Scanner sc, int count) {
        if (count == 0) {
            return;
        }
        int num = sc.nextInt();
        reverse(sc, count - 1);
        System.out.print(num + " ");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("How many numbers? ");
        int n = sc.nextInt();
        reverse(sc, n);
    }
}