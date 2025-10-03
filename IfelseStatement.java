import java.util.Scanner;
public class IfelseStatement{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your age: ");
        int age = sc.nextInt();

        if(age >= 18){
            System.out.println("You are elligible for vote");
        }else{
            System.out.println("Not elligible for vote");
        }
        sc.close();
    }
}