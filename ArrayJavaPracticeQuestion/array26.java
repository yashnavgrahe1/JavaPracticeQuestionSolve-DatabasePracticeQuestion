
/*Question 26: Write a java program to count all pairs of elements in an array whose sum is equal to a given number.
Asked In Practice assignment
Input:
Array = [1, 5, 7, -1, 5]
Sum = 6

Output:
Number of Pairs = 3 */

import java.util.Scanner;

public class array26 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a[] = new int[5];
        System.out.print("Enter the number is : ");
        for (int i = 0; i < a.length; i++) {
            a[i] = sc.nextInt();
        }
        int sum = 6, count = 0;
        for (int i = 0; i < a.length - 1; i++) {
            for (int j = (i + 1); j < a.length; j++) {
                if (a[i] + a[j] == sum) {
                    count++;
                }
            }
        }
        System.out.print("number of pairs is : " + count);
        sc.close();
    }
}
