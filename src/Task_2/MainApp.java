package Task_2;

import java.util.Scanner;

/**
 * Kelas MainApp berfungsi sebagai main program
 * Program ini menampilkan daftar film, menerima input pengguna
 * dan memproses transaksi menggunakan kelas Movie dan Booking
 */
public class MainApp {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        //menginisialisasi konstruktor film pada tiap objek film yang dibuat
        Movie movie = new Movie("Avengers: Infinity War", "Action", 50000, "A1-A10", 10, "20.00 WIB");
        Movie movie1 = new Movie("Interstellar", "Sci-fi", 45000, "B1-B10", 5, "18.00 WIB");
        Movie movie2 = new Movie("Fast & Furious", "Action", 30000, "C1-C10", 15, "19.30 WIB");

        System.out.println("====MOVIE LIST====");
        System.out.println("1. " + movie.getTitle() + " (" + movie.getTimePlaying() + ")" + " |" + " Rp" + movie.getPrice());
        System.out.println("2. " + movie1.getTitle() + " (" + movie1.getTimePlaying() + ")" + " |" + " Rp" + movie1.getPrice());
        System.out.println("2. " + movie2.getTitle() + " (" + movie2.getTimePlaying() + ")" + " |" + " Rp" + movie2.getPrice());
        System.out.println("Choose movie : ");
        int choice = input.nextInt();

        Movie selectedMovie = null;

        //Switch case untuk pilihan film yang telah dipilih sebelumnya
        switch (choice){
            case 1:
                selectedMovie = movie;
                break;
            case 2:
                selectedMovie = movie1;
                break;
            case 3:
                selectedMovie = movie2;
                break;
            default:
                System.out.println("Invalid movie!");
                input.close();
                return;
        }
        selectedMovie.printMovieDetails();

        System.out.println("\n====BOOKING====");

        System.out.println("Enter number of tickets : ");
        int t = input.nextInt();

        //menghitung total biaya
        double total = Booking.calculateTotalCost(selectedMovie, t, selectedMovie.getPrice() * t * 0.1);

        System.out.println("\nTicket Price Total: Rp" + (selectedMovie.getPrice() * t));
        System.out.println("Tax (10%): Rp" + selectedMovie.getPrice() * t * 0.1);
        System.out.println("Total to Pay: Rp" + total);

        System.out.println("Enter your money : ");
        int money = input.nextInt();

        Booking booking = new Booking(selectedMovie, t, money);
        booking.bookTicket();
        input.close();

    }

}