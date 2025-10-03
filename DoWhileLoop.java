// Sum of Numbers from 1 to N using
import java.util.Scanner;
public class DoWhileLoop {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int num = sc.nextInt();
        
        int i = 1;
        int sum = 0;

        do{
            sum += i;
            i++;
        }while(i<=num);
        System.out.println("Sum is: " + sum);
        sc.close();
    }
}