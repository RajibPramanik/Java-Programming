import java.util.Scanner;
public class ElseIfLadderStatement {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your age: ");
        int age = sc.nextInt();

        if(age < 13){
            System.out.println("You are Child");
        }else if(age>=13 && age<20){
            System.out.println("You are Teenager");
        }else if(age>=20 && age<60){
            System.out.println("You are Adult");
        }else{
            System.out.println("You are Old");
        }
        sc.close();
    }
}