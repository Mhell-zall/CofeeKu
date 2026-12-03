package coffeeku;

public class DetailPesanan {

    private MenuItem menu;
    private int jumlah;
    private String customisasi;

    public DetailPesanan(MenuItem menu, int jumlah, String customisasi) {
        this.menu = menu;
        this.jumlah = jumlah;
        this.customisasi = customisasi;
    }

    public double getSubtotal() {
        return menu.getHarga() * jumlah;
    }

    public MenuItem getMenu() {
        return menu;
    }

    public int getJumlah() {
        return jumlah;
    }

    public String getCustomisasi() {
        return customisasi;
    }

    public void tampilkanDetail() {
        System.out.printf("%-20s x%-3d Rp%-10.0f %s%n",
                menu.getNama(),
                jumlah,
                getSubtotal(),
                customisasi);
    }
}
