package Service;
import Model.Pendaki;

public class SortirPendaki {
    
   public static void sortingJenis(Pendaki[] daftarPendaki, int totalPendaki) {
        for (int i = 0; i < totalPendaki - 1; i++) {
            for (int j = 0; j < totalPendaki - i - 1; j++) {

                if (daftarPendaki[j].getJenis()
                        .compareTo(daftarPendaki[j + 1].getJenis()) > 0) {

                    Pendaki temp = daftarPendaki[j];
                    daftarPendaki[j] = daftarPendaki[j + 1];
                    daftarPendaki[j + 1] = temp;
                }
            }
        }

        System.out.println("Data sudah di sorting");
    }
}
