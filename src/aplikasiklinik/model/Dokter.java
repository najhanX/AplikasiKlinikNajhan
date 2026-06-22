package aplikasiklinik.model;

public class Dokter {

    private int idDokter;
    private String kodeDokter;
    private String namaDokter;
    private String spesialis;
    private String noHp;
    private String alamat;

    public Dokter() {
    }

    public Dokter(int idDokter, String kodeDokter, String namaDokter, String spesialis, String noHp, String alamat) {
        this.idDokter = idDokter;
        this.kodeDokter = kodeDokter;
        this.namaDokter = namaDokter;
        this.spesialis = spesialis;
        this.noHp = noHp;
        this.alamat = alamat;
    }

    public int getIdDokter() {
        return idDokter;
    }

    public void setIdDokter(int idDokter) {
        this.idDokter = idDokter;
    }

    public String getKodeDokter() {
        return kodeDokter;
    }

    public void setKodeDokter(String kodeDokter) {
        this.kodeDokter = kodeDokter;
    }

    public String getNamaDokter() {
        return namaDokter;
    }

    public void setNamaDokter(String namaDokter) {
        this.namaDokter = namaDokter;
    }

    public String getSpesialis() {
        return spesialis;
    }

    public void setSpesialis(String spesialis) {
        this.spesialis = spesialis;
    }

    public String getNoHp() {
        return noHp;
    }

    public void setNoHp(String noHp) {
        this.noHp = noHp;
    }

    public String getAlamat() {
        return alamat;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }
    
    @Override
    public String toString() {
        return namaDokter + " - " + spesialis;
    }
}