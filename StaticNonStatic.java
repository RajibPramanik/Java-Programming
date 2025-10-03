import java.util.Scanner;
public class StaticNonStatic {

    // ✅ Static method: works without creating object
    static int square(int n) {
        return n * n;
    }

    // ✅ Non-static method: needs object to call
    int cube(int n) {
        return n * n * n;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // using static method
        System.out.print("Enter a number for square: ");
        int num1 = sc.nextInt();
        System.out.println("Square = " + square(num1)); // call directly

        // using non-static method
        System.out.print("Enter a number for cube: ");
        int num2 = sc.nextInt();
        StaticNonStatic obj = new StaticNonStatic(); // create object
        System.out.println("Cube = " + obj.cube(num2)); // call via object

        sc.close();
    }
}