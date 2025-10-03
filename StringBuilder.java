import java.util.Scanner;

public class StringBuilder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        java.lang.StringBuilder sb = new java.lang.StringBuilder(sc.nextLine());
        sb.append(" is powerful!");
        System.out.println(sb);
        sc.close();
    }
}