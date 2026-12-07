//CREATE A METHOD THAT ACCEPTS NUMBER AND THROWS IllegalArgumentException IF NUMBER IS ZERO OR NEGATIVE

public class Exercise4 {
    public static void main(String[] args) {
        AcceptNo obj = new AcceptNo();
        try {
            obj.number(10);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}

class IllegalArgumentException extends Exception {
    public IllegalArgumentException(String message) {
        super(message);
    }
}

class AcceptNo {
    // int num = 0;

    public void number(int num)
            throws IllegalArgumentException {
        if (num == 0) {
            throw new IllegalArgumentException("NUMBER IS ZERO");
        }
        if (num < 0) {
            throw new IllegalArgumentException("NUMBER IS NEGATIVE");
        } else {
            System.out.println(num);
        }
    }
}
