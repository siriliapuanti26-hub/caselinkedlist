public class BrowserHistory {
    class Node {
        String halaman;
        Node prev, next;

        Node(String halaman) {
            this.halaman = halaman;
        }
    }

    Node head, tail, current;

    void visit(String halaman) {
        Node baru = new Node(halaman);
        if (current == null) {
            head = tail = baru;
        } else {
            // Putus jalur riwayat setelah halaman aktif
            current.next = baru;
            baru.prev = current;
            tail = baru;
        }
        current = baru;
        System.out.println("Membuka: " + halaman);
    }

    void back() {
        if (current != null && current.prev != null) {
            current = current.prev;
            System.out.println("Back: " + current.halaman);
        } else {
            System.out.println("Tidak ada halaman sebelumnya.");
        }
    }

    void forward() {
        if (current != null && current.next != null) {
            current = current.next;
            System.out.println("Forward: " + current.halaman);
        } else {
            System.out.println("Tidak ada halaman berikutnya.");
        }
    }

    void tampilkan() {
        if (current != null) {
            System.out.println("Halaman saat ini: " + current.halaman);
        } else {
            System.out.println("Riwayat masih kosong.");
        }
    }

    public static void main(String[] args) {
        // S1: skenario utama
        System.out.println("=== S1 ===");
        BrowserHistory s1 = new BrowserHistory();
        s1.visit("Google");
        s1.visit("YouTube");
        s1.visit("Instagram");
        s1.visit("Facebook");
        s1.back();
        s1.back();
        s1.visit("TikTok");
        s1.tampilkan();

        // S4: forward ditolak di halaman terakhir (lanjutan S1)
        System.out.println("\n=== S4 ===");
        s1.forward();

        // S2: mundur lalu maju
        System.out.println("\n=== S2 ===");
        BrowserHistory s2 = new BrowserHistory();
        s2.visit("Google");
        s2.visit("YouTube");
        s2.back();
        s2.forward();

        // S3: back ditolak di halaman pertama
        System.out.println("\n=== S3 ===");
        BrowserHistory s3 = new BrowserHistory();
        s3.visit("Google");
        s3.back();

        // S5: riwayat kosong
        System.out.println("\n=== S5 ===");
        BrowserHistory s5 = new BrowserHistory();
        s5.tampilkan();
    }
}



