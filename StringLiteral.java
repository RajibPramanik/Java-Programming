import java.util.Scanner;
public class StringLiteral{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first string: ");
        String s1 = sc.nextLine();
        System.out.print("Enter secand string: ");
        String s2 = sc.nextLine();
        System.out.println(s1+" "+s2);
        sc.close();
    }
}