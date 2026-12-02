import java.util.Scanner;

public class RekapLaundry17 {

    static Scanner sc = new Scanner(System.in);

    static void inputData(int[][] data, String[] layanan, String[] hari) {
        for (int i = 0; i < layanan.length; i++) {
            System.out.println("\nInput berat cucian (kg) untuk layanan " + layanan[i] + ":");
            for (int j = 0; j < hari.length; j++) {
                System.out.print("  " + hari[j] + " : ");
                data[i][j] = sc.nextInt();
            }
        }
    }

    static void tampilTabel(int[][] data, String[] layanan, int[] harga, String[] hari) {
        int lebarTabel = 28 + (hari.length * 13);

        System.out.println("\n================ REKAP LAUNDRY ================");
        System.out.printf("%-15s | %-10s", "Layanan", "Harga/kg");
        for (String h : hari) {
            System.out.printf(" | %-10s", h);
        }
        System.out.println();

        for (int i = 0; i < lebarTabel; i++) {
            System.out.print("-");
        }
        System.out.println();

        for (int i = 0; i < layanan.length; i++) {
            System.out.printf("%-15s | Rp%-8d", layanan[i], harga[i]);
            for (int j = 0; j < hari.length; j++) {
                System.out.printf(" | %-10d", data[i][j]);
            }
            System.out.println();
        }

        for (int i = 0; i < lebarTabel; i++) {
            System.out.print("-");
        }
        System.out.println();
    }

    static int totalPerLayanan(int[][] data, int indeksLayanan) {
        int total = 0;
        for (int j = 0; j < data[indeksLayanan].length; j++) {
            total += data[indeksLayanan][j];
        }
        return total;
    }

    static void tampilLayananTertinggi(int[][] data, String[] layanan) {
        int indeksMax = 0;
        int maksBerat = totalPerLayanan(data, 0);

        for (int i = 1; i < layanan.length; i++) {
            int totalSekarang = totalPerLayanan(data, i);
            if (totalSekarang > maksBerat) {
                maksBerat = totalSekarang;
                indeksMax = i;
            }
        }
        System.out.printf("\n%-23s : %s (%d kg)\n", "Layanan berat tertinggi", layanan[indeksMax], maksBerat);
    }

    static int hariTersibuk(int[][] data) {
        int indeksHariMaks = 0;
        int maksHari = 0;

        for (int j = 0; j < data[0].length; j++) {
            int totalHari = 0;
            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
            }
            if (j == 0 || totalHari > maksHari) {
                maksHari = totalHari;
                indeksHariMaks = j;
            }
        }
        return indeksHariMaks;
    }

    static void tampilPendapatan(int[][] data, String[] layanan, int[] harga, int jumlahHari) {
        System.out.println("\n====== Rincian Pendapatan Laundry ======");
        long totalPendapatan = 0;

        for (int i = 0; i < layanan.length; i++) {
            int beratLayanan = totalPerLayanan(data, i);
            long pendapatanLayanan = (long) beratLayanan * harga[i];
            totalPendapatan += pendapatanLayanan;
            System.out.printf("%-15s (%3d kg) : Rp%,d\n", layanan[i], beratLayanan, pendapatanLayanan);
        }
        System.out.println("----------------------------------------");
        System.out.printf("%-24s : Rp%,d\n", "Total Pendapatan " + jumlahHari + " Hari", totalPendapatan);
    }

    public static void main(String[] args) {
        System.out.print("Masukkan jumlah layanan : ");
        int jumlahLayanan = sc.nextInt();
        System.out.print("Masukkan jumlah hari    : ");
        int jumlahHari = sc.nextInt();
        sc.nextLine();

        String[] namaLayanan = new String[jumlahLayanan];
        int[] hargaPerKg = new int[jumlahLayanan];
        String[] hari = new String[jumlahHari];
        int[][] dataCucian = new int[jumlahLayanan][jumlahHari];

        for (int j = 0; j < jumlahHari; j++) {
            hari[j] = "Hari ke-" + (j + 1);
        }

        for (int i = 0; i < jumlahLayanan; i++) {
            System.out.print("\nNama layanan ke-" + (i + 1) + "     : ");
            namaLayanan[i] = sc.nextLine();
            System.out.print("Harga/kg layanan ke-" + (i + 1) + " : ");
            hargaPerKg[i] = sc.nextInt();
            sc.nextLine();
        }

        inputData(dataCucian, namaLayanan, hari);
        tampilTabel(dataCucian, namaLayanan, hargaPerKg, hari);
        tampilLayananTertinggi(dataCucian, namaLayanan);

        int hariTersibuk = hariTersibuk(dataCucian);
        System.out.printf("%-23s : %s\n", "Hari tersibuk", hari[hariTersibuk]);

        tampilPendapatan(dataCucian, namaLayanan, hargaPerKg, jumlahHari);
    }
}