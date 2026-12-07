//WRITE PROGRAM THAT DEMONSTRATES HANDLING BOTH ARITHMETIC EXCEPTION AND ARRAYINDEXOUTOFBOUNDS EXCEPTION WITH SEPERATE CATCH BLOCKS

public class Exercise2 {
    public static void main(String[] args) {
        try {
            int a = 10;
            int b = 0;
            int result = a / b; // This will throw ArithmeticException
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Arithmetic Exception: Division by zero is not allowed.");
        }
        try {
            int[] arr = { 1, 2, 3 };
            System.out.println(arr[10]); // This will throw ArrayIndexOutOfBoundsException
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array Index Out of Bounds Exception: " + e.getMessage());
        }
    }
}
