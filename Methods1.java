// Without return & without argument
import java.util.Scanner;

public class Methods1 {
    void square() { 
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        System.out.println("Square = " + (n * n));
        sc.close();
    }

    public static void main(String[] args) {
        Methods1 obj = new Methods1();
        obj.square();
    }
}
