package datastructure;

/**
 * Struktur data Single Linked List mandiri tanpa menggunakan Java Collection.
 * Mengelola elemen dengan tipe Object.
 */
public class MyLinkedList {
    private Node head;
    private Node tail;
    private int size;

    public MyLinkedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    /**
     * Menambahkan elemen baru ke akhir list.
     */
    public void add(Object data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }

    /**
     * Mengambil data pada indeks tertentu.
     */
    public Object get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Indeks di luar batas: " + index + ", Ukuran: " + size);
        }
        Node current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current.data;
    }

    /**
     * Memeriksa apakah data tertentu terdapat di dalam list.
     */
    public boolean contains(Object data) {
        Node current = head;
        while (current != null) {
            if (data == null) {
                if (current.data == null) {
                    return true;
                }
            } else if (data.equals(current.data)) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    /**
     * Mengembalikan jumlah elemen dalam list.
     */
    public int size() {
        return size;
    }

    /**
     * Memeriksa apakah list kosong.
     */
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * Mendapatkan simpul kepala (head) untuk traversal langsung.
     */
    public Node getHead() {
        return head;
    }

    /**
     * Mengosongkan list.
     */
    public void clear() {
        head = null;
        tail = null;
        size = 0;
    }
}
