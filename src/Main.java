import datastructure.Graph;
import datastructure.MyLinkedList;
import model.Mahasiswa;
import service.CSVParser;
import service.RecommendationService;
import service.RecommendationService.RecommendationResult;
import util.TablePrinter;

import java.io.File;

public class Main {

    public static void main(String[] args) {
        String mataKuliahPath = "matakuliah.csv";
        String prasyaratPath = "prasyarat.csv";
        String mhsPath = "mhs_02.txt";

        if (args.length == 1) {
            mhsPath = args[0];
        } else if (args.length >= 3) {
            mataKuliahPath = args[0];
            prasyaratPath = args[1];
            mhsPath = args[2];
        }

        File mkFile = new File(mataKuliahPath);
        File prFile = new File(prasyaratPath);
        File mhsFile = new File(mhsPath);

        if (!mkFile.exists() || !prFile.exists() || !mhsFile.exists()) {
            System.err.println("Error: Salah satu berkas input tidak ditemukan!");
            System.err.println("matakuliah.csv: " + (mkFile.exists() ? "OK" : "TIDAK DITEMUKAN"));
            System.err.println("prasyarat.csv : " + (prFile.exists() ? "OK" : "TIDAK DITEMUKAN"));
            System.err.println(mhsPath + " : " + (mhsFile.exists() ? "OK" : "TIDAK DITEMUKAN"));
            return;
        }

        try {
            CSVParser parser = new CSVParser();
            MyLinkedList allCourses = parser.parseMataKuliah(mataKuliahPath);
            Graph graph = new Graph();
            parser.parsePrasyarat(prasyaratPath, graph);
            Mahasiswa mahasiswa = parser.parseMahasiswa(mhsPath);

            RecommendationService service = new RecommendationService();
            RecommendationResult result = service.evaluate(allCourses, graph, mahasiswa, true);

            TablePrinter.printRecommendations(result);

        } catch (Exception e) {
            System.err.println("Terjadi kesalahan saat mengeksekusi program:");
            e.printStackTrace();
        }
    }
}
