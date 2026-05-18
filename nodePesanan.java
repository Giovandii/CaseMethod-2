public class nodePesanan {
    Pesanan data;
    nodePesanan next;
    nodePesanan prev;

    public nodePesanan(Pesanan data){
        this.data = data;
        this.next = null;
        this.prev = null;
    }
}
