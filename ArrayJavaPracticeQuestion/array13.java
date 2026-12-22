/*Question 13: Write a java program to display only non-zero values from an array.
Asked In Practice assignment
Input : Array = {1, 0, 5, 0, 7, 0, 9}
Output : Non-zero elements = {1, 5, 7, 9}
Explanation :
Traverse the array and print only elements that are not equal to zero. */

import java.util.Scanner;

public class array13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a[] = { 1, 0, 5, 0, 7, 0, 9, 5 };

        for (int i = 0; i < a.length; i++) {
            int temp;
            if (a[i] == 0) {
                a[i] = a[i + 1];
            } else {
                temp = a[i];
                System.out.print(temp + " ");
            }
        }

        sc.close();
    }
}
