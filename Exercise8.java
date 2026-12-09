//CREATE AN INTEGER ARRAY AND ACCEPT INDEX FROM USER. DISPLAY VALUE OR HANDLE INVALID INDEX.

import java.util.Scanner;
import java.util.Arrays;

public class Exercise8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] arr = { 10, 20, 30 };

        System.out.println(Arrays.toString(arr));

        try {
            System.out.println("ENTER INDEX");
            int index = sc.nextInt();

            System.out.println("VALUE: " + arr[index]);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("INVALID INDEX " + e.getMessage());
        }

        sc.close();
    }
}
