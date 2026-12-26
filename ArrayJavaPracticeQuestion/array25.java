// Question 25: Move all zeros in an array to the end while maintaining the relative order of non-zero elements.
// Asked In Practice assignment
// Input:
// Array = [0, 1, 0, 3, 12]

// Output:
// Array = [1, 3, 12, 0, 0]
import java.util.Arrays;
import java.util.Scanner;

class moveZero {
    int a[];

    void setValue(int a[]) {
        this.a = a;
    }

    void getValueBruteForce() {
        int count = 0;
        for (int i = 0; i < a.length; i++) {
            for (int j = (i + 1); j < a.length; j++) {
                if (a[i] > a[j]) {
                    int temp = a[j];
                    a[j] = a[i];
                    a[i] = temp;
                }
            }
            if (a[i] == 0) {
                count++;
            }
        }
        for (int i = 1; i <= count; i++) {
            int temp = a[0];

            for (int j = 0; j < a.length - 1; j++) {
                a[j] = a[j + 1];
            }

            a[a.length - 1] = temp;
        }
        System.out.print("[");
        for (int i = 0; i < a.length; i++) {

            System.out.print(a[i] + ",");
        }
        System.out.print("]");
        System.out.println();
    }

    void getValuePreFix() {
        Arrays.sort(a);
        int index = 0;
        for (int i = 0; i < a.length; i++) {
            if (a[i] != 0) {
                int temp = a[index];
                a[index] = a[i];
                a[i] = temp;
                index++;
            }
        }
        System.out.print(Arrays.toString(a));
    }
}

public class array25 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a[] = new int[5];
        System.out.print("Enter the 5 element in array is : ");
        for (int i = 0; i < a.length; i++) {
            a[i] = sc.nextInt();
        }
        moveZero m = new moveZero();
        m.setValue(a);
        m.getValueBruteForce();
        m.getValuePreFix();
        sc.close();
    }
}
