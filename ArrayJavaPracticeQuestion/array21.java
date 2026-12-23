
/*Question 21: Given an integer array and a specific element, write a Java program to find the index position of that element in the array. If the element is not found, print -1.
Asked In Practice assignment
Input:
Array = [10, 20, 30, 40, 50]
Element to find = 30

Output:
Element found at index = 2 */
import java.util.Scanner;

public class array21 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a[] = new int[5];
        System.out.print("Enter the 5 element in array : ");
        for (int i = 0; i < a.length; i++) {
            a[i] = sc.nextInt();
        }
        System.out.print("Enter the element to find that in array : ");
        int target = sc.nextInt();
        int temp = 0;
        for (int i = 0; i < a.length; i++) {

            if (a[i] == target) {
                temp = i;
                break;
            } else {
                temp = -1;
            }
        }

        if (temp != -1) {
            System.out.println("Element not found on index : " + temp);
        } else {
            System.out.println("Element found on index : " + temp);
        }
        sc.close();
    }
}
