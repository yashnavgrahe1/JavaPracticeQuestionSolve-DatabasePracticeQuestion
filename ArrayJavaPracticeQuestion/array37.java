// Question 37: Count the number of prime numbers in an array.
// Asked In Practice assignment
// Input:
// Array = [2, 5, 6, 9, 11]

// Output:
// Count of Prime Numbers = 3

import java.util.Scanner;

public class array37 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a[] = new int[5];
        System.out.print("Enter the 5 element in array : ");
        for (int i = 0; i < a.length; i++) {
            a[i] = sc.nextInt();
        }
        int sum = 0;
        for (int i = 0; i < a.length; i++) {
            int value = a[i];
            int j = 1, count = 0;
            while (j <= value) {
                if (value % j == 0) {
                    count++;
                }
                j++;
            }
            if (count == 2) {
                sum++;
            }
        }
        System.out.print("count of prime number is : " + sum);
        sc.close();
    }
}
