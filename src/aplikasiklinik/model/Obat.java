package aplikasiklinik.model;

public class Obat {

    private int idObat;
    private String kodeObat;
    private String namaObat;
    private String jenisObat;
    private int stok;
    private double harga;

    public Obat() {
    }

    public Obat(int idObat, String kodeObat, String namaObat, String jenisObat, int stok, double harga) {
        this.idObat = idObat;
        this.kodeObat = kodeObat;
        this.namaObat = namaObat;
        this.jenisObat = jenisObat;
        this.stok = stok;
        this.harga = harga;
    }

    public int getIdObat() {
        return idObat;
    }

    public void setIdObat(int idObat) {
        this.idObat = idObat;
    }

    public String getKodeObat() {
        return kodeObat;
    }

    public void setKodeObat(String kodeObat) {
        this.kodeObat = kodeObat;
    }

    public String getNamaObat() {
        return namaObat;
    }

    public void setNamaObat(String namaObat) {
        this.namaObat = namaObat;
    }

    public String getJenisObat() {
        return jenisObat;
    }

    public void setJenisObat(String jenisObat) {
        this.jenisObat = jenisObat;
    }

    public int getStok() {
        return stok;
    }

    public void setStok(int stok) {
        this.stok = stok;
    }

    public double getHarga() {
        return harga;
    }

    public void setHarga(double harga) {
        this.harga = harga;
    }

    @Override
    public String toString() {
        return namaObat + " - Stok: " + stok;
    }
}