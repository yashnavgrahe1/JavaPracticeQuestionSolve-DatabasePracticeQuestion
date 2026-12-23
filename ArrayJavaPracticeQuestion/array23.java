/*Question 23: Write a Java program to find the Majority Element of an array.
A majority element in an array of size n is an element that appears more than n/2 times. There can be at most one majority element in the array.
Asked In Practice assignment
Input:
Array = [4, 8, 4, 6, 7, 4, 4, 8]

Output:
Majority Element = 4 */

// import java.util.Arrays;
// import java.util.Scanner;

// class majo {
//     int a[];

//     void setValue(int a[]) {
//         this.a = a;
//     }

//     void getValue1() {
//         boolean visited[] = new boolean[a.length];
//         for (int i = 0; i < a.length; i++) {
//             if (visited[i]) {
//                 continue; // Agar ye element pehle count ho chuka hai toh skip karo
//             }

//             int count = 1;
//             for (int j = i + 1; j < a.length; j++) {
//                 if (a[i] == a[j]) {
//                     count++;
//                     visited[j] = true; // Duplicate ko mark kar do taaki dobara na gine
//                 }
//             }

//             System.out.println(a[i] + " : frequency -----> : " + count);
//         }
//     }

//     void getValue2() {
//         Arrays.sort(a); // Array ban jayega: {5, 5, 5, 6}

//         int count = 1;
//         for (int i = 0; i < a.length - 1; i++) {
//             if (a[i] == a[i + 1]) {
//                 count++;
//             } else {
//                 System.out.println(a[i] + " : frequency -----> : " + count);
//                 count = 1; // Agle element ke liye reset
//             }
//         }
//         // Last element ki frequency print karo
//         System.out.println(a[a.length - 1] + " : frequency -----> : " + count);

//     }

//     void getValue3() {
//         // Pehle max element dhoondho taaki freq array ka size pata chale
//         int max = a[0];
//         for (int i = 1; i < a.length; i++) {
//             if (a[i] > max)
//                 max = a[i];
//         }

//         int freq[] = new int[max + 1];
//         for (int i = 0; i < a.length; i++) {
//             freq[a[i]]++;
//         }

//         for (int i = 0; i < freq.length; i++) {
//             if (freq[i] > 0) {
//                 System.out.println(i + " : frequency -----> : " + freq[i]);
//             }
//         }
//     }
// }

// public class array23 {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.print("Enter the size of an Array : ");
//         int num = sc.nextInt();
//         int a[] = new int[num];
//         System.out.print("Enter the " + num + " Element in array : ");
//         for (int i = 0; i < a.length; i++) {
//             a[i] = sc.nextInt();
//         }
//         majo m = new majo();
//         m.setValue(a);
//         m.getValue1();
//         m.getValue2();
//         m.getValue3();
//     }
// }
import java.util.Arrays;
import java.util.Scanner;

class majo {
    int a[];

    void setValue(int a[]) {
        this.a = a;
    }

    // Approach 1: Brute Force (visited array)
    void getValue1() {
        System.out.println("\n--- Approach 1 (Brute Force) ---");
        boolean visited[] = new boolean[a.length];
        for (int i = 0; i < a.length; i++) {
            if (visited[i]) {
                continue;
            }

            int count = 1;
            for (int j = i + 1; j < a.length; j++) {
                if (a[i] == a[j]) {
                    count++;
                    visited[j] = true;
                }
            }

            System.out.println(a[i] + " : frequency -----> : " + count);
        }
    }

    // Approach 2: Sorting + Single Scan
    void getValue2() {
        System.out.println("\n--- Approach 2 (Sorting + Scan) ---");
        int temp[] = a.clone(); // Original array kharab na ho isliye copy banayi
        Arrays.sort(temp);

        int count = 1;
        for (int i = 0; i < temp.length - 1; i++) {
            if (temp[i] == temp[i + 1]) {
                count++;
            } else {
                System.out.println(temp[i] + " : frequency -----> : " + count);
                count = 1;
            }
        }
        System.out.println(temp[temp.length - 1] + " : frequency -----> : " + count);
    }

    // Approach 3: Frequency Array
    void getValue3() {
        System.out.println("\n--- Approach 3 (Frequency Array) ---");
        int max = a[0];
        for (int i = 1; i < a.length; i++) {
            if (a[i] > max)
                max = a[i];
        }

        int freq[] = new int[max + 1];
        for (int i = 0; i < a.length; i++) {
            freq[a[i]]++;
        }

        for (int i = 0; i < freq.length; i++) {
            if (freq[i] > 0) {
                System.out.println(i + " : frequency -----> : " + freq[i]);
            }
        }
    }
}

public class array23 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of an Array : ");
        int num = sc.nextInt();
        int a[] = new int[num];
        System.out.print("Enter the " + num + " Element in array : ");
        for (int i = 0; i < a.length; i++) {
            a[i] = sc.nextInt();
        }

        majo m = new majo();
        m.setValue(a);

        String names[] = new String[3];
        double times[] = new double[3];

        // Approach 1 Time
        long s1 = System.nanoTime();
        m.getValue1();
        long e1 = System.nanoTime();
        names[0] = "Approach 1 (getValue1)";
        times[0] = (e1 - s1) / 1_000_000_000.0;

        // Approach 2 Time
        long s2 = System.nanoTime();
        m.getValue2();
        long e2 = System.nanoTime();
        names[1] = "Approach 2 (getValue2)";
        times[1] = (e2 - s2) / 1_000_000_000.0;

        // Approach 3 Time
        long s3 = System.nanoTime();
        m.getValue3();
        long e3 = System.nanoTime();
        names[2] = "Approach 3 (getValue3)";
        times[2] = (e3 - s3) / 1_000_000_000.0;

        // Sort both arrays together by time (fastest -> slowest)
        for (int i = 0; i < times.length - 1; i++) {
            for (int j = i + 1; j < times.length; j++) {
                if (times[i] > times[j]) {
                    double tempTime = times[i];
                    times[i] = times[j];
                    times[j] = tempTime;

                    String tempName = names[i];
                    names[i] = names[j];
                    names[j] = tempName;
                }
            }
        }

        // Print arranged result
        System.out.println("\n--- Arranged Time Wise (Fastest to Slowest) ---");
        for (int i = 0; i < times.length; i++) {
            System.out.printf("%d. %-24s : %.6f seconds\n", (i + 1), names[i], times[i]);
        }

        sc.close();
    }
}