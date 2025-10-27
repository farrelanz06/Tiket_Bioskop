package Task_1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        while(true){
            Pemesanan nota = new Pemesanan();
            System.out.print("Masukkan nama : ");
            nota.setNama(input.nextLine());

            System.out.println("\n===MENU MAKANAN===");
            System.out.println("1. Tahu Telor | Rp15.000\n2. Mie Ayam | Rp12.000\n3. Nasi Goreng | Rp10.000\n4. Ketoprak | Rp20.000\n5. Mie Gacoan | Rp11.000");
            System.out.println("==========================");
            System.out.print("Pilih makanan : ");

            int pilihan = input.nextInt();

            switch (pilihan){
                case 1:
                    nota.setNamaMakanan("Tahu Telor");
                    nota.setHarga(15000);
                    break;
                case 2:
                    nota.setNamaMakanan("Mie Ayam");
                    nota.setHarga(12000);
                    break;
                case 3:
                    nota.setNamaMakanan("Nasi Goreng");
                    nota.setHarga(10000);
                    break;
                case 4:
                    nota.setNamaMakanan("Ketoprak");
                    nota.setHarga(20000);
                    break;
                case 5:
                    nota.setNamaMakanan("Mie Gacoan");
                    nota.setHarga(11000);
                    break;
                default:
                    System.out.println("Pilihan tidak tersedia");

            }
            System.out.print("Jumlah : ");
            nota.setJumlah(input.nextInt());
            nota.hitungTotal();
            nota.tampilPemesanan();

            System.out.print("Ingin Pesan Lagi? (y/t) : ");
            String pilihan2 = input.next();
            input.nextLine();

            if(pilihan2.equalsIgnoreCase("t")){
                break;
            }
        }
    }
}