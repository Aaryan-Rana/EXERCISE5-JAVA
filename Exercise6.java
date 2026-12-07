//CREATE CHECKED CUSTOM EXCEPTION. REJECT AGES BELOW 18 AND PRINT CUSTOM EXCEPTION MESSAGE 

public class Exercise6 {
    public static void main(String[] args) {

        Takeage obj = new Takeage();
        try {
            obj.age(19);
        } catch (invalidageException e) {
            System.out.println(e.getMessage());
        }
    }
}

class invalidageException extends Exception {
    public invalidageException(String message) {
        super(message);
    }
}

class Takeage {
    public void age(int age)
            throws invalidageException {
        if (age < 18) {
            throw new invalidageException("INVALID AGE");
        } else {
            System.out.println("Valid age");
        }
    }
}
