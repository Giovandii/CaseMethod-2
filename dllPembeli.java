public class dllPembeli {
    
    nodePembeli head;
    nodePembeli tail;

    public dllPembeli(){
        head = null;
        tail = null;
    }

    public boolean isEmpty(){
       return head == null;
    }

    public void addAntrian(pembeli data){
        int nomorAntrian;
        if (isEmpty()) {
            nomorAntrian = 1;
        }else{
            nomorAntrian = tail.nomorAntri +1;
        }

        nodePembeli newNode = new nodePembeli(data, nomorAntrian);
        if (isEmpty()) {
            head = tail = newNode;
        }else{
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
        System.out.println("Antrian berhasil ditambahkan dengan nomor: "+newNode.nomorAntri);
    }

    public void print(){
        if (isEmpty()) {
            System.out.println("Antrian Masih Kosong");
            return;
        }
        nodePembeli current = head;

        System.out.println("==============================");
        System.out.println("DAFTAR ANTRIAN PEMBELI");
        System.out.println("==============================");

        while (current != null) {
            System.out.printf("%-10s %-20s %-15s\n","Nomor Antrian","Nama Pembeli","No Hp");
            System.out.printf("%-15s %-20s %-10s\n", current.nomorAntri, current.data.namaPembeli, current.data.NoHP);
            System.out.println("");
            current = current.next;
        }
    }

    public nodePembeli removeAntrian(){
        if (isEmpty()) {
            System.out.println("Antrian masih kosong");
        }

        nodePembeli removed = head;

        if (head == tail) {
            head = tail = null;
        }else{
            head = head.next;
            head.prev = null;
        }
        return removed;
    }
}
