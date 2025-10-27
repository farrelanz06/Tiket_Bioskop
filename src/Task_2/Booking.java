package Task_2;

/**
 * Class Booking disini sebagai class untuk melakukan proses booking mulau dari perhitungan biaya, perhitungan pajak, dan sebagainya
 */
public class Booking {
    public static final double TAX_RATE = 0.1;
    Movie movie;
    int tickets;
    int money;

    /**
     * Konstruktor untuk membuat pesanan
     * @param movie objek movie yang dipesan
     * @param tickets jumlah tiket yang dibeli
     * @param money uang yang kita bayarkan
     */
    Booking(Movie movie, int tickets, int money){
        this.movie = movie;
        this.tickets = tickets;
        this.money = money;
    }

    /**
     * menghitung total pembayaran termasuk pajak
     * @param selectedMovie film yang dipilih
     * @param tickets jumlah tiket yang dipesan
     * @param tax nilai pajak
     * @return total harga tiket ditambah pajak
     */
    static double calculateTotalCost(Movie selectedMovie, int tickets, double tax) {
        double subtotal = selectedMovie.getPrice() * tickets;
        double discount = 0;

        if(tickets > 5){
            discount = subtotal * 0.5;
            System.out.println("You got a 50% discount! Rp" + discount);
        }
        return subtotal - discount + (subtotal * tax);
    }

    /**
     * Melakukan proses pemesanan tiket dan menampilkan hasil transaksi
     * Memeriksa ketersediaan kursi dan kecukupan uang pelanggan
     */
    public void bookTicket(){
        double total = (movie.getPrice() * tickets) + (movie.getPrice() * tickets * TAX_RATE);

        if(movie.getSeatAvailable() >= tickets) {
            if (money >= total) {
                movie.setSeatAvailable(movie.getSeatAvailable() - tickets);
                System.out.println("Ticket booked!");
                System.out.println("Movie: " + movie.getTitle());
                System.out.println("Tickets bought: " + tickets);
                System.out.println("Total payment (with 10% tax): " + total);
                System.out.println("Remaining seats: " + movie.getSeatAvailable());
                if (money > total) {
                    System.out.println("Change: " + (money - total));
                }
            } else {
                System.out.println("Not enough money!");
            }
        }
        else{
            System.out.println("No seats available!");
        }

    }

}
