package Task_1;

public class Pemesanan {
   String nama;
   String namaMakanan;
   int jumlah;
   double harga;
   double total;

   public void tampilPemesanan(){
       System.out.println("====Nota Task_1.Pemesanan===");
       System.out.println("Nama Pemesan : "+nama);
       System.out.println("Nama Makanan : "+namaMakanan);
       System.out.println("Jumlah : "+jumlah);
       System.out.println("Harga : "+harga);
       System.out.println("Total : "+total);
   }

   public void hitungTotal(){
       total = harga * jumlah;
   }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getNamaMakanan() {
        return namaMakanan;
    }

    public void setNamaMakanan(String namaMakanan) {
        this.namaMakanan = namaMakanan;
    }

    public int getJumlah() {
        return jumlah;
    }

    public void setJumlah(int jumlah) {
        this.jumlah = jumlah;
    }

    public double getHarga() {
        return harga;
    }

    public void setHarga(double harga) {
        this.harga = harga;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }
}
