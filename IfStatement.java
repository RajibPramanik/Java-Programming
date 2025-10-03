import java.util.Scanner;
public class IfStatement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int a = sc.nextInt();
        if(a > 0){
            System.out.println("Then number is positive");
        }
        sc.close();
    }
}