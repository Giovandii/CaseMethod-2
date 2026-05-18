public class dllPesanan {
    nodePesanan head;
    nodePesanan tail;

    public dllPesanan(){
        head = null;
        tail = null;
    }

    public boolean isEmpty(){
        return head == null;
    }

    public void addPesanan(Pesanan data, pembeli daata){
        nodePesanan newNode = new nodePesanan(data);

        if (isEmpty()) {
            head = tail = newNode;
        }
        else{
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
        System.out.println(daata.namaPembeli+" Telah Memesan "+data.NamaPesanan);
    }

    public void sorting(){
        if (head == null) {
            return;
        }
        boolean tukar;

        do {
         tukar = false;
         nodePesanan current = head;
         
         while (current.next != null) {
            if (current.data.NamaPesanan.compareToIgnoreCase(current.next.data.NamaPesanan)>0) {
                Pesanan temp = current.data;
                current.data = current.next.data;
                current.next.data = temp;

                tukar = true;
            }
            current = current.next;
         }
        }while (tukar);
    }
    public void tampilPesanan(){
        if (isEmpty()) {
            System.out.println("Belum ada Pesanan");
            return;
        }
        sorting();
        nodePesanan current = head;

        System.out.println("========================================");
        System.out.println("LAPORAN PEASANAN");
        System.out.println("========================================");
        System.out.printf("%-5s %-15s %-5s\n", "Kode", "Nama Pesanan", "Harga");

        while (current != null) {
            current.data.tampil();
            current = current.next;
        }
    }
}
