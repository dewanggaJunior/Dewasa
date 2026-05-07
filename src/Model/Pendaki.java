package Model;

public abstract class Pendaki {
    private String nama;
    private int umur;
    private int tanggalMulai;
    private int durasi;
    protected Guide guide;

    public Pendaki(String nama, int umur, int tanggalMulai, int durasi, Guide guide) {
        this.nama = nama;
        this.umur = umur;
        this.tanggalMulai = tanggalMulai;
        this.durasi = durasi;
        this.guide = guide;
    }

    public String getNama() { return nama; }
    public int getUmur() { return umur; }
    public int getTanggalMulai() { return tanggalMulai; }
    public int getDurasi() { return durasi; }
    public Guide getGuide() {return guide; }

    public abstract String getJenis();

    public void tampil() {
        System.out.println("Nama   : " + nama);
        System.out.println("Umur   : " + umur);
        System.out.println("Jenis  : " + getJenis());
        System.out.println("Mulai  : " + tanggalMulai);
        System.out.println("Durasi : " + durasi + " hari");

        if (guide != null)
            System.out.println("Guide  : " + guide.getNama());
        else
            System.out.println("Guide  : Tidak pakai");

        System.out.println("----------------------");
    }
}