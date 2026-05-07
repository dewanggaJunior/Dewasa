package Service;
import Model.Pendaki;

public class TampilPendaki {
   public static void tampilSemua(Pendaki[] daftarPendaki, int totalPendaki) {

        if (totalPendaki == 0) {
            System.out.println("Belum Ada Daftar Pendaki");
            return;
        }

        int ke = 1;
        for (int i = 0; i < totalPendaki; i++) {
            System.out.println("Pendaki ke-" + ke++);
            daftarPendaki[i].tampil();
        }
    }
    
}
