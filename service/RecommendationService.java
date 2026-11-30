package service;

import datastructure.Graph;
import datastructure.MyLinkedList;
import datastructure.Node;
import model.Mahasiswa;
import model.MataKuliah;

public class RecommendationService {
    public static class UnmetCourse {
        public MataKuliah mataKuliah;
        public MyLinkedList unmetPrereqs;

        public UnmetCourse(MataKuliah mataKuliah, MyLinkedList unmetPrereqs) {
            this.mataKuliah = mataKuliah;
            this.unmetPrereqs = unmetPrereqs;
        }
    }

    public static class RecommendationResult {
        public MyLinkedList bisaDiambil;
        public MyLinkedList belumBisaDiambil; 

        public RecommendationResult() {
            this.bisaDiambil = new MyLinkedList();
            this.belumBisaDiambil = new MyLinkedList();
        }
    }

    public MataKuliah findCourseByCode(MyLinkedList allCourses, String kode) {
        Node curr = allCourses.getHead();
        while (curr != null) {
            MataKuliah mk = (MataKuliah) curr.data;
            if (mk.getKode().equalsIgnoreCase(kode)) {
                return mk;
            }
            curr = curr.next;
        }
        return null;
    }

    public int getMaxPassedSemester(MyLinkedList allCourses, Mahasiswa mahasiswa) {
        int maxSem = 0;
        Node curr = mahasiswa.getDaftarLulus().getHead();
        while (curr != null) {
            String kode = (String) curr.data;
            MataKuliah mk = findCourseByCode(allCourses, kode);
            if (mk != null && mk.getSemester() > maxSem) {
                maxSem = mk.getSemester();
            }
            curr = curr.next;
        }
        return maxSem;
    }

    public RecommendationResult evaluate(MyLinkedList allCourses, Graph graph, Mahasiswa mahasiswa, boolean limitMaxSemester) {
        RecommendationResult result = new RecommendationResult();
        int maxPassedSem = getMaxPassedSemester(allCourses, mahasiswa);
        int maxAllowedSem = (maxPassedSem == 0) ? 2 : (maxPassedSem + 3);

        Node curr = allCourses.getHead();
        while (curr != null) {
            MataKuliah mk = (MataKuliah) curr.data;

            if (!mahasiswa.hasPassed(mk.getKode())) {
                if (mk.isOfferedIn(mahasiswa.getSemesterBerikutnya())) {
                    if (!limitMaxSemester || mk.getSemester() <= maxAllowedSem) {
                        MyLinkedList allPrereqs = graph.getAllPrerequisites(mk.getKode());

                        MyLinkedList unmet = new MyLinkedList();
                        Node pCurr = allPrereqs.getHead();
                        while (pCurr != null) {
                            String prereqKode = (String) pCurr.data;
                            if (!mahasiswa.hasPassed(prereqKode)) {
                                unmet.add(prereqKode);
                            }
                            pCurr = pCurr.next;
                        }

                        if (unmet.isEmpty()) {
                            result.bisaDiambil.add(mk);
                        } else {
                            result.belumBisaDiambil.add(new UnmetCourse(mk, unmet));
                        }
                    }
                }
            }

            curr = curr.next;
        }

        return result;
    }
}
