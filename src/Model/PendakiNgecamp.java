package Model;

public class PendakiNgecamp extends Pendaki {

    public PendakiNgecamp(String nama, int umur, int mulai, int durasi, Guide guide) {
        super(nama, umur, mulai, durasi, guide);
    }

    @Override
    public String getJenis() {
        return "Camp";
    }
}