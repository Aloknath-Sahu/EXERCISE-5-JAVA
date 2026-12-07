//Create a program where a finally block prints a cleanup message whether the try block succeeds or throws an exception

public class Exercise3 {
    public static void main(String[] args) {
        int[] numbers = { 1, 2, 3 };
        int index = 5;

        try {
            System.out.println("Accessing index " + index + ": " + numbers[index]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Array index is out of bounds.");
        } finally {
            System.out.println("Cleanup: Program execution completed.");
        }
    }
    
}
