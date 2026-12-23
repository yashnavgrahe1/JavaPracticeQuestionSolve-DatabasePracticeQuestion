
/*Question 19: Given an integer array, replace all the negative numbers in the array with 0 and print the updated array.
Asked In Practice assignment
Input:
Array = [5, -3, 7, -1, 0, -6, 4]

Output:
Updated Array = [5, 0, 7, 0, 0, 0, 4] */
import java.util.Scanner;

public class array19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a[] = new int[5];
        System.out.print("Enter the 5 Element in array : ");
        for (int i = 0; i < a.length; i++) {
            a[i] = sc.nextInt();
        }
        for (int i = 0; i < a.length; i++) {
            if (a[i] < 0) {
                a[i] = 0;
            }
            System.out.print(a[i] + " ");
        }
        sc.close();
    }

}
