import java.util.Scanner;
class MethodCodeStatic {
    int a, b, add, sub, multi, div;
    public static void main(String[] args) {
        MethodCodeStatic obj = new MethodCodeStatic();      // create object
        obj.input();            // call input method
        obj.process();          // call process method
        obj.output();           // call output method
    }

    void input() {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter Two Numbers: ");
        a = s.nextInt();
        b = s.nextInt();
        s.close();
    }

    void process() {
        add = a + b;
        sub = a - b;
        multi = a * b;
        div = a / b;
    }

    void output() {
        System.out.println("Addition is: " + add);
        System.out.println("Subtraction is: " + sub);
        System.out.println("Multiplication is: " + multi);
        System.out.println("Division is: " + div);
    }
}
