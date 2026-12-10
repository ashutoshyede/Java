
import java.util.Scanner;

public class CalSwitch {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter both number and opp: ");
        int a = sc.nextInt();

        char oop = sc.next().charAt(0);

        int b = sc.nextInt();

        switch (oop) {

            case '+':
                System.out.println("Result = " + (a + b));
                break;

            case '-':
                System.out.println("Result = " + (a - b));
                break;

            case '*':
                System.out.println("Result = " + (a * b));
                break;

            case '/':
                if (b == 0) {
                    System.out.println("Cannot divide by zero!");
                }
                else {
                    System.out.println("Result = " + (a / b));
                }
                break;

            default:
                System.out.println("Invalid operator!");
        }

        sc.close();
    }
}
