import java.util.Scanner;
public class StringBuffer { 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a word: ");
        // Use the fully qualified name for the built-in StringBuffer class
        java.lang.StringBuffer sb = new java.lang.StringBuffer(sc.nextLine()); 
        sb.reverse();
        System.out.println("Reversed: " + sb);
        sc.close(); // Good practice to close the scanner
    }
}