
/*Question 5: Write a Java program to count even & odd values from an array.
Asked In Practice assignment
Input:
Array Size = 7
Array Elements = 12 17 24 39 40 55 70
Output:
Count of Even Values = 4
Count of Odd Values = 3
Explanation:
? Initialize counters: evenCount = 0, oddCount = 0.
? For each element in the array:

? If divisible by 2 ? increase evenCount.
? Otherwise ? increase oddCount.

? Final counts are displayed. */

import java.util.Scanner;

public class array5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a[] = new int[5];
        System.out.print("Enter the element : ");
        for (int i = 0; i < a.length; i++) {
            a[i] = sc.nextInt();
        }
        int sumOfEven = 0;
        int sumOfOdd = 0;
        for (int i = 0; i < a.length; i++) {
            if (a[i] % 2 == 0) {
                sumOfEven += a[i];
            } else {
                sumOfOdd += a[i];
            }
        }
        System.out.print("sum of even Number is : " + sumOfEven + "\n sum of odd Number is : " + sumOfOdd);
        sc.close();
    }

}
