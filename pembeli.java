public class pembeli{
    String namaPembeli;
    String NoHP;

    public pembeli(String b, String c){
        namaPembeli = b;
        NoHP = c;
    }

    public void tampil(){
        System.out.println("Nama Pembeli    : "+namaPembeli);
        System.out.println("No Hp           : "+NoHP);
    }
}