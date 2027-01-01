// Question 31: Replace First and Last Element with 0.
// Asked In Practice assignment
// Input:
// Array = [5, 3, 7, 2]

// Output:
// Array = [0, 3, 7, 0]
import java.util.Scanner;

public class array31 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a[] = new int[4];
        System.out.print("Enter the 4 element in array : ");
        for (int i = 0; i < a.length; i++) {
            a[i] = sc.nextInt();
        }
        for (int i = 0; i < a.length; i++) {
            if (i == 0 || i == a.length - 1) {
                a[i] = 0;
            }
            System.out.print(a[i] + " ");
        }
        sc.close();
    }
}
