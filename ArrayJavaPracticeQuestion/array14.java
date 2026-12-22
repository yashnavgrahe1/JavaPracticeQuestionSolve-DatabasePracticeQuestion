/*Question 14: Write a java program to remove duplicated values from arrays.
Asked In Practice assignment
Input : Array = {10, 20, 20, 30, 40, 40, 50}
Output : Unique elements = {10, 20, 30, 40, 50}
Explanation:
Traverse the array, check if element already exists before adding to result, thus avoiding duplicates. */
public class array14 {
    public static void main(String[] args) {
        int a[] = { 10, 20, 20, 30, 40, 40, 50 };
        for (int i = 0; i < a.length - 1; i++) {

            int temp1 = a[i];
            int temp2 = a[i + 1];
            if (temp1 == temp2) {
                a[i] = a[i + 1];
            } else {
                System.out.print(a[i] + " ");
            }
        }
    }
}
