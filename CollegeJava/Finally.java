package CollegeJava;

public class Finally {
    public static void main(String[] args) {
        try {
            System.out.println(10 / 0);
        } catch (ArithmeticException e) {
            System.out.println("Error caught");
        } finally {
            System.out.println("finally block executed");
        }
    }
}
