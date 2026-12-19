public class pattern21 {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            boolean flag = true;
            for (int j = 1; j <= 9; j++) {
                if ((i == j || j == (10 - i) || i == 1) && flag) {
                    System.out.print(" * ");
                    flag = false;
                } else {
                    System.out.print("   ");
                    flag = true;
                }
            }
            System.out.println();
        }
    }
}
