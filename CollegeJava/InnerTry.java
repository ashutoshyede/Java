package CollegeJava;

public class InnerTry {
    public static void main(String[] args) {
        try {
            try {
                int[] arr = new int[3];
                System.out.println(arr[5]);
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Inner catch: invalid index");
            }
            int x = Integer.parseInt("abc");
            System.out.println(x);
        } catch (NumberFormatException e) {
            System.out.println("Outer catch: not a valid number");
        }
    }
}