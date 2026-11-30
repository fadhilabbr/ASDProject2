package service;

import datastructure.Graph;
import datastructure.MyLinkedList;
import model.Mahasiswa;
import model.MataKuliah;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class CSVParser {
    public MyLinkedList parseMataKuliah(String filePath) throws IOException {
        MyLinkedList list = new MyLinkedList();
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line = reader.readLine(); 
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }
                String[] parts = line.split(";");
                if (parts.length >= 5) {
                    String kode = parts[0].trim();
                    String nama = parts[1].trim();
                    int sks = Integer.parseInt(parts[2].trim());
                    int semester = Integer.parseInt(parts[3].trim());
                    String ganjilGenap = parts[4].trim();

                    list.add(new MataKuliah(kode, nama, sks, semester, ganjilGenap));
                }
            }
        }
        return list;
    }

    public void parsePrasyarat(String filePath, Graph graph) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line = reader.readLine();
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }
                String[] parts = line.split(";");
                if (parts.length >= 2) {
                    String prasyarat = parts[0].trim();
                    String matakuliah = parts[1].trim();
                    graph.addPrerequisite(prasyarat, matakuliah);
                }
            }
        }
    }

    public Mahasiswa parseMahasiswa(String filePath) throws IOException {
        String semesterBerikutnya = "";
        MyLinkedList daftarLulus = new MyLinkedList();

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }
                if (line.startsWith("semester_berikutnya=")) {
                    semesterBerikutnya = line.substring("semester_berikutnya=".length()).trim();
                } else if (line.startsWith("lulus=")) {
                    String lulusStr = line.substring("lulus=".length()).trim();
                    if (!lulusStr.isEmpty()) {
                        String[] items = lulusStr.split(",");
                        for (String item : items) {
                            String code = item.trim();
                            if (!code.isEmpty()) {
                                daftarLulus.add(code);
                            }
                        }
                    }
                }
            }
        }

        return new Mahasiswa(semesterBerikutnya, daftarLulus);
    }
}
