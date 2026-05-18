class dllAntrian04 {
    pembeli04 head;
    pembeli04 tail;
    int nomor;

    public dllAntrian04() {
        head = null;
        tail = null;
        nomor = 0;
    }

    public boolean isEmpty() {
        return head == null;
    }

    // fitur 1
    public void tambahAntrian(String nama, String noHp) {
        nomor++;
        pembeli04 baru = new pembeli04(nama, noHp);
        baru.nomorAntrian = nomor;

        if (head == null) {
            head = baru;
            tail = baru;
        } else {
            baru.prev = tail;
            tail.next = baru;
            tail = baru;
        }
        System.out.println("Antrian berhasil ditambahkan dengan nomor: " + nomor);
    }

    // fitur 2
    public void cetakAntrian() {
        if (isEmpty()) {
            System.out.println("Antrian kosong.");
            return;
        }
        System.out.println("-------------------------------");
        System.out.println("Daftar Antrian Pembeli");
        System.out.println("-------------------------------");
        System.out.printf("%-15s %-15s %-15s%n", "No Antrian", "Nama", "No HP");

        pembeli04 current = head;
        while (current != null) {
            System.out.printf("%-15d %-15s %-15s%n", current.nomorAntrian, current.namaPembeli, current.noHp);
            current = current.next;
        }
    }

    // fitur 3
    public pembeli04 hapusAntrian(int nomorAntrian) {
        if (isEmpty()) {
            System.out.println("Antrian kosong.");
            return null;
        }

        pembeli04 current = head;
        while (current != null) {
            if (current.nomorAntrian == nomorAntrian) {
                if (current.prev != null) {
                    current.prev.next = current.next;
                } else {
                    head = current.next;
                }

                if (current.next != null) {
                    current.next.prev = current.prev;
                } else {
                    tail = current.prev;
                }

                current.prev = null;
                current.next = null;
                return current;
            }
            current = current.next;
        }

        System.out.println("Nomor antrian tidak ditemukan.");
        return null;
    }

}