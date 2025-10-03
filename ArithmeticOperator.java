import java.util.Scanner;
public class ArithmeticOperator {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first integer number");
        int a = sc.nextInt();

        System.out.println("Enter secand integer number");
        int b = sc.nextInt();

        // Arithmetic Operator 
        System.out.println("Addition is: "+(a + b));
        System.out.println("Subtraction is: "+(a - b));
        System.out.println("Multiplication is: "+(a * b));
        System.out.println("Division is: "+(a / b));
        sc.close();

    }
}