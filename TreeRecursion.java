import java.util.Scanner;
public class TreeRecursion {
    static void fun(int n) {
        if (n == 0) return;
        System.out.println(n);
        fun(n - 1);   // first call
        fun(n - 1);   // second call
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        fun(num);
        sc.close();
    }
}