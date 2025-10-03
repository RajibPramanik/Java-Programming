// Method With return & With argument
import java.util.Scanner;
public class Methods4 {
    int add(int a, int b) { 
        return a + b;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int x = sc.nextInt();
        System.out.print("Enter second number: ");
        int y = sc.nextInt();

        Methods4 obj = new Methods4();
        int sum = obj.add(x, y);
        System.out.println("Sum = " + sum);
        sc.close();
    }
}