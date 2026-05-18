import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        dllPembeli antrian = new dllPembeli();
        dllPesanan dafpes = new dllPesanan();

        pembeli p1 = new pembeli("Ainra", "08224500000");
        pembeli p2 = new pembeli("Danra", "08224511111");
        pembeli p3 = new pembeli("Sanri", "08224522222");

        antrian.addAntrian(p1);
        antrian.addAntrian(p2);
        antrian.addAntrian(p3);

        int pilih;

        do {
           System.out.println("=========================================="); 
           System.out.println("SISTEM ANTRIAN ROYAL DELISH");
           System.out.println("=========================================="); 
           System.out.println("1. Tambah Antrian");
           System.out.println("2. Cetak Antrian");
           System.out.println("3. Hapus Antrian dan Pesan");
           System.out.println("4. Laporan Pesananan");
           System.out.println("0. Keluar");
           System.out.print("Pilih menu: ");
           pilih = sc.nextInt();
           sc.nextLine();

           switch (pilih) {
            case 1:
                System.out.print("Nama Pembeli  : ");
                String nama = sc.nextLine();
                System.out.print("No Hp   : ");
                String no = sc.nextLine();

                pembeli p = new pembeli(nama, no);

                antrian.addAntrian(p);
                break;

            case 2:
                antrian.print();
                break;
            
            case 3:
                nodePembeli dipanggil = antrian.removeAntrian();

                System.out.print("Kode Pesanan\t: ");
                int kode = sc.nextInt();
                sc.nextLine();
                System.out.print("Nama Pesanan\t: ");
                String napes = sc.nextLine();
                System.out.print("Harga\t: ");
                int harga = sc.nextInt();

                Pesanan pes = new Pesanan(kode, napes, harga);

                dafpes.addPesanan(pes, dipanggil.data);
                break;
            
            case 4:
                dafpes.tampilPesanan();
                break;

            case 0 :
                System.out.println("Program Selesai");
                break;
           
            default:
                System.out.println("Menu tidak tersedia");
                break;
           }
        } while (pilih !=0);
        sc.close();
    }
}
