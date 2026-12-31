// Input:
// Array1 = [1, 2, 3]
// Array2 = [2, 3, 4, 5]

// Output:
// Union Array = [1, 2, 3, 4, 5]

import java.util.Arrays;
import java.util.Scanner;

public class array28 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n1 = 3;
        int n2 = 5;
        int a[] = new int[n1];
        int b[] = new int[n2];
        int n3 = n1 + n2;
        int c[] = new int[n3];
        System.out.print("Enter 1st array the element : ");
        for (int i = 0; i < a.length; i++) {
            a[i] = sc.nextInt();
        }
        System.out.print("Enter 2st array the element : ");
        for (int i = 0; i < b.length; i++) {
            b[i] = sc.nextInt();
        }
        for (int j = 0; j < c.length; j++) {
            if (j < a.length) {
                c[j] = a[j];
            } else {
                c[j] = b[j - a.length];
            }
        }
        Arrays.sort(c);
        int j = 0;
        for (int i = 0; i < c.length - 1; i++) {
            if (c[i] != c[i + 1]) {
                c[j] = c[i];
                j++;
            }
        }
        c[j] = c[c.length - 1];
        j++;

        System.out.print("union of the array is : ");
        for (int i = 0; i < j; i++) {
            System.out.print(c[i] + " ");
        }
        sc.close();
    }
}