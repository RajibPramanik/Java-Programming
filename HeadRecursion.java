import java.util.Scanner;

public class HeadRecursion {
    static void printNumbers(int n) {
        if (n == 0) return;     
        printNumbers(n - 1);   // recursive call first
        System.out.println(n);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        printNumbers(num);
        sc.close();
    }
}