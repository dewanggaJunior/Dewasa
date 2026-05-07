package Service;
import Model.Pendaki;
import java.util.Scanner;

public class CariPendaki {

static Scanner input = new Scanner(System.in);

   public static void cariPendaki(Pendaki[] daftarPendaki, int totalPendaki) {
        input.nextLine();
        System.out.print("Cari nama : ");
        String cari = input.nextLine();

        boolean ditemukan = false;
        for (int i = 0; i < totalPendaki; i++) {
            if (daftarPendaki[i].getNama().equalsIgnoreCase(cari)) {
                daftarPendaki[i].tampil();
                ditemukan = true;
            }
        }

        if (!ditemukan) {
            System.out.println("Pendaki dengan nama \"" + cari + "\" tidak ditemukan.");
        }
    }
}
