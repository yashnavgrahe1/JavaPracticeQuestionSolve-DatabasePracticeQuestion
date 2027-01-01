// Question 39: Write a program in java to find the smallest missing element from a sorted array?
// Asked In Practice assignment
// Input:
// Array = [0, 1, 3, 4, 5, 6, 7, 9]

// Output:
// Smallest Missing Element = 2

import java.util.Scanner;

public class array39 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a[] = new int[8];
        System.out.print("Enter the 8 element in array : ");
        for (int i = 0; i < a.length; i++) {
            a[i] = sc.nextInt();
        }
        boolean found = false;
        for (int i = 0; i < a.length - 1; i++) {
            int temp1 = a[i];
            int temp2 = a[i + 1];
            if (temp1 + 1 < temp2) {
                System.out.println("Smallest missing element : " + (temp1 + 1));
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("No missing element found.");
        }

        sc.close();
    }
}
