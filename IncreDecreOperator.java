import java.util.Scanner;

public class IncreDecreOperator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter First number");
        int a = sc.nextInt();

        System.out.println("Increment is: " + (++a));
        System.out.println("Decrement is: " + (--a));

        sc.close();
    }
}
