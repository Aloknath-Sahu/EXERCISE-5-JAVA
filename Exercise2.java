//Write a program that demonstrates handling both ArithmeticException and ArrayindexOutOfboundsException with separate catch block

public class Exercise2 {
    public static void main(String[] args) {
        int[] numbers = { 1, 2, 3 };
        int index = 5;
        int divisor = 0;

        try {
            // Attempt to access an invalid index
            System.out.println("Accessing index " + index + ": " + numbers[index]);
            // Attempt to divide by zero
            int result = numbers[0] / divisor;
            System.out.println("Result of division: " + result);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Array index is out of bounds.");
        } catch (ArithmeticException e) {
            System.out.println("Error: Division by zero is not allowed.");
        } finally {
            System.out.println("Cleanup: Program execution completed.");
        }
    }

}
