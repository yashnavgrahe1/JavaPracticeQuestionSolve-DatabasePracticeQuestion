import java.util.Scanner;

public class array32 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a[] = new int[5];
        System.out.print("Enter the 5 number is : ");
        for (int i = 0; i < a.length; i++) {
            a[i] = sc.nextInt();
        }
        for (int i = 0; i < a.length; i++) {
            if (a[i] % 5 == 0) {
                a[i] = 5;
            }
            System.out.print(a[i] + " ");
        }
        sc.close();
    }
}
