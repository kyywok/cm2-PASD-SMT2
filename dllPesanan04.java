class dllPesanan04 {
    pesanan04 head;
    pesanan04 tail;

    public dllPesanan04() {
        head = null;
        tail = null;
    }

    public boolean isEmpty() {
        return head == null;
    }

    // tambah pesanan
    public void tambahPesanan(int kode, String nama, int harga) {
        pesanan04 baru = new pesanan04(kode, nama, harga);

        if (isEmpty()) {
            head = baru;
            tail = baru;
        } else {
            baru.prev = tail;
            tail.next = baru;
            tail = baru;
        }
    }

    // fitur 4
    public void cetakLaporan() {
        if (isEmpty()) {
            System.out.println("Belum ada pesanan masuk.");
            return;
        }

        boolean tukar;
        do {
            tukar = false;
            pesanan04 current = head;
            while (current != null && current.next != null) {
                if (current.namaPesanan.compareToIgnoreCase(current.next.namaPesanan) > 0) {
                    int tmpKode = current.kodePesanan;
                    String tmpNama = current.namaPesanan;
                    int tmpHarga = current.harga;

                    current.kodePesanan = current.next.kodePesanan;
                    current.namaPesanan = current.next.namaPesanan;
                    current.harga = current.next.harga;

                    current.next.kodePesanan = tmpKode;
                    current.next.namaPesanan = tmpNama;
                    current.next.harga = tmpHarga;

                    tukar = true;
                }
                current = current.next;
            }
        } while (tukar);

        System.out.println("-------------------------------");
        System.out.println("LAPORAN PESANAN (URUT NAMA PESANAN)");
        System.out.println("-------------------------------");
        System.out.printf("%-15s %-20s %-10s%n", "Kode Pesanan", "Nama Pesanan", "Harga");

        int total = 0;
        pesanan04 current = head;
        while (current != null) {
            System.out.printf("%-15d %-20s %-10d%n",
                    current.kodePesanan, current.namaPesanan, current.harga);
            total += current.harga;
            current = current.next;
        }
        System.out.println("--------------------------------------");
        System.out.println("Total Pendapatan : Rp " + total);
    }

}