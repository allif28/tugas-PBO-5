package tugas5;

public class HalfTriangleFullTriangle {
    public static void main(String[] args) {
        int n = 5;

        System.out.println("Half Triangle:");
        for (int i = 1; i <= n; i++) {
            for (int s = 1; s <= n - i; s++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= (2 * i - 1); j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        System.out.println("\nFull Triangle:");
        int mid = (n / 2) + 1; 

        for (int i = 1; i <= n; i++) {
            int bintang, spasi;
            if (i <= mid) {
                bintang = 2 * i - 1;
                spasi = mid - i;
            } else {
                bintang = 2 * (n - i + 1) - 1;
                spasi = i - mid;
            }

            for (int s = 1; s <= spasi; s++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= bintang; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
