import java.util.Scanner;
public class BitwiseOperator {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter First number: ");
        int a = sc.nextInt();

        System.out.print("Enter Secand number: ");
        int b = sc.nextInt();

        System.out.println(a&b);
        System.out.println(a|b);
        System.out.println(a^b);

        sc.close();
    }
}