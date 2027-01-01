// Question 34: Return the first element that repeats in the array.
// Asked In Practice assignment
// Input:
// Array = [10, 5, 3, 4, 3, 5, 6]

// Output:
// First repeating element = 5
import java.util.Scanner;

public class array34 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a[] = new int[6];
        System.out.print("Enter the 6 element in array : ");
        for (int i = 0; i < a.length; i++) {
            a[i] = sc.nextInt();
        }
        for (int i = 0; i < a.length; i++) {
            int count = 1;
            if (a[i] == -1) {
                continue;
            }
            for (int j = (i + 1); j < a.length; j++) {
                if (a[i] == a[j]) {
                    count++;
                    a[j] = -1;
                }
            }
            if (count > 1) {
                System.out.println(" first one for reaptine element " + a[i]);
                break;
            }
        }
        sc.close();
    }
}
