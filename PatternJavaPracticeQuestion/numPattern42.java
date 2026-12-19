public class numPattern42 {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            int temp = 6 - i;
            for (int j = 1; j <= 5; j++) {
                if (j <= 6 - i) {
                    if (j % 2 == 0) {
                        System.out.print(" * ");
                    } else {
                        System.out.print(temp-- + " ");
                    }
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
}
