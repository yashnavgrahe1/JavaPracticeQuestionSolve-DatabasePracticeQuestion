// Question 30: Replace All Elements Divisible by 3 with -1.
// Asked In Practice assignment
// Input:
// Array = [3, 6, 7, 9, 10]

// Output:
// Array = [-1, -1, 7, -1, 10]
import java.util.Scanner;

public class array30 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a[] = new int[5];
        System.out.print("Enter the 5 element : ");
        for (int i = 0; i < a.length; i++) {
            a[i] = sc.nextInt();
        }
        for (int i = 0; i < a.length; i++) {
            if (a[i] % 3 == 0) {
                a[i] = -1;
            }
            System.out.print(a[i] + " ");
        }
        sc.close();
    }
}
