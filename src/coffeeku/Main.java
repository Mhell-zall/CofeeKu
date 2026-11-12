package coffeeku;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static Scanner input = new Scanner(System.in);
    static MenuManager manager = new MenuManager();

    public static void main(String[] args) {

        // Data awal makanan
        manager.tambahMenu(new Makanan(
                1, "Croissant", 15000, 10,
                "Keju, Cokelat"));

        manager.tambahMenu(new Makanan(
                2, "Donut", 10000, 15,
                "Cokelat, Almond"));

        // Data awal minuman
        manager.tambahMenu(new Minuman(
                3, "Espresso", 18000, 20,
                "Normal, Less Sugar"));

        manager.tambahMenu(new Minuman(
                4, "Cappuccino", 22000, 15,
                "Normal, Less Sugar, No Sugar"));

        manager.tambahMenu(new Minuman(
                5, "Matcha Latte", 24000, 12,
                "Normal, Less Sugar, No Sugar"));

        int pilihan;

        do {
            System.out.println("\n==============================================");
            System.out.println("                  COFFEEKU");
            System.out.println("       SISTEM MANAJEMEN COFFEE SHOP");
            System.out.println("==============================================");
            System.out.println("1. Kelola Menu");
            System.out.println("2. Transaksi");
            System.out.println("3. Keluar");
            System.out.println("----------------------------------------------");

            pilihan = bacaAngka("Pilih menu: ");

            switch (pilihan) {

                case 1:
                    kelolaMenu();
                    break;

                case 2:
                    transaksi();
                    break;

                case 3:
                    System.out.println("\nTerima kasih telah menggunakan CoffeeKu!");
                    break;

                default:
                    System.out.println("Pilihan tidak tersedia!");
            }

        } while (pilihan != 3);

        input.close();
    }

    // ================= KELOLA MENU =================

    static void kelolaMenu() {

        int pilihan;

        do {
            System.out.println("\n========== KELOLA MENU ==========");
            System.out.println("1. Tampilkan Menu");
            System.out.println("2. Tambah Menu");
            System.out.println("3. Hapus Menu");
            System.out.println("4. Kembali");

            pilihan = bacaAngka("Pilih menu: ");

            switch (pilihan) {

                case 1:
                    manager.tampilkanMenu();
                    break;

                case 2:
                    tambahMenuBaru();
                    break;

                case 3:
                    hapusMenu();
                    break;

                case 4:
                    System.out.println("Kembali ke menu utama.");
                    break;

                default:
                    System.out.println("Pilihan tidak tersedia!");
            }

        } while (pilihan != 4);
    }

    // ================= TAMBAH MENU =================

    static void tambahMenuBaru() {

        System.out.println("\n========== TAMBAH MENU ==========");
        System.out.println("1. Makanan");
        System.out.println("2. Minuman");

        int jenis = bacaAngka("Pilih jenis menu: ");

        if (jenis != 1 && jenis != 2) {
            System.out.println("Jenis menu tidak valid!");
            return;
        }

        int id = manager.buatIdBaru();

        System.out.print("Nama menu: ");
        String nama = input.nextLine().trim();

        if (nama.isEmpty()) {
            System.out.println("Nama menu tidak boleh kosong!");
            return;
        }

        double harga = bacaHarga("Harga: ");
        int stok = bacaAngka("Stok: ");

        if (stok < 0) {
            System.out.println("Stok tidak boleh negatif!");
            return;
        }

        if (jenis == 1) {

            System.out.print("Opsi topping (pisahkan dengan koma): ");
            String topping = input.nextLine().trim();

            manager.tambahMenu(
                    new Makanan(id, nama, harga, stok, topping));

        } else {

            System.out.print("Opsi custom level (pisahkan dengan koma): ");
            String level = input.nextLine().trim();

            manager.tambahMenu(
                    new Minuman(id, nama, harga, stok, level));
        }

        System.out.println("\nMenu berhasil ditambahkan!");
        System.out.println("ID Menu Baru: " + id);
    }

    // ================= HAPUS MENU =================

    static void hapusMenu() {

        manager.tampilkanMenu();

        System.out.println();
        int id = bacaAngka("Masukkan ID menu yang ingin dihapus: ");

        if (manager.hapusMenu(id)) {
            System.out.println("Menu berhasil dihapus!");
        } else {
            System.out.println("Menu tidak ditemukan!");
        }
    }

    // ================= TRANSAKSI =================

    static void transaksi() {

        ArrayList<DetailPesanan> keranjang = new ArrayList<>();

        if (manager.getDaftarMenu().isEmpty()) {
            System.out.println("Belum ada menu untuk transaksi.");
            return;
        }

        System.out.println("\n========== TRANSAKSI COFFEEKU ==========");

        while (true) {

            manager.tampilkanMenu();

            int id = bacaAngka("\nMasukkan ID menu yang dipilih: ");

            MenuItem menu = manager.cariMenu(id);

            if (menu == null) {
                System.out.println("Menu tidak ditemukan!");
                continue;
            }

            System.out.println("Menu dipilih : " + menu.getNama());
            System.out.printf("Harga        : Rp%.0f%n", menu.getHarga());
            System.out.println("Stok tersedia: " + menu.getStok());

            int jumlah = bacaAngka("Jumlah pembelian: ");

            int jumlahDiKeranjang = 0;

            for (DetailPesanan detail : keranjang) {
                if (detail.getMenu() == menu) {
                    jumlahDiKeranjang += detail.getJumlah();
                }
            }

            int stokTersedia = menu.getStok() - jumlahDiKeranjang;

            if (jumlah <= 0 || jumlah > stokTersedia) {
                System.out.println("Jumlah tidak valid atau stok tidak mencukupi!");
                continue;
            }

            System.out.print("Topping / custom level (- jika tidak ada): ");
            String custom = input.nextLine();

            keranjang.add(
                    new DetailPesanan(menu, jumlah, custom));

            System.out.println("Produk berhasil dimasukkan ke keranjang!");

            System.out.print("Tambah produk lain? (y/n): ");
            String lanjut = input.nextLine();

            if (!lanjut.equalsIgnoreCase("y")) {
                break;
            }
        }

        if (keranjang.isEmpty()) {
            System.out.println("Belum ada pesanan.");
            return;
        }

        // Menampilkan rincian transaksi
        double total = 0;

        System.out.println("\n========== RINCIAN PESANAN ==========");

        for (DetailPesanan detail : keranjang) {
            detail.tampilkanDetail();
            total += detail.getSubtotal();
        }

        System.out.println("-------------------------------------");
        System.out.printf("TOTAL PEMBELIAN : Rp%.0f%n", total);

        System.out.print("\nKonfirmasi pesanan? (y/n): ");
        String konfirmasi = input.nextLine();

        if (!konfirmasi.equalsIgnoreCase("y")) {
            System.out.println("Transaksi dibatalkan. Stok tidak berubah.");
            return;
        }

        // Meminta pembayaran
        double bayar;

        do {
            bayar = bacaHarga("Uang pembayaran: ");

            if (bayar < total) {
                System.out.println("Uang pembayaran kurang!");
            }

        } while (bayar < total);

        double kembalian = bayar - total;

        // Mengurangi stok setelah pembayaran
        for (DetailPesanan detail : keranjang) {
            detail.getMenu().kurangiStok(detail.getJumlah());
        }

        System.out.println("\n========== BUKTI TRANSAKSI ==========");

        for (DetailPesanan detail : keranjang) {
            detail.tampilkanDetail();
        }

        System.out.println("-------------------------------------");
        System.out.printf("Total     : Rp%.0f%n", total);
        System.out.printf("Bayar     : Rp%.0f%n", bayar);
        System.out.printf("Kembalian : Rp%.0f%n", kembalian);
        System.out.println("-------------------------------------");
        System.out.println("Transaksi berhasil!");
        System.out.println("Terima kasih telah berbelanja di CoffeeKu.");
    }

    // ================= INPUT VALIDASI =================

    static int bacaAngka(String pesan) {

        while (true) {
            System.out.print(pesan);

            try {
                return Integer.parseInt(input.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka bulat!");
            }
        }
    }

    static double bacaHarga(String pesan) {

        while (true) {
            System.out.print(pesan);

            try {
                double angka = Double.parseDouble(input.nextLine());

                if (angka > 0) {
                    return angka;
                }

                System.out.println("Nilai harus lebih dari nol!");

            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka!");
            }
        }
    }
}
