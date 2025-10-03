// Print Numbers from 1 to N using do-while Loop
import java.util.Scanner;

public class WhileLoop {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int num = sc.nextInt();

        int i = 1;
        do {
            System.out.println(i);
            i++;  // increment i
        } while (i <= num);

        sc.close();
    }
}
