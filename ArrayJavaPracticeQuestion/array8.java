
/*Question 8: Write a java program to find missing elements in an array.
Asked In Practice assignment
Input : Array = {1, 2, 4, 5, 7} (numbers from 1 to 7 should be present)
Output : Missing elements = {3, 6}
Explanation:
Check sequence numbers one by one. If a number from 1 to maximum (7) is not in the array, it is missing. */
import java.util.Scanner;

public class array8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a[] = new int[5];
        System.out.print("Enter the element : ");
        for (int i = 0; i < a.length; i++) {
            a[i] = sc.nextInt();
        }
        // logic for sorting
        for (int i = 0; i < a.length; i++) {
            for (int j = i + 1; j < a.length; j++) {
                if (a[i] > a[j]) {
                    int temp = a[i];
                    a[i] = a[j];
                    a[j] = temp;
                }
            }
        }
        System.out.print("missing Element : ");
        for (int i = 0; i < a.length - 1; i++) {
            int temp1 = a[i];
            int temp2 = a[i + 1];
            for (int j = temp1; j < temp2; j++) {
                System.out.print(j + " ");
                if ((j + 1) == a[a.length - 1]) {
                    System.out.print(a[a.length - 1]);
                }
            }
        }
        sc.close();
    }
}
