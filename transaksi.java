public class transaksi {

    private String namaPembeli;
    private String judulBuku;
    private int jumlah;
    private double total;

    public transaksi(String namaPembeli,
                      String judulBuku,
                      int jumlah,
                      double total) {

        this.namaPembeli = namaPembeli;
        this.judulBuku = judulBuku;
        this.jumlah = jumlah;
        this.total = total;
    }

    public void cetakStruk() {

        System.out.println("\n===== STRUK PEMBELIAN =====");
        System.out.println("Pembeli     : " + namaPembeli);
        System.out.println("Buku        : " + judulBuku);
        System.out.println("Jumlah      : " + jumlah);
        System.out.println("Total Bayar : Rp" + total);
        System.out.println("===========================\n");
    }
}