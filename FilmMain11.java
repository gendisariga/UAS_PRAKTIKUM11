package UAS_Prak11;

    public class FilmMain11 {

    public static void main(String[] args) {

        // Membuat objek BST
        BinarySearchTreeFilm11 bst =
                new BinarySearchTreeFilm11();

        // Menambahkan data film sesuai soal
        bst.add(new Film11("FL105",
                "Interstellar",
                "Sci-Fi",
                8.6));

        bst.add(new Film11("FL102",
                "Coco",
                "Animation",
                8.4));

        bst.add(new Film11("FL108",
                "Inception",
                "Sci-Fi",
                8.8));

        bst.add(new Film11("FL101",
                "Up",
                "Animation",
                8.3));

        bst.add(new Film11("FL104",
                "Parasite",
                "Thriller",
                8.5));

        bst.add(new Film11("FL107",
                "Spirited Away",
                "Fantasy",
                8.6));

        // Menampilkan traversal InOrder
        System.out.println("Data film in-order:");
        bst.traverseInOrder(bst.root);

        // Menampilkan traversal PreOrder
        System.out.println("\nData film pre-order:");
        bst.traversePreOrder(bst.root);

        // Pencarian film
        System.out.println("\nPencarian FL104: "
                + (bst.find("FL104")
                ? "ditemukan"
                : "tidak ditemukan"));

        System.out.println("Pencarian FL110: "
                + (bst.find("FL110")
                ? "ditemukan"
                : "tidak ditemukan"));

        // Menampilkan jumlah film
        System.out.println("\nJumlah film: "
                + bst.hitungJumlahFilm(bst.root));

        // Menampilkan film dengan rating tertinggi
        Film11 terbaik =
                bst.cariRatingTertinggi(bst.root);

        System.out.println("\nFilm dengan rating tertinggi:");
        System.out.println("Kode Film: "
                + terbaik.kodeFilm);
        System.out.println("Judul: "
                + terbaik.judul);
        System.out.println("Genre: "
                + terbaik.genre);
        System.out.println("Rating: "
                + terbaik.rating);
    }
}