// Question 38: Count the number of Perfect numbers in an array.
// Asked In Practice assignment
// Input:
// Array = [6, 28, 10, 12, 496]

// Output:
// Count of Perfect Numbers = 3
import java.util.Scanner;

public class array38 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a[] = new int[5];
        System.out.print("Enter the 5 element in array is : ");
        for (int i = 0; i < a.length; i++) {
            a[i] = sc.nextInt();
        }
        int count = 0;
        for (int i = 0; i < a.length; i++) {
            int value = a[i];
            int sum = 0, j = 1;
            while (j < value) {
                if (value % j == 0) {
                    sum = sum + j;
                }
                j++;
            }
            if (value == sum) {
                count++;
            }
        }
        System.out.print("The perfect number count: " + count);
        sc.close();
    }
}
