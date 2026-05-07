public class customer extends user {
    private String alamat;
    private String notif;

    public customer(int idUser, String nama, String email, String password, String alamat, String notif) {
        super(idUser, nama, email, password);
        this.alamat = alamat;
        this.notif = notif;
    }
    public void beliBuku(buku bukuBeli) {
        System.out.println("Customer " + nama + " membeli buku dengan judul '" + bukuBeli.getJudul() + "'.");
    }
    public void lihatkeranjang() {
        System.out.println("Customer " + nama + " melihat keranjang belanja.");
    }
}
