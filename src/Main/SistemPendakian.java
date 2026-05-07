package Main;
import Model.*;
import Service.*;
import java.util.Scanner;

public class SistemPendakian { 
    
static Pendaki[] daftarPendaki = new Pendaki[50];
static int totalPendaki = 0;
static Guide[] daftarGuide = new Guide[5];
static int totalGuide = 0;
static Scanner input = new Scanner(System.in);

    public static void main(String[] argsPendaki) {
  
        daftarGuide[totalGuide++] = new Guide("Dewangga");
        daftarGuide[totalGuide++] = new Guide("Tio");
        daftarGuide[totalGuide++] = new Guide("Dzawin Nur Cahya");
        daftarGuide[totalGuide++] = new Guide("Gerald Cahyo");
        daftarGuide[totalGuide++] = new Guide("Furky");

        int pilih;
        do {
            System.out.println("========================================");
            System.out.println("  Nama : Prawira Habib Dewangga");
            System.out.println("  NIM  : 25051204394 ");
            System.out.println("  SISTEM PENDAKIAN GUNUNG - PENGELOLAAN PENDAKI");
            System.out.println("========================================");
            System.out.println("=== SISTEM PENDAKIAN ===");
            System.out.println("1. Tambah Pendaki");
            System.out.println("2. Hapus Pendaki");
            System.out.println("3. Daftar Pendaki");
            System.out.println("4. Cari Pendaki");
            System.out.println("5. Sorting Jenis Pendakian");
            System.out.println("6. Keluar");
            System.out.print("Pilih : ");
            pilih = input.nextInt();

            switch (pilih) {
                case 1 -> TambahPendaki.tambahPendaki(daftarPendaki, totalPendaki, daftarGuide, totalGuide);
                case 2 -> HapusPendaki.hapusPendaki(daftarPendaki, totalPendaki);
                case 3 -> TampilPendaki.tampilSemua(daftarPendaki, totalPendaki);
                case 4 -> CariPendaki.cariPendaki(daftarPendaki, totalPendaki);
                case 5 -> SortirPendaki.sortingJenis(daftarPendaki, totalPendaki);
            }

        } while (pilih != 6);
    }
}