import java.util.Scanner;
public class DirectIndirectRecursion {

    // Direct recursion
    static void direct(int n) {
        if (n == 0) return;
        System.out.println("Direct: " + n);
        direct(n - 1);
    }

    // Indirect recursion (two methods call each other)
    static void A(int n) {
        if (n == 0) return;
        System.out.println("A: " + n);
        B(n - 1);
    }

    static void B(int n) {
        if (n == 0) return;
        System.out.println("B: " + n);
        A(n - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number for direct recursion: ");
        int d = sc.nextInt();
        direct(d);

        System.out.print("Enter number for indirect recursion: ");
        int i = sc.nextInt();
        A(i);
        sc.close();
    }
}