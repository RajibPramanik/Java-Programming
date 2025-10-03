import java.util.Scanner;
public class HelloWorld {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in); // creat scanner object
        System.out.println("Enter your name: ");
        String name = sc.nextLine(); // read user input
        
        System.out.println(name); // print output
        sc.close();
    }
}