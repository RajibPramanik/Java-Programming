import java.util.Scanner;
public class Variable {
    static String college; // static variable
    int roll;  // instance variable

    void input() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your name: ");
        String name = sc.nextLine(); // local variable

        System.out.println("Enter your College name: ");
        college = sc.nextLine();

        System.out.println("Enter you Rollno: ");
        roll = sc.nextInt(); 

        System.out.println("\n--- Student Details ---");
        System.out.println("Name is: "+name);
        System.out.println("College name is: "+college);
        System.out.println("Rollno: "+roll);

        sc.close();
    }
    public static void main(String[] rags){
        Variable obj = new Variable(); // creat object
        obj.input(); // call the methid
    }
}