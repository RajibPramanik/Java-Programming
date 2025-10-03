import java.util.Scanner;

public class DeclaringArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array: ");
        int size = sc.nextInt(); // user defines size

        int arr[] = new int[size]; // declare array
        System.out.println("Enter " + size + " elements:");

        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt(); // user inputs array elements
        }
        System.out.println("Length of array: " + arr.length);
        sc.close();
    }
}
