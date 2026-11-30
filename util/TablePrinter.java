package util;

import datastructure.Node;
import model.MataKuliah;
import service.RecommendationService.RecommendationResult;
import service.RecommendationService.UnmetCourse;

public class TablePrinter {
    public static void printRecommendations(RecommendationResult result) {
        System.out.println("Daftar MK yang bisa diambil:");
        if (result.bisaDiambil.isEmpty()) {
            System.out.println("(Tidak ada mata kuliah yang dapat diambil)");
        } else {
            Node curr = result.bisaDiambil.getHead();
            int counter = 1;
            while (curr != null) {
                MataKuliah mk = (MataKuliah) curr.data;
                System.out.printf("%d. %-6s %-30s %d SKS%n", counter, mk.getKode(), mk.getNama(), mk.getSks());
                counter++;
                curr = curr.next;
            }
        }

        System.out.println();
        System.out.println("Daftar MK yang belum bisa diambil semester depan:");
        if (result.belumBisaDiambil.isEmpty()) {
            System.out.println("(Tidak ada)");
        } else {
            Node curr = result.belumBisaDiambil.getHead();
            while (curr != null) {
                UnmetCourse unmet = (UnmetCourse) curr.data;
                StringBuilder sb = new StringBuilder();
                sb.append(unmet.mataKuliah.getKode()).append(": belum lulus ");

                Node pCurr = unmet.unmetPrereqs.getHead();
                boolean first = true;
                while (pCurr != null) {
                    if (!first) {
                        sb.append(", ");
                    }
                    sb.append((String) pCurr.data);
                    first = false;
                    pCurr = pCurr.next;
                }
                System.out.println(sb.toString());
                curr = curr.next;
            }
        }
    }
}
