import java.util.Scanner;

public class BankSampah17 {

    static Scanner sc = new Scanner(System.in);

    static double[] inputSetoran(int n) {
        double[] data = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Masukkan berat setoran nasabah ke-" + (i + 1) + ": ");
            data[i] = sc.nextDouble();
        }
        return data;
    }

    static void tampilSetoran(double[] setoran) {
        System.out.println("Data Setoran Sampah");
        for (int i = 0; i < setoran.length; i++) {
            System.out.println("Nasabah ke-" + (i + 1) + ": " + setoran[i] + " kg");
        }
    }

    static double totalSetoran(double[] setoran) {
        double total = 0;
        for (double berat : setoran) {
            total += berat;
        }
        return total;
    }

    static double hitungSaldo(double beratSetoran, double hargaPerKg) {
        return beratSetoran * hargaPerKg;
    }

    static int nasabahTerbanyak(double[] setoran) {
        int indeksMaks = 0;
        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[indeksMaks]) {
                indeksMaks = i;
            }
        }
        return indeksMaks;
    }

    public static void main(String[] args) {
        System.out.print("Masukkan jumlah nasabah: ");
        int n = sc.nextInt();

        double[] dataSetoran = inputSetoran(n);
        tampilSetoran(dataSetoran);

        double totalBerat = totalSetoran(dataSetoran);
        System.out.println("Total berat setoran seluruh nasabah: " + totalBerat + " kg");

        double hargaPerKg = 3000;
        System.out.println("Saldo Setiap Nasabah (Rp3.000/kg)");
        for (int i = 0; i < dataSetoran.length; i++) {
            double saldo = hitungSaldo(dataSetoran[i], hargaPerKg);
            System.out.printf("Nasabah ke-%d: Rp%,.0f\n", (i + 1), saldo);
        }

        int indeksTerbanyak = nasabahTerbanyak(dataSetoran);
        System.out.println("Nasabah dengan setoran terbanyak adalah Nasabah ke-" + (indeksTerbanyak + 1) + " (" + dataSetoran[indeksTerbanyak] + " kg)");
    }
}