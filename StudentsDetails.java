import java.util.Scanner;
public class StudentsDetails {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        // input student name
        System.out.println("Enter student name: ");
        String name = sc.nextLine();

        // input roll no
        System.out.println("Enter roll number: ");
        int roll = sc.nextInt();

        // input marks
        System.out.println("Enter marks: ");
        float marks = sc.nextFloat();

        // Output students details
        System.out.println("---Student Details---");
        System.out.println("Name"+name);
        System.out.println("Rollno"+roll);
        System.out.println("Marks"+marks);
        sc.close();
    }
}