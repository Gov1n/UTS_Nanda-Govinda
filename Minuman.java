public class Minuman extends ItemMenu {
    
private String isDingin;


public Minuman(String nama, double harga, String isDingin){

    super(nama, harga);
    this.isDingin=isDingin;

}
public String getisDingin(){

    return isDingin;
}
@Override
public void getDetails(){

    System.out.println("NamaMinuman : "+getnama()+"Harga : "+getharga()+"Es/Tanpa es : "+isDingin);
}

}
