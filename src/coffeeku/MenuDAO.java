package coffeeku;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class MenuDAO {

    // Menambahkan menu ke database khususnya tabel menu
    public boolean tambahMenu(MenuItem menu) {

        String sql = "INSERT INTO menu "
                + "(id, nama, jenis, harga, stok, informasi_tambahan) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = Koneksi.getKoneksi();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, menu.getId());
            ps.setString(2, menu.getNama());
            ps.setString(3, menu.getJenis());
            ps.setDouble(4, menu.getHarga());
            ps.setInt(5, menu.getStok());
            ps.setString(6, menu.getInformasiTambahan());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Gagal menambahkan menu: " + e.getMessage());
            return false;
        }
    }

    // Mengambil seluruh data menu dari database
    public ArrayList<MenuItem> getSemuaMenu() {

        ArrayList<MenuItem> daftarMenu = new ArrayList<>();

        String sql = "SELECT * FROM menu";

        try (Connection conn = Koneksi.getKoneksi();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {

                int id = rs.getInt("id");
                String nama = rs.getString("nama");
                String jenis = rs.getString("jenis");
                double harga = rs.getDouble("harga");
                int stok = rs.getInt("stok");
                String info = rs.getString("informasi_tambahan");

                MenuItem menu;

                if (jenis.equalsIgnoreCase("Makanan")) {
                    menu = new Makanan(id, nama, harga, stok, info);
                } else {
                    menu = new Minuman(id, nama, harga, stok, info);
                }

                daftarMenu.add(menu);
            }

        } catch (SQLException e) {
            System.out.println("Gagal mengambil data menu: " + e.getMessage());
        }

        return daftarMenu;
    }

        // Mengubah data menu atau memperbarui informasi menu
    public boolean editMenu(MenuItem menu) {

        String sql = "UPDATE menu SET nama=?, jenis=?, harga=?, "
                + "stok=?, informasi_tambahan=? WHERE id=?";

        try (Connection conn = Koneksi.getKoneksi();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, menu.getNama());
            ps.setString(2, menu.getJenis());
            ps.setDouble(3, menu.getHarga());
            ps.setInt(4, menu.getStok());
            ps.setString(5, menu.getInformasiTambahan());
            ps.setInt(6, menu.getId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Gagal mengubah menu: " + e.getMessage());
            return false;
        }
    }

    // Menghapus menu
    public boolean hapusMenu(int id) {

        String sql = "DELETE FROM menu WHERE id=?";

        try (Connection conn = Koneksi.getKoneksi();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Gagal menghapus menu: " + e.getMessage());
            return false;
        }
    }
}
