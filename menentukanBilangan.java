package tugas5;

import java.util.Scanner;

public class menentukanBilangan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int max, min, angka;

        System.out.print("Masukkan angka ke-1: ");
        angka = input.nextInt();
        max = angka;
        min = angka;

        for (int i = 2; i <= 10; i++) {
            System.out.print("Masukkan angka ke-" + i + ": ");
            angka = input.nextInt();
            if (angka > max) max = angka;
            if (angka < min) min = angka;
        }

        System.out.println("Bilangan terbesar: " + max);
        System.out.println("Bilangan terkecil: " + min);
    }
}
