import java.util.Scanner;
public class ExplicitTypeCasting {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Decimal number");
        double num = sc.nextDouble();

        int result = (int)num;
        System.out.println("Explicit Casting (double to int): "+result);

        sc.close();
    }
}