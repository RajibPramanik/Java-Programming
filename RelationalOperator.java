import java.util.Scanner;
public class RelationalOperator {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first integer number: ");
        int a = sc.nextInt();
        System.out.println("Enter secand integer number: ");
        int b = sc.nextInt();

        System.out.println(a>b);
        System.out.println(a<b);
        System.out.println(a>=b);
        System.out.println(a<=b);
        System.out.println(a==b);
        System.out.println(a!=b);
        sc.close();
    }
}