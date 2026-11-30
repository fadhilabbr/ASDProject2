package model;

import datastructure.MyLinkedList;

public class Mahasiswa {
    private String semesterBerikutnya;
    private MyLinkedList daftarLulus;

    public Mahasiswa(String semesterBerikutnya, MyLinkedList daftarLulus) {
        this.semesterBerikutnya = semesterBerikutnya;
        this.daftarLulus = daftarLulus != null ? daftarLulus : new MyLinkedList();
    }

    public String getSemesterBerikutnya() {
        return semesterBerikutnya;
    }

    public MyLinkedList getDaftarLulus() {
        return daftarLulus;
    }

    public boolean hasPassed(String kode) {
        return daftarLulus.contains(kode);
    }
}
