package Model;

public class Guide {
    private String nama;
    private int[] mulai = new int[10];
    private int[] selesai = new int[10];
    private int total = 0;

    public Guide(String nama) {
        this.nama = nama;
    }

    public String getNama() {
        return nama;
    }

    public boolean tersedia(int m, int s) {
        for (int i = 0; i < total; i++) {
            if (!(s < mulai[i] || m > selesai[i])) {
                return false;
            }
        }
        return true;
    }

    public void tambahJadwal(int m, int s) {
        mulai[total] = m;
        selesai[total] = s;
        total++;
    }

    public void hapusJadwal(int m, int s) {
    for (int i = 0; i < total; i++) {
        if (mulai[i] == m && selesai[i] == s) {
            for (int j = i; j < total - 1; j++) {
                mulai[j] = mulai[j + 1];
                selesai[j] = selesai[j + 1];
            }
            total--;
            return;
        }
    }
}
}