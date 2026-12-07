//CREATE PROGRAM WHERE FINALLY BLOCK PRINTS CLEANUP MESSAGE WHETHER TRY BLOCK SUCCEEDS OR THROWS AN EXCEPTION

public class Exercise3 {
    public static void main(String[] args) {
        try {
            int a = 10;
            int b = 0;
            int result = a / b; // This will throw ArithmeticException
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Arithmetic Exception: Division by zero is not allowed.");
        } finally {
            System.out.println("Cleanup message: Finally block executed.");
        }
    }
}
