//WRITE A METHOD THAT DECLARES IOException USING THROWS. IN THE CALLER, HANDLE IT WITH TRY-CATCH. YOU MAY SIMULATE EXCEPTION WITH A METHOD THAT THROWS NEW IOException

public class Exercise5 {
    public static void main(String[] args) {
        fileread obj = new fileread();
        try {
            obj.readfile();
        } catch (ioexception e) {
            System.out.println(e.getMessage());

        }
    }
}

class ioexception extends Exception {
    public ioexception(String message) {
        super(message);
    }
}

class fileread {
    public void readfile()
            throws ioexception {
        System.out.println("FILE NOT FOUND");
    }
}