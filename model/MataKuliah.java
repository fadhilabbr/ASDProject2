package model;

public class MataKuliah {
    private String kode;
    private String nama;
    private int sks;
    private int semester;
    private String ganjilGenap;

    public MataKuliah(String kode, String nama, int sks, int semester, String ganjilGenap) {
        this.kode = kode;
        this.nama = nama;
        this.sks = sks;
        this.semester = semester;
        this.ganjilGenap = ganjilGenap;
    }

    public String getKode() {
        return kode;
    }

    public String getNama() {
        return nama;
    }

    public int getSks() {
        return sks;
    }

    public int getSemester() {
        return semester;
    }

    public String getGanjilGenap() {
        return ganjilGenap;
    }

    public boolean isOfferedIn(String targetSemester) {
        if (targetSemester == null) {
            return false;
        }
        if (this.ganjilGenap.equalsIgnoreCase("Keduanya")) {
            return true;
        }
        return this.ganjilGenap.equalsIgnoreCase(targetSemester);
    }

    @Override
    public String toString() {
        return kode + " " + nama + " " + sks + " SKS";
    }
}
