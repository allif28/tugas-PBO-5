package tugas5;

import java.util.Scanner;

public class penjumlahanBilangan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int jumlah = 0;
        char lagi;

        do {
            System.out.print("Masukkan bilangan: ");
            int bil = input.nextInt();
            jumlah += bil;

            System.out.print("Tambah lagi? (y/n): ");
            lagi = input.next().charAt(0);
        } while (lagi == 'y' || lagi == 'Y');

        System.out.println("Total jumlah bilangan: " + jumlah);
    }
}

