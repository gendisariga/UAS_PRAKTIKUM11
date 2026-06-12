package UAS_Prak11;
// Class untuk menyimpan data film
public class Film11 {
    String kodeFilm;
    String judul;
    String genre;
    double rating;

    // Constructor
    public Film11(String kodeFilm, String judul, String genre, double rating) {
        this.kodeFilm = kodeFilm;
        this.judul = judul;
        this.genre = genre;
        this.rating = rating;
    }

    // Menampilkan seluruh informasi film
    public void tampilInformasi() {
        System.out.println("Kode Film: " + kodeFilm);
        System.out.println("Judul: " + judul);
        System.out.println("Genre: " + genre);
        System.out.println("Rating: " + rating);
    }
}
    

