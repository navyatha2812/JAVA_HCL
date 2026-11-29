import java.util.Scanner;

public class Main {

    // Addition
    static int add(int a, int b) {
        return a + b;
    }

    // Subtraction
    static int sub(int a, int b) {
        return a - b;
    }

    // Multiplication
    static int mul(int a, int b) {
        return a * b;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter two numbers:");
        int a = sc.nextInt();
        int b = sc.nextInt();

        System.out.println("Addition: " + Main.add(a, b));
        System.out.println("Subtraction: " + Main.sub(a, b));
        System.out.println("Multiplication: " + Main.mul(a, b));

        sc.close();
    }
}