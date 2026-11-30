package datastructure;

public class Graph {

    public static class GraphNode {
        public String kode;
        public MyLinkedList prasyaratList; 
        public MyLinkedList lanjutanList;

        public GraphNode(String kode) {
            this.kode = kode;
            this.prasyaratList = new MyLinkedList();
            this.lanjutanList = new MyLinkedList();
        }
    }

    private MyLinkedList vertices;

    public Graph() {
        this.vertices = new MyLinkedList();
    }

    public GraphNode findVertex(String kode) {
        Node curr = vertices.getHead();
        while (curr != null) {
            GraphNode gNode = (GraphNode) curr.data;
            if (gNode.kode.equalsIgnoreCase(kode)) {
                return gNode;
            }
            curr = curr.next;
        }
        return null;
    }

    public GraphNode addVertex(String kode) {
        GraphNode existing = findVertex(kode);
        if (existing != null) {
            return existing;
        }
        GraphNode newNode = new GraphNode(kode);
        vertices.add(newNode);
        return newNode;
    }

    public void addPrerequisite(String prasyaratKode, String mataKuliahKode) {
        GraphNode pNode = addVertex(prasyaratKode);
        GraphNode mNode = addVertex(mataKuliahKode);

        if (!pNode.lanjutanList.contains(mataKuliahKode)) {
            pNode.lanjutanList.add(mataKuliahKode);
        }
        if (!mNode.prasyaratList.contains(prasyaratKode)) {
            mNode.prasyaratList.add(prasyaratKode);
        }
    }

    public MyLinkedList getDirectPrerequisites(String kode) {
        GraphNode node = findVertex(kode);
        if (node == null) {
            return new MyLinkedList();
        }
        return node.prasyaratList;
    }

    public MyLinkedList getAllPrerequisites(String kode) {
        MyLinkedList allPrereqs = new MyLinkedList();
        collectPrerequisitesRecursive(kode, allPrereqs);

        return sortTopologically(allPrereqs);
    }

    private void collectPrerequisitesRecursive(String currentKode, MyLinkedList result) {
        GraphNode node = findVertex(currentKode);
        if (node == null) {
            return;
        }

        Node curr = node.prasyaratList.getHead();
        while (curr != null) {
            String prereq = (String) curr.data;
            if (!result.contains(prereq)) {
                result.add(prereq);
                collectPrerequisitesRecursive(prereq, result);
            }
            curr = curr.next;
        }
    }

    private MyLinkedList sortTopologically(MyLinkedList list) {
        if (list.size() <= 1) {
            return list;
        }

        MyLinkedList sorted = new MyLinkedList();
        MyLinkedList visited = new MyLinkedList();

        Node curr = list.getHead();
        while (curr != null) {
            String item = (String) curr.data;
            dfsTopo(item, list, visited, sorted);
            curr = curr.next;
        }

        return sorted;
    }

    private void dfsTopo(String item, MyLinkedList allowedItems, MyLinkedList visited, MyLinkedList sorted) {
        if (visited.contains(item)) {
            return;
        }
        visited.add(item);

        GraphNode node = findVertex(item);
        if (node != null) {
            Node pCurr = node.prasyaratList.getHead();
            while (pCurr != null) {
                String prereq = (String) pCurr.data;
                if (allowedItems.contains(prereq) && !visited.contains(prereq)) {
                    dfsTopo(prereq, allowedItems, visited, sorted);
                }
                pCurr = pCurr.next;
            }
        }

        sorted.add(item);
    }
}
