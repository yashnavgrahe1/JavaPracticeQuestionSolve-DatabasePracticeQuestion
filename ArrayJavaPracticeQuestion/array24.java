
/*Question 24: Write a program in java to rotate an array by N positions ?
Asked In Practice assignment
Input:
Array = [0, 3, 6, 9, 12, 14, 18, 20, 22, 25, 27]
Position = 4

Output:
Rotated Array = [12, 14, 18, 20, 22, 25, 27, 0, 3, 6, 9] */
import java.util.Arrays;
import java.util.Scanner;

public class array24 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of array : ");
        int n = sc.nextInt();
        int a[] = new int[n];
        System.out.print("Enter the " + n + " elements in array : ");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        System.out.print("Enter the position to rotate : ");
        int position = sc.nextInt();
        for (int i = 0; i < position; i++) {
            int temp = a[0];

            for (int j = 0; j < n - 1; j++) {
                a[j] = a[j + 1];
            }

            a[n - 1] = temp;
        }
        System.out.println("Rotated Array = " + Arrays.toString(a));

        sc.close();
    }
}

// public class array24 {
// public static void main(String[] args) {
// Scanner sc = new Scanner(System.in);
// int a[] = new int[11];
// System.out.print("Enter the 10 element in array : ");
// for (int i = 0; i < a.length; i++) {
// a[i] = sc.nextInt();
// }
// System.out.print("Enter the position for rotate array : ");
// int k = sc.nextInt();
// for (int i = 0; i < a.length; i++) {
// int temp = a[i];
// if (i <= 6) {
// a[i] = a[k + i];
// } else if (7 <= i) {
// int j = 1, m = (i - 11);
// while (j <= m) {
// a[18 - (i + j)] = temp;
// j++;
// }
// }
// System.out.print(a[i] + " ");
// }
// sc.close();
// }
// }
