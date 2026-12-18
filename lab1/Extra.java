public class Extra {
    public static void main(String[] args) {
        int x = 2;
        int y;

        if (x < 2) {
            int sum = 0;
            for (int i = 2; i <= 13; i++) {
                sum = sum + i;
            }
            y = sum;
        } else {
            y = 45;
        }

        System.out.println("x=" + x + ", y=" + y);
    }
}
