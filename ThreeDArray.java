import java.util.Scanner;
public class ThreeDArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of layers: ");
        int a = sc.nextInt();
        System.out.print("Enter number of rows: ");
        int b = sc.nextInt();
        System.out.print("Enter number of columns: ");
        int c = sc.nextInt();

        int arr[][][] = new int[a][b][c];

        // input part
        System.out.println("Enter elements: ");
        for(int i=0; i<a; i++){
            System.out.println("Layer"+i+":");
            for(int j=0; j<b; j++){
                for(int k=0; k<c; k++){
                    System.out.print("arr[" + i + "][" + j + "][" + k + "] = ");
                    arr[i][j][k] = sc.nextInt();
                }
            }
        }

        // Print 3D array
        System.out.println("3D array");
        for(int i=0; i<a; i++){
            System.out.println("Layer"+i+":");
            for(int j=0; j<b; j++){
                for(int k=0; k<c; k++){
                    System.out.print(arr[i][j][k] + " ");
                }
                System.out.println();
            }
            System.out.println("  ");
        }        

        sc.close();
    }
}