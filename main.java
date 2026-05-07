import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Admin admin =
                new Admin("admin", "123");

        Customer customer =
                new Customer("user", "123");

        TokoBuku toko = new TokoBuku();

        int pilihan;

        do {

            System.out.println("\n=== TOKO BUKU ONLINE ===");
            System.out.println("1. Login Admin");
            System.out.println("2. Login Customer");
            System.out.println("3. Keluar");

            System.out.print("Pilih : ");
            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {

                case 1:

                    System.out.print("Username : ");
                    String userAdmin =
                            input.nextLine();

                    System.out.print("Password : ");
                    String passAdmin =
                            input.nextLine();

                    if (admin.login(
                            userAdmin, passAdmin)) {

                        System.out.println(
                                "Login Admin Berhasil!");

                        toko.menuAdmin();

                    } else {

                        System.out.println(
                                "Login gagal!");
                    }

                    break;

                case 2:

                    System.out.print("Username : ");
                    String userCustomer =
                            input.nextLine();

                    System.out.print("Password : ");
                    String passCustomer =
                            input.nextLine();

                    if (customer.login(
                            userCustomer,
                            passCustomer)) {

                        System.out.println(
                                "Login Customer Berhasil!");

                        toko.menuCustomer();

                    } else {

                        System.out.println(
                                "Login gagal!");
                    }

                    break;

                case 3:

                    System.out.println(
                            "Program selesai!");
                    break;

                default:

                    System.out.println(
                            "Pilihan salah!");
            }

        } while (pilihan != 3);
    }
}