package coffeeku;

public abstract class MenuItem {

    private int id;
    private String nama;
    private double harga;
    private int stok;

    public MenuItem(int id, String nama, double harga, int stok) {
        this.id = id;
        this.nama = nama;
        this.harga = harga;
        this.stok = stok;
    }

    public int getId() {
        return id;
    }

    public String getNama() {
        return nama;
    }

    public double getHarga() {
        return harga;
    }

    public int getStok() {
        return stok;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setHarga(double harga) {
        this.harga = harga;
    }

    public void setStok(int stok) {
        this.stok = stok;
    }

    public void kurangiStok(int jumlah) {
        stok -= jumlah;
    }

    public abstract String getJenis();

    public abstract String getInformasiTambahan();
}