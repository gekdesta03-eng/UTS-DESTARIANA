public class admin extends user {
    public admin(int idUser, String nama, String email, String password) {
        super(idUser, nama, email, password);
    }

    public void tambahBuku(buku bukuBaru) {
        System.out.println("Buku dengan judul '" + bukuBaru.getJudul() + "' berhasil ditambahkan.");
    }

    public void hapusBuku(buku bukuHapus) {
        System.out.println("Buku dengan judul '" + bukuHapus.getJudul() + "' berhasil dihapus.");
    }

    public void updateStok(buku bukuUpdate, int stokBaru) {
        System.out.println("Stok buku dengan judul '" + bukuUpdate.getJudul() + "' berhasil diperbarui menjadi " + stokBaru + ".");
    }
        
}
