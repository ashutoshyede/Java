import java.util.Scanner;

public class Cal {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter both numbers and opp: ");
        int a = sc.nextInt();

        char oop = sc.next().charAt(0);

        int b = sc.nextInt();

        if (oop == '-') {
            System.out.println("Result = " + (a - b));
        } else if (oop == '+') {
            System.out.println("Result = " + (a + b));
        } else if (oop == '*') {
            System.out.println("Result = " + (a * b));
        } else if (oop == '/') {

            if (b == 0) {
                System.out.println("Cannot divide by zero!");
            } else {
                System.out.println("Result = " + (a / b));
            }
        } else {
            System.out.println("Invalid operator!");
        }

        sc.close();
    }
}
