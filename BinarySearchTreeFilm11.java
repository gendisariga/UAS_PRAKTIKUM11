package UAS_Prak11;
// Class Binary Search Tree
public class BinarySearchTreeFilm11 {

    NodeFilm11 root;

    // Constructor
    public BinarySearchTreeFilm11() {
        root = null;
    }

    // Mengecek apakah tree kosong
    public boolean isEmpty() {
        return root == null;
    }

    // Menambahkan data film ke BST
    public void add(Film11 data) {

        NodeFilm11 newNode = new NodeFilm11(data);

        // Jika tree kosong
        if (isEmpty()) {
            root = newNode;
            return;
        }

        NodeFilm11 current = root;

        while (true) {

            // Jika kode film lebih kecil masuk ke kiri
            if (data.kodeFilm.compareTo(current.data.kodeFilm) < 0) {

                if (current.left == null) {
                    current.left = newNode;
                    break;
                }

                current = current.left;
            }

            // Jika kode film lebih besar masuk ke kanan
            else {

                if (current.right == null) {
                    current.right = newNode;
                    break;
                }

                current = current.right;
            }
        }
    }

    // Mencari kode film
    public boolean find(String kodeFilm) {

        NodeFilm11 current = root;

        while (current != null) {

            int hasil = kodeFilm.compareTo(current.data.kodeFilm);

            if (hasil == 0) {
                return true;
            }

            else if (hasil < 0) {
                current = current.left;
            }

            else {
                current = current.right;
            }
        }

        return false;
    }

    // Traversal InOrder (Kiri - Root - Kanan)
    public void traverseInOrder(NodeFilm11 node) {

        if (node != null) {

            traverseInOrder(node.left);

            System.out.println(
                    node.data.kodeFilm + " - " +
                    node.data.judul);

            traverseInOrder(node.right);
        }
    }

    // Traversal PreOrder (Root - Kiri - Kanan)
    public void traversePreOrder(NodeFilm11 node) {

        if (node != null) {

            System.out.println(
                    node.data.kodeFilm + " - " +
                    node.data.judul);

            traversePreOrder(node.left);

            traversePreOrder(node.right);
        }
    }

    // Menghitung jumlah seluruh node
    public int hitungJumlahFilm(NodeFilm11 node) {

        if (node == null) {
            return 0;
        }

        return 1
                + hitungJumlahFilm(node.left)
                + hitungJumlahFilm(node.right);
    }

    // Mencari film dengan rating tertinggi
    public Film11 cariRatingTertinggi(NodeFilm11 node) {

        if (node == null) {
            return null;
        }

        Film11 tertinggi = node.data;

        Film11 kiri = cariRatingTertinggi(node.left);
        Film11 kanan = cariRatingTertinggi(node.right);

        if (kiri != null && kiri.rating > tertinggi.rating) {
            tertinggi = kiri;
        }

        if (kanan != null && kanan.rating > tertinggi.rating) {
            tertinggi = kanan;
        }

        return tertinggi;
    }
}