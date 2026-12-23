import java.util.Scanner;

public class array18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of an array : ");
        int num = sc.nextInt();
        int a[] = new int[num];
        if (a.length == 0) {
            System.out.println("Array is empty");
        } else {
            System.out.print("Array is not empty");
        }
        sc.close();
    }
}
