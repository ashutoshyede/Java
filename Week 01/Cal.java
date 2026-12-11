import java.util.Scanner;

public class Cal {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter both numbers and opp: ");
        int a = sc.nextInt();

        char oop = sc.next().charAt(0);

        int b = sc.nextInt();

        if (oop == '-') {
            System.out.println("Subtraction = " + (a - b));
        } else if (oop == '+') {
            System.out.println("Addition = " + (a + b));
        } else if (oop == '*') {
            System.out.println("Multiplication = " + (a * b));
        } else if (oop == '/') {

            if (b == 0) {
                System.out.println("Cannot divide by zero!");
            } else {
                System.out.println("Division = " + (a / b));
            }
        } else {
            System.out.println("Invalid operator!");
        }

        sc.close();
    }
}