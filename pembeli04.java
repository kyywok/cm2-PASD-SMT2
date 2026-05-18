public class pembeli04 {
    int nomorAntrian;
    String namaPembeli;
    String noHp;
    pembeli04 prev;
    pembeli04 next;

    public pembeli04(String namaPembeli, String noHp) {
        this.namaPembeli = namaPembeli;
        this.noHp = noHp;
        this.prev = null;
        this.next = null;
    }
}