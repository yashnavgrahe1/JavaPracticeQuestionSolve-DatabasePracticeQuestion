import java.util.Scanner;

public class array16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a[] = new int[5];
        System.out.print("Enter any 5 element in array is : ");
        for (int i = 0; i < a.length; i++) {
            a[i] = sc.nextInt();
        }
        int sum = 0;
        for (int i = 0; i < a.length; i++) {
            sum = sum + a[i];
        }
        System.out.print("The average of the array sum is : " + (sum / a.length));
        sc.close();
    }
}
