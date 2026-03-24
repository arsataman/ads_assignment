import java.util.Scanner;

public class Task1 {

    static void printdigits(int n){
        if (n == 0){
            return;
        }
        printdigits(n/10);
        System.out.println(n%10);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        printdigits(n);

    }
}