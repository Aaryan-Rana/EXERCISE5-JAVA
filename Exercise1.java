//ACCEPT A STRING AND CONVERT IT INTO INTEGER. HANDLE INVALID NUMERIC INPUT.

public class Exercise1 {
    public static void main(String[] args) {
        String name = "Aaryan";
        System.out.println(name);
        try {
            int name2 = Integer.parseInt(name);
            System.out.println(name2);
        } catch (NumberFormatException e) {
            System.out.println("Invalid numeric input: " + name);
        }
    }
}
