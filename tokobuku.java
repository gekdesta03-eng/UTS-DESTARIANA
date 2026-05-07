import java.util.ArrayList;
import java.util.Scanner;

public class tokobuku {

    ArrayList<Buku> daftarBuku = new ArrayList<>();

    Scanner input = new Scanner(System.in);

    public void tambahBuku() {

        System.out.print("ID Buku     : ");
        int id = input.nextInt();
        input.nextLine();

        System.out.print("Judul       : ");
        String judul = input.nextLine();

        System.out.print("Penulis     : ");
        String penulis = input.nextLine();

        System.out.print("Harga       : ");
        double harga = input.nextDouble();

        System.out.print("Stok        : ");
        int stok = input.nextInt();

        Buku buku = new Buku(id, judul,
                             penulis, harga, stok);

        daftarBuku.add(buku);

        System.out.println("Buku berhasil ditambahkan!");
    }

    public void tampilBuku() {

        if (daftarBuku.isEmpty()) {

            System.out.println("Data kosong!");
            return;
        }

        for (Buku buku : daftarBuku) {

            buku.tampilBuku();
        }
    }

    public void updateBuku() {

        System.out.print("Masukkan ID Buku : ");
        int id = input.nextInt();
        input.nextLine();

        for (Buku buku : daftarBuku) {

            if (buku.getId() == id) {

                System.out.print("Judul Baru : ");
                String judul = input.nextLine();

                System.out.print("Penulis Baru : ");
                String penulis = input.nextLine();

                System.out.print("Harga Baru : ");
                double harga = input.nextDouble();

                System.out.print("Stok Baru : ");
                int stok = input.nextInt();

                buku.setJudul(judul);
                buku.setPenulis(penulis);
                buku.setHarga(harga);
                buku.setStok(stok);

                System.out.println("Data berhasil diupdate!");
                return;
            }
        }

        System.out.println("ID tidak ditemukan!");
    }

    public void hapusBuku() {

        System.out.print("Masukkan ID Buku : ");
        int id = input.nextInt();

        for (Buku buku : daftarBuku) {

            if (buku.getId() == id) {

                daftarBuku.remove(buku);

                System.out.println("Data berhasil dihapus!");
                return;
            }
        }

        System.out.println("ID tidak ditemukan!");
    }

    public void beliBuku() {

        tampilBuku();

        System.out.print("Masukkan ID Buku : ");
        int id = input.nextInt();

        System.out.print("Jumlah beli : ");
        int jumlah = input.nextInt();

        for (Buku buku : daftarBuku) {

            if (buku.getId() == id) {

                if (jumlah > buku.getStok()) {

                    System.out.println("Stok tidak cukup!");
                    return;
                }

                double total =
                        buku.getHarga() * jumlah;

                buku.setStok(
                        buku.getStok() - jumlah);

                input.nextLine();

                System.out.print("Nama Pembeli : ");
                String nama = input.nextLine();

                Transaksi transaksi =
                        new Transaksi(
                                nama,
                                buku.getJudul(),
                                jumlah,
                                total
                        );

                transaksi.cetakStruk();

                return;
            }
        }

        System.out.println("Buku tidak ditemukan!");
    }

    public void menuAdmin() {

        int pilih;

        do {

            System.out.println("\n=== MENU ADMIN ===");
            System.out.println("1. Tambah Buku");
            System.out.println("2. Tampil Buku");
            System.out.println("3. Update Buku");
            System.out.println("4. Hapus Buku");
            System.out.println("5. Logout");

            System.out.print("Pilih : ");
            pilih = input.nextInt();

            switch (pilih) {

                case 1:
                    tambahBuku();
                    break;

                case 2:
                    tampilBuku();
                    break;

                case 3:
                    updateBuku();
                    break;

                case 4:
                    hapusBuku();
                    break;

                case 5:
                    System.out.println("Logout...");
                    break;

                default:
                    System.out.println("Menu salah!");
            }

        } while (pilih != 5);
    }

    public void menuCustomer() {

        int pilih;

        do {

            System.out.println("\n=== MENU CUSTOMER ===");
            System.out.println("1. Lihat Buku");
            System.out.println("2. Beli Buku");
            System.out.println("3. Logout");

            System.out.print("Pilih : ");
            pilih = input.nextInt();

            switch (pilih) {

                case 1:
                    tampilBuku();
                    break;

                case 2:
                    beliBuku();
                    break;

                case 3:
                    System.out.println("Logout...");
                    break;

                default:
                    System.out.println("Menu salah!");
            }

        } while (pilih != 3);
    }
}