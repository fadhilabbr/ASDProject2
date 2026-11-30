import datastructure.Graph;
import datastructure.MyLinkedList;
import model.Mahasiswa;
import service.CSVParser;
import service.RecommendationService;
import service.RecommendationService.RecommendationResult;
import util.TablePrinter;

import java.io.File;
import java.io.FilenameFilter;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        String mataKuliahPath = "matakuliah.csv";
        String prasyaratPath  = "prasyarat.csv";

        // Jika file mahasiswa diberikan lewat argumen, langsung pakai
        if (args.length >= 1) {
            String mhsPath = args[0];
            if (args.length >= 3) {
                mataKuliahPath = args[0];
                prasyaratPath  = args[1];
                mhsPath        = args[2];
            }
            jalankan(mataKuliahPath, prasyaratPath, mhsPath);
            return;
        }

        File dir = new File(".");
        File[] txtFiles = dir.listFiles(new FilenameFilter() {
            public boolean accept(File d, String name) {
                return name.toLowerCase().endsWith(".txt");
            }
        });

        if (txtFiles == null || txtFiles.length == 0) {
            System.err.println("Tidak ada file mahasiswa (.txt) di direktori ini.");
            return;
        }

        System.out.println("Pilih file mahasiswa:");
        for (int i = 0; i < txtFiles.length; i++) {
            System.out.printf("  %d. %s%n", i + 1, txtFiles[i].getName());
        }
        System.out.print("Masukkan nomor pilihan: ");

        Scanner sc = new Scanner(System.in);
        int idx;
        try {
            idx = Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            System.err.println("Input tidak valid.");
            return;
        }

        if (idx < 1 || idx > txtFiles.length) {
            System.err.println("Pilihan di luar jangkauan.");
            return;
        }

        jalankan(mataKuliahPath, prasyaratPath, txtFiles[idx - 1].getPath());
    }

    static void jalankan(String mataKuliahPath, String prasyaratPath, String mhsPath) {
        File mkFile  = new File(mataKuliahPath);
        File prFile  = new File(prasyaratPath);
        File mhsFile = new File(mhsPath);

        if (!mkFile.exists() || !prFile.exists() || !mhsFile.exists()) {
            System.err.println("Error: Salah satu berkas input tidak ditemukan!");
            System.err.println("matakuliah.csv : " + (mkFile.exists()  ? "OK" : "TIDAK DITEMUKAN"));
            System.err.println("prasyarat.csv  : " + (prFile.exists()  ? "OK" : "TIDAK DITEMUKAN"));
            System.err.println(mhsPath + "     : " + (mhsFile.exists() ? "OK" : "TIDAK DITEMUKAN"));
            return;
        }

        try {
            CSVParser parser     = new CSVParser();
            MyLinkedList courses = parser.parseMataKuliah(mataKuliahPath);
            Graph graph          = new Graph();
            parser.parsePrasyarat(prasyaratPath, graph);
            Mahasiswa mahasiswa  = parser.parseMahasiswa(mhsPath);

            RecommendationService service = new RecommendationService();
            RecommendationResult result   = service.evaluate(courses, graph, mahasiswa, true);

            TablePrinter.printRecommendations(result);
        } catch (Exception e) {
            System.err.println("Terjadi kesalahan saat mengeksekusi program:");
            e.printStackTrace();
        }
    }
}
