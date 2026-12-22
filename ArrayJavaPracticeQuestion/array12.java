
/*Question 12: Write a program in java to insert an element at desired position from an array.
Asked In Practice assignment
Input the size of array : 6

Input 5 elements in the array in ascending order :
1 2 3 4 5

Input the position where to insert : 2
Value : 200

Expected Output : The new list is : 1 2 200 3 4 5 */
import java.util.Scanner;

public class array12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = 5;
        int a[] = new int[size + 1];

        System.out.print("Enter the 5 elements in array : ");
        for (int i = 0; i < size; i++) {
            a[i] = sc.nextInt();
        }

        System.out.print("Enter the location (index 0 to 5) : ");
        int loc = sc.nextInt();

        System.out.print("Which value to insert in array : ");
        int value = sc.nextInt();

        // Shift elements one step to the right
        for (int i = size; i > loc; i--) {
            a[i] = a[i - 1];
        }

        a[loc] = value;
        size++;

        for (int i = 0; i < size; i++) {
            System.out.print(a[i] + " ");
        }

        sc.close();
    }
}
