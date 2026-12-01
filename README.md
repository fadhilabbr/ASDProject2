# Sistem Rekomendasi Pengambilan Mata Kuliah (KRS)

Proyek 2 Mata Kuliah **Algoritma dan Struktur Data (ASD)** — Fakultas Ilmu Komputer, Universitas Brawijaya (2026)  
**Dosen Pengampu:** Sigit Adinugroho, S.Kom., M.Sc., Ph.D.

Program Java untuk merekomendasikan mata kuliah yang bisa diambil dan belum bisa diambil pada semester berikutnya berdasarkan riwayat kelulusan mahasiswa serta graf prasyarat (*Directed Acyclic Graph* / DAG). Seluruh struktur data pada proyek ini dibangun secara mandiri tanpa menggunakan Java Collections Framework.

---

## Anggota Kelompok

1. Rifqi Fadhil Abrar
2. Rosy Fredycia Bagaskara
3. Damar Utomo
4. Muhammad Zaki Mahfuzi

---

## Struktur Folder & Kegunaan File

```text
.
├── Main.java
├── Laporan Project ASD - Sistem KRS.pdf
├── data/
│   ├── matakuliah.csv
│   └── prasyarat.csv
├── datastructure/
│   ├── Graph.java
│   ├── MyLinkedList.java
│   ├── MyQueue.java
│   └── Node.java
├── mahasiswa/
│   ├── mhs_01.txt
│   ├── mhs_02.txt
│   └── mhs_03.txt
├── model/
│   ├── Mahasiswa.java
│   └── MataKuliah.java
├── service/
│   ├── CSVParser.java
│   └── RecommendationService.java
├── soal/
│   └── Instruksi.pdf
└── util/
    └── TablePrinter.java
```

### Penjelasan Folder dan File

- **`Main.java`**  
  Titik masuk program. Menyediakan menu interaktif untuk memilih berkas mahasiswa di folder `mahasiswa/` serta mendukung argumen CLI untuk menjalankan parsing data, evaluasi rekomendasi, dan pencetakan hasil.
- **`data/`**  
  Menyimpan data kurikulum dan relasi prasyarat:
  - `matakuliah.csv`: daftar 37 mata kuliah wajib beserta kode, nama, SKS, semester, dan penawaran ganjil/genap.
  - `prasyarat.csv`: daftar 19 relasi prasyarat antarmata kuliah.
- **`mahasiswa/`**  
  Menyimpan berkas kasus uji mahasiswa (`mhs_01.txt`, `mhs_02.txt`, `mhs_03.txt`) yang berisi target semester berikutnya dan daftar kode mata kuliah yang sudah lulus.
- **`datastructure/`**  
  Implementasi struktur data mandiri tanpa Java Collections Framework:
  - `Node.java`: elemen simpul dasar penyimpan data dan pointer `next`.
  - `MyLinkedList.java`: *Singly Linked List* untuk menyimpan daftar mata kuliah, riwayat kelulusan, daftar ketetanggaan graf, dan hasil rekomendasi.
  - `Graph.java`: *Directed Acyclic Graph (DAG)* berbasis *Adjacency List* untuk memodelkan relasi prasyarat, penelusuran prasyarat transitif (DFS), serta pengurutan topologis.
  - `MyQueue.java`: struktur data antrean (FIFO) berbasis `Node` sebagai struktur data pendukung.
- **`model/`**  
  Representasi entitas domain:
  - `MataKuliah.java`: menyimpan atribut mata kuliah dan memeriksa kesesuaian penawaran semester (`isOfferedIn`).
  - `Mahasiswa.java`: menyimpan target semester berikutnya dan riwayat kelulusan (`hasPassed`).
- **`service/`**  
  Logika bisnis dan pengolahan berkas:
  - `CSVParser.java`: membaca dan mengurai `matakuliah.csv`, `prasyarat.csv`, serta berkas mahasiswa `.txt`.
  - `RecommendationService.java`: mengevaluasi mata kuliah yang bisa diambil maupun yang belum bisa diambil beserta prasyarat yang belum terpenuhi.
- **`util/`**  
  Utilitas tampilan:
  - `TablePrinter.java`: memformat dan mencetak hasil rekomendasi ke terminal.
- **`soal/`**  
  Berisi dokumen soal/instruksi proyek (`Instruksi.pdf`).
- **`Laporan Project ASD - Sistem KRS.pdf`**  
  Dokumen laporan akhir proyek.