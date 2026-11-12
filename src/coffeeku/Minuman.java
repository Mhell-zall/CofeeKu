package coffeeku;

public class Minuman extends MenuItem {

    private String opsiCustomLevel;

    public Minuman(int id, String nama, double harga,
                   int stok, String opsiCustomLevel) {

        super(id, nama, harga, stok);
        this.opsiCustomLevel = opsiCustomLevel;
    }

    @Override
    public String getJenis() {
        return "Minuman";
    }

    @Override
    public String getInformasiTambahan() {
        return opsiCustomLevel;
    }
}
