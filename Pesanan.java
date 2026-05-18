public class Pesanan {
    int kodePesanan;
    String NamaPesanan;
    int harga;

    public Pesanan(int a, String b, int d){
        kodePesanan = a;
        NamaPesanan = b;
        harga = d;
    }

    public void tampil(){
        System.out.println(kodePesanan+"\t"+NamaPesanan+"\t"+ harga);
    }
}
