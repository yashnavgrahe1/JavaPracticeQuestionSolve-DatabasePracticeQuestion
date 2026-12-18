public class pattern13 {
    public static void main(String[] args) {
        for (int i = 1; i <= 13; i++) {
            for (int j = 1; j <= 7; j++) {
                if ((j <= 8 - i && i <= 7) || (j <= i - 6 && 7 <= i)) {
                    System.out.print(" * ");
                } else {
                    System.out.print("   ");
                }
            }
            System.out.println();
        }
    }
}
