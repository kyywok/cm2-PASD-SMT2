import java.util.Scanner;

public class main04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        dllAntrian04 antrian = new dllAntrian04();
        dllPesanan04 pesanan = new dllPesanan04();

        int pilihan;

        do {
            System.out.println("\n------------------------------");
            System.out.println("  SISTEM ANTRIAN ROYAL DELISH");
            System.out.println("------------------------------");
            System.out.println("1. Tambah Antrian");
            System.out.println("2. Cetak Antrian");
            System.out.println("3. Hapus Antrian dan Pesan");
            System.out.println("4. Laporan Pesanan");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu : ");
            pilihan = sc.nextInt();
            sc.nextLine();

            switch (pilihan) {

                case 1:
                    System.out.print("Nama Pembeli : ");
                    String nama = sc.nextLine();
                    System.out.print("No HP        : ");
                    String noHp = sc.nextLine();
                    antrian.tambahAntrian(nama, noHp);
                    break;

                case 2:
                    antrian.cetakAntrian();
                    break;

                case 3:
                    if (antrian.isEmpty()) {
                        System.out.println("Antrian kosong, tidak ada yang bisa dihapus.");
                        break;
                    }
                    antrian.cetakAntrian();
                    System.out.print("\nMasukkan nomor antrian yang akan dipanggil: ");
                    int noAntrian = sc.nextInt();
                    sc.nextLine();

                    pembeli04 pembeliDipanggil = antrian.hapusAntrian(noAntrian);

                    if (pembeliDipanggil != null) {
                        System.out.println("\n>> " + pembeliDipanggil.namaPembeli + " silakan memesan.");
                        System.out.print("Kode Pesanan  : ");
                        int kode = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Nama Pesanan  : ");
                        String namaMakanan = sc.nextLine();
                        System.out.print("Harga         : ");
                        int harga = sc.nextInt();
                        sc.nextLine();

                        pesanan.tambahPesanan(kode, namaMakanan, harga);
                        System.out.println(pembeliDipanggil.namaPembeli + " telah memesan " + namaMakanan);
                    }
                    break;

                case 4:
                    pesanan.cetakLaporan();
                    break;

                case 0:
                    System.out.println("Terima kasih. Program selesai.");
                    break;

                default:
                    System.out.println("Pilihan tidak valid.");
            }

        } while (pilihan != 0);
    }
}