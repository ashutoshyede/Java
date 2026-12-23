package CollegeJava;

public class Throws {
    static void readFile() throws java.io.IOException {
        throw new java.io.IOException("File not found");
    }

    public static void main(String[] args) {
        try {
            readFile();
        } catch (java.io.IOException e) {
            System.out.println("Caught: " + e.getMessage());
        }
    }
}