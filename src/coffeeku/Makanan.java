package coffeeku;

public class Makanan extends MenuItem {

    private String opsiTopping;

    public Makanan(int id, String nama, double harga,
                   int stok, String opsiTopping) {

        super(id, nama, harga, stok);
        this.opsiTopping = opsiTopping;
    }

    @Override
    public String getJenis() {
        return "Makanan";
    }

    @Override
    public String getInformasiTambahan() {
        return opsiTopping;
    }
}

