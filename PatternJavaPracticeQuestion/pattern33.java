public class pattern33 {
    public static void main(String[] args) {
        for (int i = 1; i <= 9; i++) {
            for (int j = 1; j <= 9; j++) {
                if (((j <= i || j >= 10 - i) && i <= 5) || ((j >= i || j <= 10 - i) && 5 <= i)) {
                    System.out.print(" * ");
                } else {
                    System.out.print("   ");
                }
            }
            System.out.println();
        }
    }
}
// ||(()&&5<=i)