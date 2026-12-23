
/*Question 18: Write a Java program to check whether a given array is empty or not.
Asked In Practice assignment
Input :- Array elements: { } Explanation
1. Every array has a predefined property called length.
2. If array.length == 0, then the array is empty.
3. Otherwise, the array contains elements.
Output :- Array is empty */
import java.util.Scanner;

public class array18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of an array : ");
        int num = sc.nextInt();
        int a[] = new int[num];
        if (a.length == 0) {
            System.out.println("Array is empty");
        } else {
            System.out.print("Array is not empty");
        }
        sc.close();
    }
}
