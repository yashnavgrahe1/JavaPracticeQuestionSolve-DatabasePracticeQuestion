// Question 42: Write a program in java to to print next greater elements in a given unsorted array. Elements for which no greater element exist, consider next greater element as -1.
// Asked In Practice assignment
// Input:
// Array = [5, 3, 10, 9, 6, 13]

// Output:
// Next Greater Elements = [10, 10, 13, 13, 13, -1]

import java.util.Arrays;
import java.util.Scanner;

public class array42 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a[] = new int[6];

        System.out.print("Enter the 5 elements in array: ");
        for (int i = 0; i < a.length; i++) {
            a[i] = sc.nextInt();
        }

        int res[] = new int[a.length];
        for (int i = 0; i < a.length; i++) {
            int temp = -1;
            for (int j = i + 1; j < a.length; j++) {
                if (a[j] > a[i]) {
                    temp = a[j];
                    break;
                }
            }
            res[i] = temp;
        }

        // System.out.println(Arrays.toString(res)); // changed from 'a' to 'res'
        for (int i = 0; i < a.length; i++) {
            System.out.print(res[i] + " ");
        }
        sc.close();
    }
}
// this is not use System.out.println(Arrays.toString(res))
// so this can used
