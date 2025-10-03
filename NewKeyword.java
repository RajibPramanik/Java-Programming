import java.util.Scanner;
public class NewKeyword {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first string: ");
        String s1 = new String(sc.nextLine()); // new keyword creates new object
        System.out.print("Enter second string: ");
        String s2 = sc.nextLine(); // user input stored normally
        System.out.println(s1 + " " + s2);
        sc.close();
    }
}
