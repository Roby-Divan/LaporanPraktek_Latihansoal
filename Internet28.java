import java.util.Scanner;

public class Internet28 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int hasil[] = new int[5];
        int gagal = 0;
        for (int i = 0; i < hasil.length; i++) {
            System.out.println("Uji ke-" + (i + 1) + " (Mbps): ");
            hasil[i] = input.nextInt();
            if (hasil[i] == 0) {
                gagal++;
            }
        }
        double rataRata = hitungRataRata(hasil, gagal);
        String hasilStatus = tentukanStatus(rataRata);
        System.out.println("Jumlah uji gagal: " + gagal);
        System.out.println("Rata-rata kecepatan: " + rataRata + " Mbps");
        System.out.println("Status: " + hasilStatus);
        input.close();
    }

    public static double hitungRataRata(int hasil[], int gagal) {
        double total = 0;
        int berhasil = hasil.length - gagal;

        for (double nilai : hasil) {
            if (nilai != 0) {
                total += nilai;
            }
        }
        if (berhasil == 0) {
            return 0;
        }
        return total / berhasil;
    }

    public static String tentukanStatus(double rataRata) {
        if (rataRata >= 20) {
            return "LAYAK";
        } else {
            return "TIDAK LAYAK";
        }
    }
}
