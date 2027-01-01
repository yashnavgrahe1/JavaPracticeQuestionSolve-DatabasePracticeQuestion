// Question 35: Create a new array where each element is the square of the original.
// Asked In Practice assignment
// Input:
// Array = [2, 4, 6, 8]

// Output:
// New Array = [4, 16, 36, 64]
import java.util.Scanner;

public class array35 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a[] = new int[4];
        System.out.print("Enter the 4 element in array is : ");
        for (int i = 0; i < a.length; i++) {
            a[i] = sc.nextInt();
        }
        for (int i = 0; i < a.length; i++) {
            int value = a[i] * a[i];
            a[i] = value;
            System.out.print(a[i] + " ");
        }
        sc.close();
    }
}
