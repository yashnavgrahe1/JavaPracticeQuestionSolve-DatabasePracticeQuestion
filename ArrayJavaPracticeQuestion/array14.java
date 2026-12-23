/*Question 14: Write a java program to remove duplicated values from arrays.
Asked In Practice assignment
Input : Array = {10, 20, 20, 30, 40, 40, 50}
Output : Unique elements = {10, 20, 30, 40, 50}
Explanation:
Traverse the array, check if element already exists before adding to result, thus avoiding duplicates. */

// class approch {
//     int a[]; // instance variable

//     // Array set karne ka method
//     void setValue(int a[]) {
//         this.a = a;
//     }

//     // Approach 1: temp variables ke saath
//     void get() {
//         System.out.print("Approach 1 : ");
//         for (int i = 0; i < a.length - 1; i++) {
//             int temp1 = a[i];
//             int temp2 = a[i + 1];
//             if (temp1 == temp2) {
//                 a[i] = a[i + 1];
//             } else {
//                 System.out.print(a[i] + " ");
//             }
//         }
//         System.out.println(a[a.length - 1]);
//     }

//     // Approach 2: Direct != comparison (2 sout)
//     void get2() {
//         System.out.print("Approach 2 : ");
//         for (int i = 0; i < a.length - 1; i++) {
//             if (a[i] != a[i + 1]) {
//                 System.out.print(a[i] + " ");
//             }
//         }
//         System.out.println(a[a.length - 1]); // last element (50) print karne ke liye
//     }

//     // Approach 3: Single loop & single sout (Best)
//     void get3() {
//         System.out.print("Approach 3 : ");
//         for (int i = 0; i < a.length; i++) {
//             if (i == a.length - 1 || a[i] != a[i + 1]) {
//                 System.out.print(a[i] + " ");
//             }
//         }
//         System.out.println();
//     }
// }

// public class array14 {
//     public static void main(String[] args) {
//         int a[] = { 10, 20, 20, 30, 40, 40, 50 };

//         approch obj = new approch();
//         obj.setValue(a);

//         obj.get();
//         obj.get2();
//         obj.get3();
//     }
// }
class approch {
    int a[]; // instance variable

    // Array set karne ka method
    void setValue(int a[]) {
        this.a = a;
    }

    // 1st (Fastest): Direct != comparison (2 sout)
    void get2() {
        System.out.print("Approach 2 (Fastest) : ");
        for (int i = 0; i < a.length - 1; i++) {
            if (a[i] != a[i + 1]) {
                System.out.print(a[i] + " ");
            }
        }
        System.out.println(a[a.length - 1]); // last element (50) print karne ke liye
    }

    // 2nd: Single loop & single sout (Cleanest)
    void get3() {
        System.out.print("Approach 3 (2nd)     : ");
        for (int i = 0; i < a.length; i++) {
            if (i == a.length - 1 || a[i] != a[i + 1]) {
                System.out.print(a[i] + " ");
            }
        }
        System.out.println();
    }

    // 3rd (Slowest): Extra temp variables ke saath
    void get() {
        System.out.print("Approach 1 (3rd)     : ");
        for (int i = 0; i < a.length - 1; i++) {
            int temp1 = a[i];
            int temp2 = a[i + 1];
            if (temp1 == temp2) {
                a[i] = a[i + 1];
            } else {
                System.out.print(a[i] + " ");
            }
        }
        System.out.println(a[a.length - 1]);
    }
}

public class array14 {
    public static void main(String[] args) {
        int a[] = { 10, 20, 20, 30, 40, 40, 50 };

        approch obj = new approch();
        obj.setValue(a);

        // 1st: Approach 2 time
        long s2 = System.nanoTime();
        obj.get2();
        long e2 = System.nanoTime();
        System.out.printf("Time 2 : %.6f seconds\n\n", (e2 - s2) / 1_000_000_000.0);

        // 2nd: Approach 3 time
        long s3 = System.nanoTime();
        obj.get3();
        long e3 = System.nanoTime();
        System.out.printf("Time 3 : %.6f seconds\n\n", (e3 - s3) / 1_000_000_000.0);

        // 3rd: Approach 1 time
        long s1 = System.nanoTime();
        obj.get();
        long e1 = System.nanoTime();
        System.out.printf("Time 1 : %.6f seconds\n\n", (e1 - s1) / 1_000_000_000.0);
    }
}