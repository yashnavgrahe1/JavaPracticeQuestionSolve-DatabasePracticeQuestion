public class pattern22 {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            boolean f = true;
            for (int j = 1; j <= 9; j++) {
                if ((j >= 6 - i && j <= 4 + i) && f) {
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
