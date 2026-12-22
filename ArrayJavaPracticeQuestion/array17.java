import java.util.Scanner;

public class array17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a[] = new int[5];
        System.out.print("Enter any 5 element in array is : ");
        for (int i = 0; i < a.length; i++) {
            a[i] = sc.nextInt();
        }
        int count1 = 0, count2 = 0;
        for (int i = 0; i < a.length; i++) {
            if (a[i] % 2 == 0) {
                count1++;
            } else {
                count2++;
            }
        }
        System.out.println("The count of even number is " + count1 + "\n the count of odd number is " + count2);
        sc.close();
    }
}
