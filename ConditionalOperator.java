import java.util.Scanner;
public class ConditionalOperator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        // Conditional operator: (condition) ? true : false
        String result = (age >= 18) ? "You are Adult" : "You are Minor";

        System.out.println(result);
        sc.close();
    }
}
