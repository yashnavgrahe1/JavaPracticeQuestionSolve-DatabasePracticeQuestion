public class pattern23 {
    public static void main(String[] args) {
        for (int i = 1; i <= 9; i++) {
            for (int j = 1; j <= 5; j++) {
                if (((i >= j) && i <= 5) || (10 - i >= j && 5 <= i)) {
                    if (j % 2 == 0) {
                        System.out.print(" * ");
                    } else {
                        System.out.print(" # ");
                    }
                } else {
                    System.out.print("   ");
                }
            }
            System.out.println();
        }
    }
}
