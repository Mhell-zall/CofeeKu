package coffeeku;

import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.io.File;
import java.io.IOException;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

public class Dashboard extends JFrame {

    // ================= WARNA =================

    private final Color coklat = new Color(78, 49, 36);
    private final Color coklatMuda = new Color(145, 102, 75);
    private final Color krem = new Color(248, 244, 237);
    private final Color putih = Color.WHITE;
    private final Color abu = new Color(235, 229, 220);
    private final Color caramel = new Color(190, 139, 91);

    // ================= DATA =================

    private final MenuManager manager = new MenuManager();
    private final TransaksiDAO transaksiDAO = new TransaksiDAO();

    private final ArrayList<DetailPesanan> keranjang =
            new ArrayList<>();

    private ArrayList<TransaksiDAO.RiwayatTransaksi> riwayat =
            new ArrayList<>();

    // ================= KOMPONEN =================

    private final CardLayout cardLayout = new CardLayout();
    private final JPanel contentPanel = new JPanel(cardLayout);

    private JLabel totalMenuLabel;
    private JLabel totalTransaksiLabel;
    private JLabel pendapatanLabel;
    private JLabel stokLabel;

    private DefaultTableModel menuModel;
    private DefaultTableModel keranjangModel;
    private DefaultTableModel riwayatModel;

    private JTable menuTable;
    private JTable keranjangTable;
    private JTable riwayatTable;

    private JComboBox<MenuItem> pilihMenu;
    private JTextField jumlahField;
    private JTextField customField;

    // ================= CONSTRUCTOR =================

    public Dashboard() {

        setTitle("CoffeeKu - Sistem Manajemen Coffee Shop");
        setSize(1150, 720);
        setMinimumSize(new Dimension(950, 600));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        isiDataAwal();

        buatSidebar();
        buatHalaman();

        add(contentPanel, BorderLayout.CENTER);

        muatRiwayatDariDatabase();
        tampilkanDashboard();

        cardLayout.show(contentPanel, "dashboard");
    }

    // ================= DATA AWAL =================

    private void isiDataAwal() {
        manager.muatMenuDariDatabase();
    }

    private void muatRiwayatDariDatabase() {
        riwayat = transaksiDAO.getSemuaTransaksi();
    }

    // ================= MEMUAT GAMBAR =================

    private ImageIcon muatGambar(
            String namaFile, int lebar, int tinggi) {

        try {

            File file = new File(
                    "src/coffeeku/images/" + namaFile
            );

            BufferedImage gambar = null;

            if (file.exists()) {
                gambar = ImageIO.read(file);
            }

            if (gambar == null) {
                java.net.URL resource = getClass().getResource(
                        "/coffeeku/images/" + namaFile
                );

                if (resource != null) {
                    gambar = ImageIO.read(resource);
                }
            }

            if (gambar == null) {
                System.out.println(
                        "Gambar tidak ditemukan: " + namaFile
                );
                return null;
            }

            Image hasil = gambar.getScaledInstance(
                    lebar, tinggi, Image.SCALE_SMOOTH
            );

            return new ImageIcon(hasil);

        } catch (IOException ex) {
            System.out.println(
                    "Gagal membaca gambar: " + namaFile
            );
            return null;
        }
    }

    // ================= SIDEBAR =================

