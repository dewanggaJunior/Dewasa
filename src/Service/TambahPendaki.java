package Service;
import Model.*;
import java.util.Scanner;

public class TambahPendaki {

static Scanner input = new Scanner(System.in);

    public static void tambahPendaki(Pendaki[] daftarPendaki, int totalPendaki, Guide[] daftarGuide, int totalGuide) {
        input.nextLine();

        System.out.print("Nama : ");
        String nama = input.nextLine();

        System.out.print("Umur : ");
        int umur = input.nextInt();

        System.out.print("Tanggal mulai : ");
        int mulai = input.nextInt();

        System.out.print("Durasi : ");
        int durasi = input.nextInt();

        int selesai = mulai + durasi - 1;

        System.out.println("1. Camp");
        System.out.println("2. Tektok");
        int jenis = input.nextInt();

        Guide pilihGuide = null;

        System.out.println("Pakai guide?");
        System.out.println("1. Ya");
        System.out.println("2. Tidak");
        int pg = input.nextInt();

        if (pg == 1) {
            System.out.println("Guide tersedia:");

            boolean adaGuide = false;

            for (int i = 0; i < totalGuide; i++) {
                if (daftarGuide[i].tersedia(mulai, selesai)) {
                    System.out.println((i + 1) + ". " + daftarGuide[i].getNama());
                    adaGuide = true;
                }
            }

            if (!adaGuide) {
                System.out.println("Tidak ada guide yang tersedia pada tanggal tersebut.");
            } else {
                System.out.print("Pilih (nomor urut guide) : ");
                int g = input.nextInt() - 1;

                if (g >= 0 && g < totalGuide && daftarGuide[g].tersedia(mulai, selesai)) {
                    pilihGuide = daftarGuide[g];
                    daftarGuide[g].tambahJadwal(mulai, selesai);
                } else {
                    System.out.println("Pilihan guide tidak valid atau guide tidak tersedia. Pendaki didaftarkan tanpa guide.");
                }
            }
        }

        if (jenis == 1)
            daftarPendaki[totalPendaki++] =
                    new PendakiNgecamp(nama, umur, mulai, durasi, pilihGuide);
        else
            daftarPendaki[totalPendaki++] =
                    new PendakiTektok(nama, umur, mulai, durasi, pilihGuide);
    }

}
