public class nodePembeli {
    pembeli data;
    int nomorAntri;
    nodePembeli prev;
    nodePembeli next;

    public nodePembeli(pembeli data, int nomorAntri){
        this.nomorAntri = nomorAntri;
        this.data = data;
        this.next = null;
        this.prev = null;
    }
}
