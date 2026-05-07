package Model;

public class PendakiTektok extends Pendaki {

    public PendakiTektok(String nama, int umur, int mulai, int durasi, Guide guide) {
        super(nama, umur, mulai, durasi, guide);
    }
    
    @Override
    public String getJenis() {
        return "Tektok";
    }
}