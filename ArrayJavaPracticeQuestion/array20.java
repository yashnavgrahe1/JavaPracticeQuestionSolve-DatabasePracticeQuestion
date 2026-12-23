/*Question 20: Write a Java program to print all elements from an integer array that are greater than a given number.
Asked In Practice assignment
Input:
Array = [10, 25, 5, 40, 18]
Given Number = 20

Output:
Elements greater than 20: 25 40 */

import java.util.Scanner;

public class array20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a[] = new int[5];
        System.out.print("Enter the 5 element in array : ");
        for (int i = 0; i < a.length; i++) {
            a[i] = sc.nextInt();
        }
        System.out.print("this element is biger then 20 : ");
        for (int i = 0; i < a.length; i++) {
            int temp;
            if (20 < a[i]) {
                temp = a[i];
                System.out.print(temp + " ");
            }
        }
        sc.close();
    }
}
