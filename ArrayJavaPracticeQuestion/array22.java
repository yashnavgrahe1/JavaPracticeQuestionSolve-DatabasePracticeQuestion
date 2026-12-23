/*Question 22: Write a Java program to check whether two integer arrays are equal.
Two arrays are considered equal if:
Asked In Practice assignment
Input:
Array1 = [10, 20, 30, 40]
Array2 = [10, 20, 30, 40]

Output:
Arrays are equal. */

import java.util.Scanner;

public class array22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a[] = new int[5];
        int b[] = new int[5];
        System.out.print("Enter the 1st 5 element in array : ");
        for (int i = 0; i < a.length; i++) {
            a[i] = sc.nextInt();
        }
        System.out.print("Enter the 2nd 5 element in array : ");
        for (int i = 0; i < b.length; i++) {
            b[i] = sc.nextInt();
        }
        boolean f = true;
        for (int i = 0; i < 5; i++) {
            int temp = a[i];
            int temp1 = b[i];
            if (temp == temp1) {
                f = true;
            } else {
                f = false;
            }
        }
        if (f) {
            System.out.println("Array are equal");
        } else {
            System.out.println("Array are not equal");
        }
        sc.close();
    }
}
