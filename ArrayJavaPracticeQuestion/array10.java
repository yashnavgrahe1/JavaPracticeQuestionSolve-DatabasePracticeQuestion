
/*Question 10: Write a program in java to delete an element at desired position from an array.
Asked In Practice assignment
Input the size of array : 5

Input 5 elements in the array in ascending order :
1 2 3 4 5

Input the position where to delete : 3

Expected Output : The new list is : 1 2 3 5 */
import java.util.Scanner;

public class array10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = 5;
        int a[] = new int[size];
        System.out.print("Enter the element : ");
        for (int i = 0; i < a.length; i++) {
            a[i] = sc.nextInt();
        }
        System.out.print("Enter the position for delete the element : ");
        int num = sc.nextInt();
        for (int i = 0; i < a.length; i++) {
            if (i == num) {
                a[i] = a[i + 1];
            }
        }

        for (int i = 0; i < a.length - 1; i++) {
            System.out.print(a[i] + " ");

        }
        sc.close();
    }
}
