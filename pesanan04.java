public class pesanan04 {
    int kodePesanan;
    String namaPesanan;
    int harga;
    pesanan04 prev;
    pesanan04 next;

    public pesanan04(int kodePesanan, String namaPesanan, int harga) {
        this.kodePesanan = kodePesanan;
        this.namaPesanan = namaPesanan;
        this.harga = harga;
        this.prev = null;
        this.next = null;
    }
}