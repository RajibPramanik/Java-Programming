// Method With return & Without argument
import java.util.Scanner;

public class Methods3 {
    int getDouble() { // return, no argument
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        sc.close();
        return n * 2;
    }

    public static void main(String[] args) {
        Methods3 obj = new Methods3();
        int result = obj.getDouble();
        System.out.println("Double = " + result);
    }
}