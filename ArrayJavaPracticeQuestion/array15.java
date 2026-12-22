/*Question 15: Write a java program to find common elements between two arrays.
Asked In Practice assignment
Input :
Array1 = {1, 2, 3, 4, 5}
Array2 = {3, 4, 5, 6, 7}
Output : Common elements = {3, 4, 5}
Explanation :
Compare each element of Array1 with all elements of Array2, if match found ? it is a common element. */

import java.lang.reflect.Array;
import java.util.Arrays;

public class array15 {
    public static void main(String[] args) {
        int a1[] = { 1, 2, 3, 4, 5 };
        int a2[] = { 3, 4, 5, 6, 7 };
        int n3 = a1.length + a2.length;
        int a3[] = new int[n3];
        for (int i = 0; i < a3.length; i++) {
            if (i < a1.length) {
                a3[i] = a1[i];
            } else {
                a3[i] = a2[i - a1.length];
            }
        }
        Arrays.sort(a3);
        for (int i = 0; i < a3.length - 1; i++) {
            int temp1 = a3[i];
            int temp2 = a3[i + 1];
            if (temp1 == temp2) {
                System.out.print(temp1 + " ");
            }
        }

    }

}
