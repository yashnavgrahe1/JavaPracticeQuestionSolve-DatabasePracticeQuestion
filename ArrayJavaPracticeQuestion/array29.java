// Question 29: Rearrange the array so that even and odd numbers alternate. Assume the number of even and odd elements is equal.
// Asked In Practice assignment
// Input:
// Array = [1, 2, 3, 4, 5, 6]

// Output:
// Array = [2, 1, 4, 3, 6, 5]

import java.util.Scanner;

public class array29 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a[] = new int[6];
        System.out.print("Enter the 6 number of element : ");
        for (int i = 0; i < a.length; i++) {
            a[i] = sc.nextInt();
        }
        int b[] = new int[6];
        int temp1 = 0;
        int temp2 = 1;
        for (int i = 0; i < a.length; i++) {
            if (a[i] % 2 == 0) {
                b[temp1] = a[i];
                temp1 = temp1 + 2;
            } else {
                b[temp2] = a[i];
                temp2 = temp2 + 2;

            }
        }
        for (int i = 0; i < b.length; i++) {
            System.out.print(b[i] + " ");
        }
        sc.close();
    }
}