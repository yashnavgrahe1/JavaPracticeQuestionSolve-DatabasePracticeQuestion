
/*Question 6: Write a java program to search an element in an array , its element found or not.
Asked In Practice assignment
Input:
Array = {10, 20, 30, 40, 50}
Element to search = 30
Output : Element 30 found at index 2
Explanation :
We traverse the array and compare each element with the search key. If it matches, print "found" with index; otherwise print "not found". */

import java.util.Scanner;

public class array6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean flag = false;
        int a[] = new int[5];
        System.out.print("Enter the element : ");
        for (int i = 0; i < a.length; i++) {
            a[i] = sc.nextInt();
        }
        System.out.print("Enter your element can you check found or not  : ");
        int j = sc.nextInt();
        for (int i = 0; i < a.length; i++) {
            if (a[i] == j) {
                flag = true;
            }
        }
        if (flag) {
            System.out.print("found your element : " + j);
        } else {
            System.out.print("not found your element : " + j);
        }
        sc.close();
    }
}
