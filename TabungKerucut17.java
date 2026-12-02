import java.util.Scanner;

public class TabungKerucut17 {
    static double LuasLingkaran(double r) {
        return Math.PI * r * r;
    }

    static double VolumeTabung(double r, double t) {
        return LuasLingkaran(r) * t;
    }

    static double LuasPermukaanTabung(double r, double t) {
        double KelilingAlas = 2 * Math.PI * r;
        return (2 * LuasLingkaran(r)) + (KelilingAlas * t);
    }

    static double VolumeKerucut(double r, double t) {
        return VolumeTabung(r, t) / 3.0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int pilihan;

        do {
            System.out.println("======== Tabung & Kerucut ========");
            System.out.println("1. luas Lingkaran");
            System.out.println("2. Volume Tabung");
            System.out.println("3. Luas Permukaan Tabung");
            System.out.println("4. Volume Kerucut");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu (1-4): ");
            pilihan = sc.nextInt();

            if (pilihan == 0) {
                System.out.println("Terima Kasih");
                break;
            }

            if (pilihan < 1 || pilihan > 4) {
                System.out.println("Pilihan tidak valid!");
                continue;
            }

            System.out.print("Masukkan jari-jari(r): ");
            double r = sc.nextDouble();
            double t = 0;
            if (pilihan != 1) {
                System.out.print("Masukkan tinggi(t): ");
                t = sc.nextDouble();
            }

            switch (pilihan) {
                case 1:
                    System.out.printf("Luas Lingkaran = %.2f\n", LuasLingkaran(r));
                    break;
                case 2:
                    System.out.printf("Volume Tabung = %.2f\n", VolumeTabung(r, t));
                    break;
                case 3:
                    System.out.printf("Luas Permukaan Tabung = %.2f\n", LuasPermukaanTabung(r, t));
                    break;
                case 4:
                    System.out.printf("Volume Kerucut = %.2f\n", VolumeKerucut(r, t));
                    break;
                default:
                    break;
            }

        } while (pilihan != 0);
        
    }
}
