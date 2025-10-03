import java.util.Scanner;
public class ImplicitTypeCasting {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Integet number: ");
        int num = sc.nextInt();

        double result = num;
        System.out.println("Implicit Casting (int to double): " +result);
        sc.close();
    }
}