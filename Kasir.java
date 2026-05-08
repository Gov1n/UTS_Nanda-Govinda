public class Kasir {
   
    private String namaKasir;
    private String idKasir;

public Kasir(String namaKasir, String idKasir){
    this.namaKasir=namaKasir;
    this.idKasir=idKasir;

}
public String getnamaKasir(){
    return namaKasir;
}
public String getidKasir(){

    return idKasir;
}

public void transaksi(){
    System.out.println("Halo, saya " + namaKasir + " siap melayani pesanan Anda.");

}


}
