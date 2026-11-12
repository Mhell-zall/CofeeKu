package coffeeku;

import java.util.ArrayList;

public class MenuManager {

    private ArrayList<MenuItem> daftarMenu = new ArrayList<>();

    // Menambahkan menu
    public void tambahMenu(MenuItem menu) {
        daftarMenu.add(menu);
    }

    // Membuat ID otomatis
    public int buatIdBaru() {
        int idTerbesar = 0;

        for (MenuItem menu : daftarMenu) {
            if (menu.getId() > idTerbesar) {
                idTerbesar = menu.getId();
            }
        }

        return idTerbesar + 1;
    }

    // Menampilkan daftar menu
    public void tampilkanMenu() {

        System.out.println("\n================ DAFTAR MENU COFFEEKU ================");

        if (daftarMenu.isEmpty()) {
            System.out.println("Belum ada menu tersedia.");
            return;
        }

        System.out.printf("%-5s %-20s %-12s %-13s %-6s%n",
                "ID", "Nama", "Jenis", "Harga", "Stok");

        System.out.println("-------------------------------------------------------");

        for (MenuItem menu : daftarMenu) {

            System.out.printf("%-5d %-20s %-12s Rp%-10.0f %-6d%n",
                    menu.getId(),
                    menu.getNama(),
                    menu.getJenis(),
                    menu.getHarga(),
                    menu.getStok());

            System.out.println("      Opsi: " + menu.getInformasiTambahan());
        }
    }

    // Mencari menu berdasarkan ID
    public MenuItem cariMenu(int id) {

        for (MenuItem menu : daftarMenu) {
            if (menu.getId() == id) {
                return menu;
            }
        }

        return null;
    }

    // Menghapus menu
    public boolean hapusMenu(int id) {

        MenuItem menu = cariMenu(id);

        if (menu != null) {
            daftarMenu.remove(menu);
            return true;
        }

        return false;
    }

    // Mengakses seluruh data menu
    public ArrayList<MenuItem> getDaftarMenu() {
        return daftarMenu;
    }
}
