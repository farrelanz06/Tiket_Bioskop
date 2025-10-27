package Task_2;

/**
 * Class Movie disini sebagai class yang menyimpan beberapa variable yang berhubungan dengan Movie/Film
 * seperti variable title,genre, harga tiket, dll.
 */
public class Movie {
    private String title;
    private String genre;
    private int price;
    private int seatAvailable;
    private String seatNumber;
    private String timePlaying;

    /**
     * Konstruktor untuk membuat objek secara langsung di MainApp
     * @param title judul film
     * @param genre genre film
     * @param price harga tiket film
     * @param seatNumber nomor kursi
     * @param seatAvailable jumlah kursi yang tersedia
     * @param timePlaying waktu penayangan film
     */
    Movie(String title, String genre, int price, String seatNumber, int seatAvailable, String timePlaying){
        this.setTitle(title);
        this.setGenre(genre);
        this.setPrice(price);
        this.setSeatNumber(seatNumber);
        this.setSeatAvailable(seatAvailable);
        this.setTimePlaying(timePlaying);
    }

    /**
     * Menampilkan semua detail film yang telah dipesan
     */
    public void printMovieDetails(){
        System.out.println("Title: " + getTitle());
        System.out.println("Genre: " + getGenre());
        System.out.println("Price: " + getPrice());
        System.out.println("Seat number: " + getSeatNumber());
        System.out.println("Available seats: " + getSeatAvailable());
        System.out.println("Time playing: " + getTimePlaying());
    }

    //Getter dan Setter
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public int getSeatAvailable() {
        return seatAvailable;
    }

    public void setSeatAvailable(int seatAvailable) {
        this.seatAvailable = seatAvailable;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public void setSeatNumber(String seatNumber) {
        this.seatNumber = seatNumber;
    }

    public String getTimePlaying() {
        return timePlaying;
    }

    public void setTimePlaying(String timePlaying) {
        this.timePlaying = timePlaying;
    }
}
