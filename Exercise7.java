//ACCEPT TWO INTEGERS AND DISPLAY THEIR QUOTIENT. HANDLE DIVISON BY ZERO AND SHOW A USER FRIENDLY MESSAGE.

public class Exercise7 {
    public static void main(String[] args) {
        Division obj = new Division();
        int numerator = 10;
        int denominator = 0;

        try {
            int result = obj.divide(numerator, denominator);
            System.out.println("Quotient: " + result);
        } catch (DivisionByZeroException e) {
            System.out.println(e.getMessage());
        }
    }
}

class DivisionByZeroException extends Exception {
    public DivisionByZeroException(String message) {
        super(message);
    }
}

class Division {
    public int divide(int numerator, int denominator) throws DivisionByZeroException {
        if (denominator == 0) {
            throw new DivisionByZeroException("Division by zero is not allowed.");
        }
        return numerator / denominator;
    }
}