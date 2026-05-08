public class Makanan extends ItemMenu {

    private int levelPedas;

public Makanan(String nama, double harga, int levelPedas){
    super(nama,harga);

    this.levelPedas=levelPedas;
}
public int getlevelPedas(){
    return levelPedas;
}

@Override

public void getDetails(){
    System.out.println("NamaMakanan : "+getnama()+"Harga"+getharga()+"lvl brp: "+levelPedas);
}


    
}
