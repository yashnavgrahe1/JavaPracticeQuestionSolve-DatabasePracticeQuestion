// Question 33: Check whether the given array is a palindrome.
// Asked In Practice assignment
// Input:
// Array = [1, 2, 3, 2, 1]

// Output:
// true
import java.util.Scanner;

public class array33 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a[] = new int[5];
        System.out.print("Enter 5 the element :");
        for (int i = 0; i < a.length; i++) {
            a[i] = sc.nextInt();
        }
        int temp = 1, count = 0;
        for (int i = 0; i < a.length; i++) {
            if (i < 2) {
                if (a[i] == a[a.length - temp]) {
                    count++;
                }
            }
            temp++;
        }
        if (count == 2) {
            System.out.print("Its palindrom array");
        } else {
            System.out.print("its not palindrom array");
        }
        sc.close();
    }
}
