package Service;
import Model.Pendaki;
import java.util.Scanner;

public class HapusPendaki {
    
static Scanner input = new Scanner(System.in);
    
    public static void hapusPendaki(Pendaki[] daftarPendaki, int totalPendaki) {

        
        if (totalPendaki == 0) {
            System.out.println("Belum Ada Daftar Pendaki");
            return;
        }

        int ke = 1;
        for (int i = 0; i < totalPendaki; i++) {
            System.out.println("Pendaki ke-" + ke++);
            daftarPendaki[i].tampil();
        }

        System.out.print("Pilih Urutan Pendaki Yang Mau Dihapus : ");
        int nomor = input.nextInt();

        if (nomor < 1 || nomor > totalPendaki) {
            System.out.println("Input Tidak Valid !!");
            return;
        }

        int index = nomor - 1;
        Pendaki pendakiDihapus = daftarPendaki[index];

        if (pendakiDihapus.getGuide() != null) {
            int mulai  = pendakiDihapus.getTanggalMulai();
            int selesai = mulai + pendakiDihapus.getDurasi() - 1;
            pendakiDihapus.getGuide().hapusJadwal(mulai, selesai);
        }

        for (int i = index; i < totalPendaki - 1; i++) {
            daftarPendaki[i] = daftarPendaki[i + 1];
        }

        daftarPendaki[totalPendaki - 1] = null;
        totalPendaki--;

        System.out.println("Pendaki Berhasil DiHapus");


    }
    
}
