
/*Question 2: Write a Java program to calculate the sum of all elements in an array.
Asked In Practice assignment
Input:
Array Size = 5
Array Elements = 2 4 6 8 10
Output:
Sum of array elements = 30
Explanation:
? Initialize a variable sum = 0.
? Traverse the array and keep adding each element to sum.
? After the loop ends, sum will hold the total of all array elements. */

import java.util.Scanner;

public class array2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int sum = 0;
        int a[] = new int[5];
        System.out.print("Enter the element : ");
        for (int i = 0; i < a.length; i++) {
            a[i] = sc.nextInt();
        }
        for (int i = 0; i < a.length; i++) {
            sum = sum + a[i];
        }
        System.out.println("The sum of the element is : " + sum);
        sc.close();
    }
}
