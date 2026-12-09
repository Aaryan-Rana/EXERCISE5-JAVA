//CREATE A CUSTOM InvalidMarksException. ACCEPT MARKS FROM 0 TO 100; REJECT VALUES OUTSIDE RANGE AND DISPLAY CLEAR MESSAGE. 

import java.util.Scanner;

public class Exercise10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        marks obj = new marks();
        try {
            System.out.println("ENTER MARKS: ");
            int marks = sc.nextInt();
            obj.readmarks(marks);

        } catch (InvalidMarksException e) {
            System.out.println(e.getMessage());
        }
    }
}

class InvalidMarksException extends Exception {
    public InvalidMarksException(String message) {
        super(message);
    }
}

class marks {
    public void readmarks(int marks)
            throws InvalidMarksException {
        if (marks < 0 || marks > 100) {
            System.out.println("INVALID MARKS");
        } else {
            System.out.println("VALID MARKS");
        }

    }
}