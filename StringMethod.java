import java.util.Arrays;
import java.util.Scanner;

public class StringMethod {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // First and second string inputs
        System.out.print("Enter first string: ");
        String s1 = sc.nextLine();

        System.out.print("Enter second string: ");
        String s2 = sc.nextLine();

        // compareTo
        System.out.println("CompareTo: " + s1.compareTo(s2));

        // concat
        System.out.println("Concat: " + s1.concat(s2));

        // equals
        System.out.println("Equals: " + s1.equals(s2));

        // split
        System.out.print("Enter a string to split by space: ");
        String s3 = sc.nextLine();
        System.out.println("Split: " + Arrays.toString(s3.split(" ")));

        // length
        System.out.println("Length of s1: " + s1.length());

        // replace
        System.out.print("Enter character to replace in s1: ");
        String s4 = sc.nextLine();
        System.out.print("Enter new character: ");
        String s5 = sc.nextLine();
        System.out.println("Replace: " + s1.replace(s4, s5));

        // compareToIgnoreCase
        System.out.println("CompareToIgnoreCase: " + s1.compareToIgnoreCase(s2));

        // intern
        String s6 = s1.intern();
        System.out.println("Intern: " + s6);

        // substring
        if (s1.length() >= 3) {
            System.out.println("Substring(0,3): " + s1.substring(0, 3));
        } else {
            System.out.println("Substring: Not enough length in s1");
        }

        // toUpperCase
        System.out.println("toUpperCase: " + s1.toUpperCase());

        // toLowerCase
        System.out.println("toLowerCase: " + s1.toLowerCase());

        // trim
        System.out.print("Enter string with spaces: ");
        String s7 = sc.nextLine();
        System.out.println("Trim: '" + s7.trim() + "'");

        sc.close();
    }
}
