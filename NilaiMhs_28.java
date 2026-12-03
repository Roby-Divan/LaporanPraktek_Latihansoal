import java.util.Scanner;

public class NilaiMhs_28 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int jumlahMahasiswa = 0;
        int jumlahLulus = 0;
        int jumlahTidakLulus = 0;
        String tambahMahasiswa;

        do {
            System.out.print("Masukkan nama mahasiswa: ");
            String nama = input.nextLine();

            double kuis = bacaNilai(input, "Kuis");
            double uts = bacaNilai(input, "UTS");
            double uas = bacaNilai(input, "UAS");

            double totalTugas = 0;
            for (int i = 1; i <= 5; i++) {
                totalTugas += bacaNilai(input, "Tugas ke-" + i);
            }
            double rataRataTugas = totalTugas / 5;

            double nilaiAkhir = hitungNilaiAkhir(kuis, uts, uas, rataRataTugas);
            String status = tentukanStatus(nilaiAkhir);

            System.out.printf("Nama: %s%n", nama);
            System.out.printf("Nilai Akhir: %.2f%n", nilaiAkhir);
            System.out.println("Status: " + status);

            jumlahMahasiswa++;
            if (status.equals("LULUS")) {
                jumlahLulus++;
            } else {
                jumlahTidakLulus++;
            }

            while (true) {
                System.out.print("Tambah mahasiswa? (y/t): ");
                tambahMahasiswa = input.nextLine().trim();
                if (tambahMahasiswa.equalsIgnoreCase("y")
                        || tambahMahasiswa.equalsIgnoreCase("t")) {
                    break;
                }
                System.out.println("Masukkan y atau t.");
            }
        } while (tambahMahasiswa.equalsIgnoreCase("y"));

        System.out.println("\nJumlah mahasiswa: " + jumlahMahasiswa);
        System.out.println("Jumlah lulus: " + jumlahLulus);
        System.out.println("Jumlah tidak lulus: " + jumlahTidakLulus);
        input.close();
    }

    public static double bacaNilai(Scanner input, String jenisNilai) {
        double nilai;
        while (true) {
            System.out.print("Masukkan nilai " + jenisNilai + " (0-100): ");
            if (!input.hasNextDouble()) {
                input.next();
                System.out.println("Nilai harus berupa angka 0-100. Silakan ulangi.");
                continue;
            }

            nilai = input.nextDouble();
            input.nextLine();
            if (nilai >= 0 && nilai <= 100) {
                return nilai;
            }
            System.out.println("Nilai tidak valid. Masukkan nilai 0-100.");
        }
    }

    public static double hitungNilaiAkhir(double kuis, double uts, double uas, double rataRataTugas) {
        return (0.35 * kuis) + (0.15 * uts) + (0.30 * uas) + (0.20 * rataRataTugas);
    }

    public static String tentukanStatus(double nilaiAkhir) {
        if (nilaiAkhir > 50) {
            return "LULUS";
        }
        return "TIDAK LULUS";
    }
}
