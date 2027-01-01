// Question 36: Replace each element with its factorial.
// Asked In Practice assignment
// Input:
// Array = [3, 4, 5]

// Output:
// Array = [6, 24, 120]
import java.util.Scanner;

public class array36 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a[] = new int[3];
        System.out.print("Enter the 3 element in array is : ");
        for (int i = 0; i < a.length; i++) {
            a[i] = sc.nextInt();
        }
        for (int i = 0; i < a.length; i++) {
            int value = a[i];
            int mul = 1;
            while (value != 0) {
                mul = mul * value;
                value--;
            }
            a[i] = mul;
            System.out.print(a[i] + " ");
        }
        sc.close();
    }
}