    private void buatSidebar() {

        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(220, 0));
        sidebar.setBackground(coklat);
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));

        sidebar.setBorder(BorderFactory.createEmptyBorder(
                25, 15, 20, 15
        ));

        JLabel logo = new JLabel();

        ImageIcon logoIcon = muatGambar(
                "logo-coffeeku.png", 175, 105
        );

        if (logoIcon != null) {
            logo.setIcon(logoIcon);
        } else {
            logo.setText("COFFEEKU");
            logo.setFont(new Font("SansSerif", Font.BOLD, 25));
            logo.setForeground(putih);
        }

        logo.setAlignmentX(Component.CENTER_ALIGNMENT);
        logo.setHorizontalAlignment(JLabel.CENTER);

        JLabel subtitle = new JLabel("Coffee Shop Management");
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 11));
        subtitle.setForeground(new Color(225, 210, 195));
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        sidebar.add(logo);
        sidebar.add(Box.createVerticalStrut(5));
        sidebar.add(subtitle);
        sidebar.add(Box.createVerticalStrut(45));

        tambahTombolSidebar(sidebar, "Dashboard", "dashboard");
        tambahTombolSidebar(sidebar, "Kelola Menu", "menu");
        tambahTombolSidebar(sidebar, "Transaksi", "transaksi");
        tambahTombolSidebar(sidebar, "Riwayat", "riwayat");

        sidebar.add(Box.createVerticalGlue());

        JButton keluar = new JButton("Keluar");
        aturTombolSidebar(keluar);

        keluar.addActionListener(e -> {

            int jawab = JOptionPane.showConfirmDialog(
                    this,
                    "Apakah kamu yakin ingin keluar?",
                    "Konfirmasi Keluar",
                    JOptionPane.YES_NO_OPTION
            );

            if (jawab == JOptionPane.YES_OPTION) {
                dispose();
            }
        });

        sidebar.add(keluar);

        add(sidebar, BorderLayout.WEST);
    }

    private void tambahTombolSidebar(
            JPanel sidebar, String teks, String halaman) {

        JButton tombol = new JButton(teks);
        aturTombolSidebar(tombol);

        tombol.addActionListener(e -> {

            if (halaman.equals("menu")) {
                tampilkanMenu();
            }

            if (halaman.equals("transaksi")) {
                perbaruiPilihanMenu();
                tampilkanKeranjang();
            }

            if (halaman.equals("riwayat")) {
                tampilkanRiwayat();
            }

            if (halaman.equals("dashboard")) {
                tampilkanDashboard();
            }

            cardLayout.show(contentPanel, halaman);
        });

        sidebar.add(tombol);
        sidebar.add(Box.createVerticalStrut(12));
    }

    private void aturTombolSidebar(JButton tombol) {

        tombol.setMaximumSize(new Dimension(190, 43));
        tombol.setPreferredSize(new Dimension(190, 43));
        tombol.setAlignmentX(Component.CENTER_ALIGNMENT);
        tombol.setBackground(coklatMuda);
        tombol.setForeground(putih);
        tombol.setFont(new Font("SansSerif", Font.BOLD, 14));
        tombol.setFocusPainted(false);
        tombol.setBorderPainted(false);
        tombol.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    // ================= HALAMAN =================

    private void buatHalaman() {

        contentPanel.setBackground(krem);

        contentPanel.add(halamanDashboard(), "dashboard");
        contentPanel.add(halamanMenu(), "menu");
        contentPanel.add(halamanTransaksi(), "transaksi");
        contentPanel.add(halamanRiwayat(), "riwayat");
    }

    private JPanel buatHalamanDasar(String judul) {

        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBackground(krem);

        panel.setBorder(BorderFactory.createEmptyBorder(
                25, 25, 25, 25
        ));

        JLabel label = new JLabel(judul);
        label.setFont(new Font("SansSerif", Font.BOLD, 25));
        label.setForeground(coklat);

        panel.add(label, BorderLayout.NORTH);

        return panel;
    }

    // ================= DASHBOARD =================

    private JPanel halamanDashboard() {

        JPanel panel = buatHalamanDasar("Dashboard CoffeeKu");

        JPanel isi = new JPanel(new BorderLayout(15, 15));
        isi.setOpaque(false);

        JPanel kartu = new JPanel(new GridLayout(2, 2, 15, 15));
        kartu.setOpaque(false);

        totalMenuLabel = new JLabel("0");
        totalTransaksiLabel = new JLabel("0");
        pendapatanLabel = new JLabel("Rp0");
        stokLabel = new JLabel("0");

        kartu.add(buatKartu("Total Menu", totalMenuLabel));
        kartu.add(buatKartu("Total Transaksi", totalTransaksiLabel));
        kartu.add(buatKartu("Total Pendapatan", pendapatanLabel));
        kartu.add(buatKartu("Total Stok", stokLabel));

        JPanel informasi = new JPanel(new BorderLayout(20, 10));
        informasi.setBackground(putih);

        informasi.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(abu),
                BorderFactory.createEmptyBorder(20, 25, 20, 25)
        ));

        JPanel teks = new JPanel();
        teks.setOpaque(false);
        teks.setLayout(new BoxLayout(teks, BoxLayout.Y_AXIS));

        JLabel judul = new JLabel("Welcome to CoffeeKu!");
        judul.setFont(new Font("SansSerif", Font.BOLD, 26));
        judul.setForeground(coklat);

        JLabel deskripsi = new JLabel(
                "<html>Tempat mengelola coffee shop dengan mudah.<br>"
                + "Kelola menu dan transaksi dalam satu sistem.<br>"
                + "Nikmati pengalaman pengelolaan yang lebih praktis.</html>"
        );

        deskripsi.setFont(new Font("SansSerif", Font.PLAIN, 14));
        deskripsi.setForeground(coklatMuda);

        JLabel slogan = new JLabel("Coffee & Good Moments");
        slogan.setFont(new Font("SansSerif", Font.ITALIC, 14));
        slogan.setForeground(caramel);

        teks.add(judul);
        teks.add(Box.createVerticalStrut(15));
        teks.add(deskripsi);
        teks.add(Box.createVerticalStrut(15));
        teks.add(slogan);

        JLabel gambarLogo = new JLabel();

        ImageIcon icon = muatGambar(
                "logo-coffeeku.png", 180, 130
        );

        if (icon != null) {
            gambarLogo.setIcon(icon);
        }

        gambarLogo.setHorizontalAlignment(JLabel.CENTER);

        informasi.add(teks, BorderLayout.CENTER);
        informasi.add(gambarLogo, BorderLayout.EAST);

        isi.add(kartu, BorderLayout.CENTER);
        isi.add(informasi, BorderLayout.SOUTH);

        panel.add(isi, BorderLayout.CENTER);

        return panel;
    }

    private JPanel buatKartu(String judul, JLabel nilai) {

        JPanel kartu = new JPanel(new BorderLayout(10, 15));
        kartu.setBackground(putih);

        kartu.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(abu),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        JLabel labelJudul = new JLabel(judul);
        labelJudul.setFont(new Font("SansSerif", Font.BOLD, 15));
        labelJudul.setForeground(coklatMuda);

        nilai.setFont(new Font("SansSerif", Font.BOLD, 25));
        nilai.setForeground(coklat);

        kartu.add(labelJudul, BorderLayout.NORTH);
        kartu.add(nilai, BorderLayout.CENTER);

        return kartu;
    }

    private void tampilkanDashboard() {

        totalMenuLabel.setText(
                String.valueOf(manager.getDaftarMenu().size())
        );

        totalTransaksiLabel.setText(
                String.valueOf(transaksiDAO.getTotalTransaksi())
        );

        pendapatanLabel.setText(
                formatRupiah(transaksiDAO.getTotalPendapatan())
        );

        int totalStok = 0;

        for (MenuItem menu : manager.getDaftarMenu()) {
            totalStok += menu.getStok();
        }

        stokLabel.setText(String.valueOf(totalStok));
    }

    // ================= KELOLA MENU =================

    private JPanel halamanMenu() {

        JPanel panel = buatHalamanDasar("Kelola Menu");

        String[] kolom = {
            "ID", "Foto", "Nama Menu", "Jenis",
            "Harga", "Stok", "Informasi Tambahan"
        };

        menuModel = buatModel(kolom);

        menuTable = new JTable(menuModel) {
            @Override
            public Class<?> getColumnClass(int column) {
                return column == 1 ? ImageIcon.class : Object.class;
            }
        };

        aturTabel(menuTable);
        menuTable.setRowHeight(85);

        menuTable.getColumnModel().getColumn(0)
                .setPreferredWidth(50);

        menuTable.getColumnModel().getColumn(1)
                .setPreferredWidth(100);

        menuTable.getColumnModel().getColumn(1)
                .setMinWidth(100);

        menuTable.getColumnModel().getColumn(2)
                .setPreferredWidth(150);

        menuTable.getColumnModel().getColumn(1)
                .setCellRenderer(new DefaultTableCellRenderer() {

            @Override
            public Component getTableCellRendererComponent(
                    JTable table, Object value, boolean selected,
                    boolean focus, int row, int column) {

                JLabel label = (JLabel) super.getTableCellRendererComponent(
                        table, "", selected, focus, row, column
                );

                label.setHorizontalAlignment(JLabel.CENTER);
                label.setVerticalAlignment(JLabel.CENTER);

                if (value instanceof ImageIcon) {
                    label.setIcon((ImageIcon) value);
                } else {
                    label.setIcon(null);
                }

                return label;
            }
        });

        JScrollPane scroll = new JScrollPane(menuTable);
        scroll.getViewport().setBackground(putih);

        JPanel tombolPanel = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 10, 10)
        );

        tombolPanel.setOpaque(false);

        JButton tambah = buatTombol("Tambah Menu");
        JButton edit = buatTombol("Edit Menu");
        JButton hapus = buatTombol("Hapus Menu");
        JButton refresh = buatTombol("Refresh");

        tambah.addActionListener(e -> tambahMenu());
        edit.addActionListener(e -> editMenu());
        hapus.addActionListener(e -> hapusMenu());
        refresh.addActionListener(e -> tampilkanMenu());

        tombolPanel.add(tambah);
        tombolPanel.add(edit);
        tombolPanel.add(hapus);
        tombolPanel.add(refresh);

        JPanel bawah = new JPanel(new BorderLayout());
        bawah.setOpaque(false);
        bawah.add(tombolPanel, BorderLayout.NORTH);

        panel.add(scroll, BorderLayout.CENTER);
        panel.add(bawah, BorderLayout.SOUTH);

        return panel;
    }

    private ImageIcon muatGambarMenu(String namaMenu) {

        String namaFile = namaMenu.trim()
                .toLowerCase()
                .replaceAll("\\s+", "");

        if (namaFile.equals("matchalatte")) {
            namaFile = "matcha";
        }

        File file = new File(
                "src/coffeeku/images/" + namaFile + ".jpg"
        );

        try {

            BufferedImage gambar = null;

            if (file.exists()) {
                gambar = ImageIO.read(file);
            }

            if (gambar == null) {
                java.net.URL resource = getClass().getResource(
                        "/coffeeku/images/" + namaFile + ".jpg"
                );

                if (resource != null) {
                    gambar = ImageIO.read(resource);
                }
            }

            if (gambar == null) {
                System.out.println(
                        "Gambar tidak ditemukan: " + file.getAbsolutePath()
                );
                return null;
            }

            Image hasil = gambar.getScaledInstance(
                    65, 65, Image.SCALE_SMOOTH
            );

            return new ImageIcon(hasil);

        } catch (IOException ex) {
            System.out.println(
                    "Gagal membaca gambar: " + namaFile
            );
            ex.printStackTrace();
            return null;
        }
    }

    private void tampilkanMenu() {

        menuModel.setRowCount(0);

        for (MenuItem menu : manager.getDaftarMenu()) {

            ImageIcon gambar = muatGambarMenu(menu.getNama());

            menuModel.addRow(new Object[]{
                menu.getId(),
                gambar,
                menu.getNama(),
                menu.getJenis(),
                formatRupiah(menu.getHarga()),
                menu.getStok(),
                menu.getInformasiTambahan()
            });
        }
    }

    private void tambahMenu() {

        JTextField nama = new JTextField();
        JTextField harga = new JTextField();
        JTextField stok = new JTextField();
        JTextField informasi = new JTextField();

        JComboBox<String> jenis = new JComboBox<>(
                new String[]{"Makanan", "Minuman"}
        );

        JPanel form = buatForm(
                new String[]{"Jenis", "Nama Menu", "Harga", "Stok",
                    "Topping / Custom Level"},
                new JComponent[]{jenis, nama, harga, stok, informasi}
        );

        int hasil = JOptionPane.showConfirmDialog(
                this, form, "Tambah Menu",
                JOptionPane.OK_CANCEL_OPTION
        );

        if (hasil != JOptionPane.OK_OPTION) {
            return;
        }

        try {

            String namaMenu = nama.getText().trim();
            double hargaMenu = Double.parseDouble(harga.getText());
            int stokMenu = Integer.parseInt(stok.getText());
            String info = informasi.getText().trim();

            if (namaMenu.isEmpty() || hargaMenu <= 0 || stokMenu < 0) {
                throw new IllegalArgumentException();
            }

            int id = manager.buatIdBaru();

            MenuItem menu;

            if (jenis.getSelectedIndex() == 0) {
                menu = new Makanan(
                        id, namaMenu, hargaMenu, stokMenu, info
                );
            } else {
                menu = new Minuman(
                        id, namaMenu, hargaMenu, stokMenu, info
                );
            }

            manager.tambahMenu(menu);

            manager.muatMenuDariDatabase();
            tampilkanMenu();
            perbaruiPilihanMenu();
            tampilkanDashboard();

            JOptionPane.showMessageDialog(
                    this, "Menu berhasil ditambahkan!"
            );

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Periksa kembali nama, harga, dan stok menu!",
                    "Input Tidak Valid",
                    JOptionPane.WARNING_MESSAGE
            );
        }
    }

    private void editMenu() {

        int baris = menuTable.getSelectedRow();

        if (baris == -1) {
            pesanPilihBaris();
            return;
        }

        int id = Integer.parseInt(
                menuModel.getValueAt(baris, 0).toString()
        );

        MenuItem lama = manager.cariMenu(id);

        JTextField nama = new JTextField(lama.getNama());
        JTextField harga = new JTextField(
                String.valueOf(lama.getHarga())
        );
        JTextField stok = new JTextField(
                String.valueOf(lama.getStok())
        );
        JTextField info = new JTextField(
                lama.getInformasiTambahan()
        );

        JPanel form = buatForm(
                new String[]{"Nama Menu", "Harga", "Stok",
                    "Topping / Custom Level"},
                new JComponent[]{nama, harga, stok, info}
        );

        int hasil = JOptionPane.showConfirmDialog(
                this, form, "Edit Menu",
                JOptionPane.OK_CANCEL_OPTION
        );

        if (hasil != JOptionPane.OK_OPTION) {
            return;
        }

        try {

            String namaBaru = nama.getText().trim();
            double hargaBaru = Double.parseDouble(harga.getText());
            int stokBaru = Integer.parseInt(stok.getText());
            String infoBaru = info.getText().trim();

            if (namaBaru.isEmpty()
                    || hargaBaru <= 0
                    || stokBaru < 0) {
                throw new IllegalArgumentException();
            }

            MenuItem baru;

            if (lama instanceof Makanan) {
                baru = new Makanan(
                        id, namaBaru, hargaBaru, stokBaru, infoBaru
                );
            } else {
                baru = new Minuman(
                        id, namaBaru, hargaBaru, stokBaru, infoBaru
                );
            }

            manager.editMenu(baru);

            manager.muatMenuDariDatabase();
            tampilkanMenu();
            perbaruiPilihanMenu();
            tampilkanDashboard();

            JOptionPane.showMessageDialog(
                    this, "Menu berhasil diperbarui!"
            );

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this, "Data yang dimasukkan tidak valid!"
            );
        }
    }

    private void hapusMenu() {

        int baris = menuTable.getSelectedRow();

        if (baris == -1) {
            pesanPilihBaris();
            return;
        }

        int id = Integer.parseInt(
                menuModel.getValueAt(baris, 0).toString()
        );

        int jawab = JOptionPane.showConfirmDialog(
                this,
                "Yakin ingin menghapus menu ini?",
                "Konfirmasi Hapus",
                JOptionPane.YES_NO_OPTION
        );

        if (jawab == JOptionPane.YES_OPTION) {

            manager.hapusMenu(id);

            manager.muatMenuDariDatabase();
            tampilkanMenu();
            perbaruiPilihanMenu();
            tampilkanDashboard();

            JOptionPane.showMessageDialog(
                    this, "Menu berhasil dihapus!"
            );
        }
    }

    // ================= TRANSAKSI =================

    private JPanel halamanTransaksi() {

        JPanel panel = buatHalamanDasar("Transaksi CoffeeKu");

        JPanel isi = new JPanel(new BorderLayout(15, 15));
        isi.setOpaque(false);

        JPanel form = new JPanel(new GridLayout(4, 2, 10, 10));
        form.setBackground(putih);

        form.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(abu),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        pilihMenu = new JComboBox<>();
        jumlahField = new JTextField();
        customField = new JTextField();

        form.add(new JLabel("Pilih Menu"));
        form.add(pilihMenu);

        form.add(new JLabel("Jumlah"));
        form.add(jumlahField);

        form.add(new JLabel("Topping / Custom Level"));
        form.add(customField);

        JButton tambah = buatTombol("Tambah ke Keranjang");
        JButton hapus = buatTombol("Hapus Item Keranjang");

        form.add(tambah);
        form.add(hapus);

        tambah.addActionListener(e -> tambahKeranjang());
        hapus.addActionListener(e -> hapusItemKeranjang());

        keranjangModel = buatModel(new String[]{
            "Nama Menu", "Jumlah", "Harga", "Subtotal", "Customisasi"
        });

        keranjangTable = new JTable(keranjangModel);
        aturTabel(keranjangTable);

        JScrollPane scroll = new JScrollPane(keranjangTable);
        scroll.getViewport().setBackground(putih);

        JPanel pembayaran = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 12, 10)
        );

        pembayaran.setOpaque(false);

        JButton bayar = buatTombol("Proses Pembayaran");
        JButton kosongkan = buatTombol("Kosongkan Keranjang");

        kosongkan.addActionListener(e -> {
            keranjang.clear();
            tampilkanKeranjang();
        });

        bayar.addActionListener(e -> prosesPembayaran());

        pembayaran.add(kosongkan);
        pembayaran.add(bayar);

        JPanel bawah = new JPanel(new BorderLayout());
        bawah.setOpaque(false);
        bawah.add(pembayaran, BorderLayout.CENTER);

        isi.add(form, BorderLayout.NORTH);
        isi.add(scroll, BorderLayout.CENTER);
        isi.add(bawah, BorderLayout.SOUTH);

        panel.add(isi, BorderLayout.CENTER);

        perbaruiPilihanMenu();

        return panel;
    }

    private void perbaruiPilihanMenu() {

        if (pilihMenu == null) {
            return;
        }

        pilihMenu.removeAllItems();

        for (MenuItem menu : manager.getDaftarMenu()) {
            if (menu.getStok() > 0) {
                pilihMenu.addItem(menu);
            }
        }

        pilihMenu.setRenderer(new DefaultListCellRenderer() {

            @Override
            public Component getListCellRendererComponent(
                    JList<?> list, Object value, int index,
                    boolean isSelected, boolean cellHasFocus) {

                super.getListCellRendererComponent(
                        list, value, index, isSelected, cellHasFocus
                );

                if (value instanceof MenuItem) {

                    MenuItem menu = (MenuItem) value;

                    setText(menu.getNama()
                            + " - " + formatRupiah(menu.getHarga())
                            + " (Stok: " + menu.getStok() + ")");
                }

                return this;
            }
        });
    }

    private void tambahKeranjang() {

        MenuItem menu = (MenuItem) pilihMenu.getSelectedItem();

        if (menu == null) {
            JOptionPane.showMessageDialog(
                    this, "Tidak ada menu yang tersedia!"
            );
            return;
        }

        try {

            int jumlah = Integer.parseInt(jumlahField.getText());

            if (jumlah <= 0) {
                throw new IllegalArgumentException();
            }

            int jumlahDiKeranjang = 0;

            for (DetailPesanan detail : keranjang) {
                if (detail.getMenu().getId() == menu.getId()) {
                    jumlahDiKeranjang += detail.getJumlah();
                }
            }

            if (jumlah > menu.getStok() - jumlahDiKeranjang) {
                JOptionPane.showMessageDialog(
                        this, "Stok tidak mencukupi!"
                );
                return;
            }

            String custom = customField.getText().trim();

            keranjang.add(new DetailPesanan(
                    menu, jumlah,
                    custom.isEmpty() ? "-" : custom
            ));

            jumlahField.setText("");
            customField.setText("");

            tampilkanKeranjang();

            JOptionPane.showMessageDialog(
                    this, "Produk berhasil ditambahkan!"
            );

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Jumlah harus berupa angka bulat lebih dari nol!"
            );
        }
    }

    private void tampilkanKeranjang() {

        if (keranjangModel == null) {
            return;
        }

        keranjangModel.setRowCount(0);

        for (DetailPesanan detail : keranjang) {

            MenuItem menu = detail.getMenu();

            keranjangModel.addRow(new Object[]{
                menu.getNama(),
                detail.getJumlah(),
                formatRupiah(menu.getHarga()),
                formatRupiah(detail.getSubtotal()),
                detail.getCustomisasi()
            });
        }
    }

    private void hapusItemKeranjang() {

        int baris = keranjangTable.getSelectedRow();

        if (baris == -1) {
            JOptionPane.showMessageDialog(
                    this, "Pilih item yang ingin dihapus!"
            );
            return;
        }

        keranjang.remove(baris);
        tampilkanKeranjang();
    }

    // ================= PEMBAYARAN =================

    private void prosesPembayaran() {

        if (keranjang.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this, "Keranjang masih kosong!"
            );
            return;
        }

        double total = 0;

        for (DetailPesanan detail : keranjang) {
            total += detail.getSubtotal();
        }

        StringBuilder rincian = new StringBuilder();
        rincian.append("RINCIAN PESANAN\n\n");

        for (DetailPesanan detail : keranjang) {

            rincian.append(detail.getMenu().getNama())
                    .append(" x ")
                    .append(detail.getJumlah())
                    .append(" = ")
                    .append(formatRupiah(detail.getSubtotal()))
                    .append("\n");

            rincian.append("Customisasi: ")
                    .append(detail.getCustomisasi())
                    .append("\n\n");
        }

        rincian.append("TOTAL: ").append(formatRupiah(total));

        int konfirmasi = JOptionPane.showConfirmDialog(
                this,
                rincian.toString(),
                "Konfirmasi Pesanan",
                JOptionPane.YES_NO_OPTION
        );

        if (konfirmasi != JOptionPane.YES_OPTION) {
            return;
        }

        String inputBayar = JOptionPane.showInputDialog(
                this,
                "Total: " + formatRupiah(total)
                + "\nMasukkan uang pembayaran:"
        );

        if (inputBayar == null) {
            return;
        }

        double bayar;

        try {
            bayar = Double.parseDouble(inputBayar);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this, "Pembayaran harus berupa angka!"
            );
            return;
        }

        if (bayar < total) {
            JOptionPane.showMessageDialog(
                    this, "Uang pembayaran kurang!"
            );
            return;
        }

        for (DetailPesanan detail : keranjang) {

            if (detail.getJumlah() > detail.getMenu().getStok()) {
                JOptionPane.showMessageDialog(
                        this,
                        "Stok " + detail.getMenu().getNama()
                        + " tidak mencukupi!"
                );
                return;
            }
        }

        double kembalian = bayar - total;

        // Simpan transaksi ke database
        int idTransaksi = transaksiDAO.simpanTransaksi(
                keranjang, total, bayar, kembalian
        );

        if (idTransaksi == 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "Transaksi gagal disimpan ke database. "
                    + "Silakan periksa koneksi dan stok menu.",
                    "Transaksi Gagal",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        // Perbarui data menu dari database
        manager.muatMenuDariDatabase();

        // Buat struk
        String waktu = new SimpleDateFormat(
                "dd-MM-yyyy HH:mm:ss"
        ).format(new Date());

        StringBuilder struk = new StringBuilder();

        struk.append("========== COFFEEKU ==========\n");
        struk.append("No. Transaksi: ").append(idTransaksi).append("\n");
        struk.append("Waktu: ").append(waktu).append("\n");
        struk.append("------------------------------\n");

        for (DetailPesanan detail : keranjang) {

            struk.append(detail.getMenu().getNama())
                    .append(" x ")
                    .append(detail.getJumlah())
                    .append(" = ")
                    .append(formatRupiah(detail.getSubtotal()))
                    .append("\n");

            struk.append("Customisasi: ")
                    .append(detail.getCustomisasi())
                    .append("\n");
        }

        struk.append("------------------------------\n");
        struk.append("Total     : ").append(formatRupiah(total)).append("\n");
        struk.append("Bayar     : ").append(formatRupiah(bayar)).append("\n");
        struk.append("Kembalian : ").append(formatRupiah(kembalian)).append("\n");
        struk.append("==============================\n");
        struk.append("Terima kasih telah berbelanja!");

        keranjang.clear();

        muatRiwayatDariDatabase();
        tampilkanKeranjang();
        tampilkanDashboard();
        tampilkanMenu();
        tampilkanRiwayat();
        perbaruiPilihanMenu();

        JOptionPane.showMessageDialog(
                this,
                struk.toString(),
                "Transaksi Berhasil",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    // ================= RIWAYAT =================

    private JPanel halamanRiwayat() {

        JPanel panel = buatHalamanDasar("Riwayat Transaksi");

        riwayatModel = buatModel(new String[]{
            "No. Transaksi", "Tanggal", "Total Pembelian"
        });

        riwayatTable = new JTable(riwayatModel);
        aturTabel(riwayatTable);

        JScrollPane scroll = new JScrollPane(riwayatTable);
        scroll.getViewport().setBackground(putih);

        JButton detail = buatTombol("Lihat Struk");
        detail.addActionListener(e -> lihatStruk());

        JButton pdf = buatTombol("Simpan Struk PDF");
        pdf.addActionListener(e -> simpanStrukPDF());

        JButton refresh = buatTombol("Refresh");
        refresh.addActionListener(e -> {
            muatRiwayatDariDatabase();
            tampilkanRiwayat();
        });

        JPanel bawah = new JPanel(
                new FlowLayout(FlowLayout.LEFT)
        );

        bawah.setOpaque(false);
        bawah.add(detail);
        bawah.add(pdf);
        bawah.add(refresh);

        panel.add(scroll, BorderLayout.CENTER);
        panel.add(bawah, BorderLayout.SOUTH);

        return panel;
    }

    private void tampilkanRiwayat() {

        if (riwayatModel == null) {
            return;
        }

        muatRiwayatDariDatabase();
        riwayatModel.setRowCount(0);

        for (TransaksiDAO.RiwayatTransaksi data : riwayat) {

            riwayatModel.addRow(new Object[]{
                data.id,
                data.tanggal,
                formatRupiah(data.total)
            });
        }
    }

    private TransaksiDAO.RiwayatTransaksi getTransaksiTerpilih() {

        int baris = riwayatTable.getSelectedRow();

        if (baris == -1) {
            JOptionPane.showMessageDialog(
                    this, "Pilih transaksi terlebih dahulu!"
            );
            return null;
        }

        int id = Integer.parseInt(
                riwayatModel.getValueAt(baris, 0).toString()
        );

        for (TransaksiDAO.RiwayatTransaksi data : riwayat) {
            if (data.id == id) {
                return data;
            }
        }

        return null;
    }

    private void simpanStrukPDF() {

        TransaksiDAO.RiwayatTransaksi data =
                getTransaksiTerpilih();

        if (data == null) {
            return;
        }

        PDFGenerator.simpanPDF(data.struk, data.id);
    }

    private void lihatStruk() {

        TransaksiDAO.RiwayatTransaksi data =
                getTransaksiTerpilih();

        if (data == null) {
            return;
        }

        JTextArea area = new JTextArea(data.struk);
        area.setEditable(false);
        area.setFont(new Font("Monospaced", Font.PLAIN, 13));

        JOptionPane.showMessageDialog(
                this,
                new JScrollPane(area),
                "Detail Transaksi",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    // ================= KOMPONEN BANTU =================

    private DefaultTableModel buatModel(String[] kolom) {

        return new DefaultTableModel(kolom, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
    }

    private void aturTabel(JTable tabel) {

        tabel.setRowHeight(30);
        tabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        tabel.setBackground(putih);
        tabel.setForeground(coklat);
        tabel.setSelectionBackground(coklatMuda);
        tabel.setSelectionForeground(putih);
        tabel.setGridColor(abu);

        tabel.getTableHeader().setBackground(coklat);
        tabel.getTableHeader().setForeground(putih);
        tabel.getTableHeader().setFont(
                new Font("SansSerif", Font.BOLD, 12)
        );
    }

    private JButton buatTombol(String teks) {

        JButton tombol = new JButton(teks);

        tombol.setBackground(coklat);
        tombol.setForeground(putih);
        tombol.setFont(new Font("SansSerif", Font.BOLD, 12));
        tombol.setFocusPainted(false);
        tombol.setBorderPainted(false);
        tombol.setCursor(new Cursor(Cursor.HAND_CURSOR));
        tombol.setPreferredSize(new Dimension(160, 38));

        return tombol;
    }

    private JPanel buatForm(
            String[] label, JComponent[] komponen) {

        JPanel panel = new JPanel(new GridLayout(
                label.length, 2, 10, 10
        ));

        panel.setBorder(BorderFactory.createEmptyBorder(
                10, 10, 10, 10
        ));

        for (int i = 0; i < label.length; i++) {
            panel.add(new JLabel(label[i]));
            panel.add(komponen[i]);
        }

        return panel;
    }

    private void pesanPilihBaris() {

        JOptionPane.showMessageDialog(
                this,
                "Pilih data pada tabel terlebih dahulu!",
                "Informasi",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    private String formatRupiah(double angka) {

        return String.format(
                java.util.Locale.forLanguageTag("id-ID"),
                "Rp%,.0f", angka
        ).replace(',', '.');
    }

    // ================= MAIN GUI =================

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new Dashboard().setVisible(true);
        });
    }
}
