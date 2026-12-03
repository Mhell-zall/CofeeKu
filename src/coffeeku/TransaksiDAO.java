package coffeeku;

import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.ArrayList;

public class TransaksiDAO {

    public static class RiwayatTransaksi {
        public int id;
        public String tanggal;
        public double total;
        public double bayar;
        public double kembalian;
        public String struk;

        public RiwayatTransaksi(
                int id, String tanggal,
                double total, double bayar,
                double kembalian, String struk) {

            this.id = id;
            this.tanggal = tanggal;
            this.total = total;
            this.bayar = bayar;
            this.kembalian = kembalian;
            this.struk = struk;
        }
    }

    // Menyimpan transaksi dan mengurangi stok
    public int simpanTransaksi(
            ArrayList<DetailPesanan> keranjang,
            double total,
            double bayar,
            double kembalian) {

        String sqlTransaksi =
                "INSERT INTO transaksi "
                + "(tanggal, total, bayar, kembalian) "
                + "VALUES (?, ?, ?, ?)";

        String sqlDetail =
                "INSERT INTO detail_transaksi "
                + "(transaksi_id, menu_id, jumlah, harga_satuan, "
                + "subtotal, customisasi) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        String sqlStok =
                "UPDATE menu SET stok = stok - ? "
                + "WHERE id = ? AND stok >= ?";

        Connection conn = Koneksi.getKoneksi();

        if (conn == null) {
            return 0;
        }

        try {
            conn.setAutoCommit(false);

            int idTransaksi;

            try (PreparedStatement ps = conn.prepareStatement(
                    sqlTransaksi, Statement.RETURN_GENERATED_KEYS)) {

                ps.setTimestamp(
                        1, new Timestamp(System.currentTimeMillis()));
                ps.setDouble(2, total);
                ps.setDouble(3, bayar);
                ps.setDouble(4, kembalian);

                ps.executeUpdate();

                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (!rs.next()) {
                        throw new SQLException(
                                "ID transaksi gagal dibuat.");
                    }

                    idTransaksi = rs.getInt(1);
                }
            }

            try (PreparedStatement detailPS =
                    conn.prepareStatement(sqlDetail);
                 PreparedStatement stokPS =
                    conn.prepareStatement(sqlStok)) {

                for (DetailPesanan detail : keranjang) {

                    MenuItem menu = detail.getMenu();

                    detailPS.setInt(1, idTransaksi);
                    detailPS.setInt(2, menu.getId());
                    detailPS.setInt(3, detail.getJumlah());
                    detailPS.setDouble(4, menu.getHarga());
                    detailPS.setDouble(5, detail.getSubtotal());
                    detailPS.setString(6, detail.getCustomisasi());

                    detailPS.executeUpdate();

                    stokPS.setInt(1, detail.getJumlah());
                    stokPS.setInt(2, menu.getId());
                    stokPS.setInt(3, detail.getJumlah());

                    if (stokPS.executeUpdate() == 0) {
                        throw new SQLException(
                                "Stok " + menu.getNama()
                                + " tidak mencukupi.");
                    }
                }
            }

            conn.commit();
            return idTransaksi;

        } catch (SQLException e) {

            try {
                conn.rollback();
            } catch (SQLException ex) {
                System.out.println(ex.getMessage());
            }

            System.out.println(
                    "Transaksi gagal: " + e.getMessage());

            return 0;

        } finally {

            try {
                conn.setAutoCommit(true);
                conn.close();
            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    // Mengambil seluruh riwayat transaksi
    public ArrayList<RiwayatTransaksi> getSemuaTransaksi() {

        ArrayList<RiwayatTransaksi> daftar =
                new ArrayList<>();

        String sql =
                "SELECT id, tanggal, total, bayar, kembalian "
                + "FROM transaksi ORDER BY id DESC";

        try (Connection conn = Koneksi.getKoneksi()) {

            if (conn == null) {
                return daftar;
            }

            try (PreparedStatement ps =
                    conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    int id = rs.getInt("id");
                    Timestamp tanggal =
                            rs.getTimestamp("tanggal");

                    String waktu = tanggal == null
                            ? "-"
                            : new SimpleDateFormat(
                                    "dd-MM-yyyy HH:mm:ss")
                                    .format(tanggal);

                    String struk = buatStruk(id);

                    daftar.add(new RiwayatTransaksi(
                            id,
                            waktu,
                            rs.getDouble("total"),
                            rs.getDouble("bayar"),
                            rs.getDouble("kembalian"),
                            struk
                    ));
                }
            }

        } catch (SQLException e) {
            System.out.println(
                    "Gagal mengambil riwayat: " + e.getMessage());
        }

        return daftar;
    }

    // Membuat isi struk berdasarkan detail transaksi
    private String buatStruk(int idTransaksi) {

        StringBuilder struk = new StringBuilder();

        String sql =
                "SELECT m.nama, d.jumlah, d.harga_satuan, "
                + "d.subtotal, d.customisasi "
                + "FROM detail_transaksi d "
                + "LEFT JOIN menu m ON d.menu_id = m.id "
                + "WHERE d.transaksi_id = ?";

        try (Connection conn = Koneksi.getKoneksi()) {

            if (conn == null) {
                return "Data struk tidak dapat dibaca.";
            }

            try (PreparedStatement ps =
                    conn.prepareStatement(sql)) {

                ps.setInt(1, idTransaksi);

                try (ResultSet rs = ps.executeQuery()) {

                    struk.append("========== COFFEEKU ==========\n");
                    struk.append("No. Transaksi: ")
                            .append(idTransaksi).append("\n");
                    struk.append("------------------------------\n");

                    while (rs.next()) {

                        String nama = rs.getString("nama");

                        if (nama == null) {
                            nama = "Menu telah dihapus";
                        }

                        struk.append(nama)
                                .append(" x ")
                                .append(rs.getInt("jumlah"))
                                .append("\n");

                        struk.append("Harga: ")
                                .append(formatRupiah(
                                        rs.getDouble("harga_satuan")))
                                .append("\n");

                        struk.append("Subtotal: ")
                                .append(formatRupiah(
                                        rs.getDouble("subtotal")))
                                .append("\n");

                        struk.append("Customisasi: ")
                                .append(rs.getString("customisasi"))
                                .append("\n\n");
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println(
                    "Gagal membuat struk: " + e.getMessage());
        }

        struk.append("==============================");
        return struk.toString();
    }

    private String formatRupiah(double angka) {
        return String.format(
                java.util.Locale.forLanguageTag("id-ID"),
                "Rp%,.0f", angka
        ).replace(',', '.');
    }

    // Menghitung total transaksi
    public int getTotalTransaksi() {

        String sql = "SELECT COUNT(*) FROM transaksi";

        try (Connection conn = Koneksi.getKoneksi()) {

            if (conn == null) {
                return 0;
            }

            try (Statement st = conn.createStatement();
                 ResultSet rs = st.executeQuery(sql)) {

                if (rs.next()) {
                    return rs.getInt(1);
                }
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return 0;
    }

    // Menghitung total pendapatan
    public double getTotalPendapatan() {

        String sql = "SELECT COALESCE(SUM(total), 0) FROM transaksi";

        try (Connection conn = Koneksi.getKoneksi()) {

            if (conn == null) {
                return 0;
            }

            try (Statement st = conn.createStatement();
                 ResultSet rs = st.executeQuery(sql)) {

                if (rs.next()) {
                    return rs.getDouble(1);
                }
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return 0;
    }
}
