public class pattern28 {
    public static void main(String[] args) {
        for (int i = 1; i <= 9; i++) {
            boolean f = true;
            for (int j = 1; j <= 9; j++) {
                if ((((j >= 6 - i && j <= 4 + i) && i <= 5) || ((j >= i - 4 && j <= 14 - i) && 5 <= i)) && f) {
                    System.out.print(" * ");
                    f = false;
                } else {
                    System.out.print("   ");
                    f = true;
                }
            }
            System.out.println();
        }
    }
}