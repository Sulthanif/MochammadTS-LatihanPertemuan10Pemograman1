import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner Sulthan = new Scanner(System.in);
        int[] Angka = new int[5];
        int Total = 0;

        System.out.println("Input 5 Bilangan");
        for (int i = 0; i < Angka.length; i++) {
            System.out.print("Masukkan bilangan ke " + (i + 1) + " (indeks " + i + "): ");
            Angka[i] = Sulthan.nextInt();
            Total += Angka[i];
        }
        double RataRata = (double) Total / Angka.length;
        System.out.println("Jumlah    : " + Total);
        System.out.println("Rata rata : " + RataRata);
        System.out.println();

        System.out.println("Element Genap");
        boolean AdaGenap = false;
        for (int i = 0; i < Angka.length; i++) {
            if (Angka[i] % 2 == 0) {
                System.out.println("Angka " + Angka[i] + " ditemukan pada indeks ke" + i);
                AdaGenap = true;
            }
        }
        if (!AdaGenap) {
            System.out.println("Tidak ada bilangan genap");
        }
        System.out.println();

        System.out.println("Nilai Terbesar Dan Terkecil");
        int Max = Angka[0], IndeksMax = 0;
        int Min = Angka[0], IndeksMin = 0;
        for (int i = 1; i < Angka.length; i++) {
            if (Angka[i] > Max) {
                Max = Angka[i];
                IndeksMax = i;
            }
            if (Angka[i] < Min) {
                Min = Angka[i];
                IndeksMin = i;
            }
        }
        System.out.println("Nilai terbesar : " + Max + " (di indeks ke " + IndeksMax + ")");
        System.out.println("Nilai terkecil : " + Min + " (di indeks ke " + IndeksMin + ")");
        System.out.println();

        System.out.println("Cari Linear");
        System.out.print("Masukkan angka yang ingin dicari : ");
        int Target = Sulthan.nextInt();
        boolean Ditemukan = false;
        for (int i = 0; i < Angka.length; i++) {
            if (Angka[i] == Target) {
                System.out.println("Angka " + Target + " ditemukan pada indeks ke " + i);
                Ditemukan = true;
                break;
            }
        }
        if (!Ditemukan) {
            System.out.println("Angka " + Target + " tidak ditemukan di dalam array");
        }

        Sulthan.close();
    }
}