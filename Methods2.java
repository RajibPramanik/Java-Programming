// Method Without return & With argument
import java.util.Scanner;

public class Methods2 {
    void cube(int n) { // no return, with argument
        System.out.println("Cube = " + (n * n * n));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        Methods2 obj = new Methods2();
        obj.cube(num);
        sc.close();
    }
}