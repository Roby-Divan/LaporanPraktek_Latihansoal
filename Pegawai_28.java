import java.util.Scanner;

public class Pegawai_28 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan jumlah pegawai: ");
        int jmlPegawai = input.nextInt();
        input.nextLine();
        
        int jamkerja[][] = new int[jmlPegawai][5];
        String pegawai[] = new String[jmlPegawai];
        int[] totalKerja = new int[jmlPegawai];
        
        for (int i = 0; i < pegawai.length; i++) {
            System.out.println("Masukkan nama Pegawai");
            pegawai[i] = input.nextLine();
            for (int j = 0; j < jamkerja[i].length; j++) {
                do {
                    System.out.print("Masukkan jam kerja " + pegawai[i] + " hari ke - " + (j + 1) + ": ");
                    jamkerja[i][j] = input.nextInt();
                    totalKerja[i] += jamkerja[i][j];
                    if (jamkerja[i][j] < 0 || jamkerja[i][j] > 12) {
                        System.out.println("Jam kerja tidak valid, mohon ulangi input");
                    }
                    
                } while (jamkerja[i][j] < 0 || jamkerja[i][j] > 12);
            }
            input.nextLine();
        }


        for (int i = 0; i < pegawai.length; i++) {
            System.out.println("Nama: " + pegawai[i] + " pegawai ke- " + (i + 1));
            for (int j = 0; j < jamkerja[i].length; j++) {
                System.out.println("hari ke-" + (j + 1) + " adalah: " + jamkerja[i][j]);
            }
            int terbanyak = cariJamTerbanyak(jamkerja[i]);
            String status = tentukanStatusLembur(totalKerja[i]);
            System.out.println("Jam kerja terbanyak: " + terbanyak);
            System.out.println("Status Pegawai" + status);
        }
        input.close();
    }

    public static int cariJamTerbanyak(int[] jamKerja) {
        int tinggi = 0;
        for (int i = 0; i < jamKerja.length; i++){
            if (jamKerja[i] > tinggi) {
                tinggi = jamKerja[i];
            }
        }
        return tinggi;
    }
    public static String tentukanStatusLembur(int totalKerja) {
        if (totalKerja > 40) {
            return " lembur";
        } else {
            return " Tidak Lembur";
        }
    }
}
