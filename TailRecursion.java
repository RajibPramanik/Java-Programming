import java.util.Scanner;

public class TailRecursion {
    static void countdown(int n) {
        if (n == 0) return;   // base case
        System.out.println(n);
        countdown(n - 1);     // recursive call last
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        countdown(num);
        sc.close();
    }
}