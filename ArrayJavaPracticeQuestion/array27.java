
/*Question 27: Write a java program to count the frequency of each element in a given array.
Asked In Practice assignment
Input:
Array = [1, 2, 2, 3, 3, 3, 4]

Output:
1 ? 1 time
2 ? 2 times
3 ? 3 times
4 ? 1 time */

import java.util.Scanner;

public class array27 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a[] = new int[7];
        System.out.print("Enter the element of array is : ");
        for (int i = 0; i < a.length; i++) {
            a[i] = sc.nextInt();
        }
        boolean visited[] = new boolean[a.length];
        for (int i = 0; i < a.length; i++) {
            if (visited[i]) {
                continue;
            }

            int count = 1;
            for (int j = i + 1; j < a.length; j++) {
                if (a[i] == a[j]) {
                    count++;
                    visited[j] = true;
                }
            }

            System.out.println(a[i] + " : frequency -----> : " + count);
        }
        sc.close();
    }
}
