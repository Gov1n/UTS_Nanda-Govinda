public abstract class ItemMenu {
    private String nama;
    private double harga;

    public ItemMenu(String nama, double harga){
        this.nama=nama;
        this.harga=harga;
    }

    public String getnama(){
        return nama;
    }
    public double getharga(){
        return harga;
    }

    public abstract void getDetails();
}
