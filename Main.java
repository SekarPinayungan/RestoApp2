import java.text.DecimalFormat; 
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {

    static Menu[] daftarMenu = new Menu[20]; 
    static int jumlahMenu = 0;
    static Scanner input = new Scanner(System.in);
    static int hargaPromoTambahan = 0;
    static DecimalFormat df = new DecimalFormat("#,###");

    public static void main(String[] args) {

        // DATA MENU AWAL
        tambahMenuAwal();

        int pilihan;
        do {
            System.out.println("\n===== APLIKASI RESTORAN YARREU=====");
            System.out.println("1. Menu Pelanggan");
            System.out.println("2. Menu Pengelola");
            System.out.println("3. Keluar");
            System.out.print("Pilih: ");
            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 1:
                    menuPelanggan();
                    break;
                case 2:
                    menuPengelola();
                    break;
                case 3:
                    System.out.println("keluar");
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        } while (pilihan != 3);
    }

    // ================== DATA AWAL ==================
    public static void tambahMenuAwal() {
        daftarMenu[jumlahMenu++] = new Menu("Nasi Goreng", 25000, "Makanan");
        daftarMenu[jumlahMenu++] = new Menu("Ayam Bakar", 30000, "Makanan");
        daftarMenu[jumlahMenu++] = new Menu("Bakso", 15000, "Makanan");
        daftarMenu[jumlahMenu++] = new Menu("Sate Ayam", 20000, "Makanan");

        daftarMenu[jumlahMenu++] = new Menu("Es Teh", 5000, "Minuman");
        daftarMenu[jumlahMenu++] = new Menu("Es Jeruk", 7000, "Minuman");
        daftarMenu[jumlahMenu++] = new Menu("Jus Mangga", 12000, "Minuman");
        daftarMenu[jumlahMenu++] = new Menu("Air Mineral", 3000, "Minuman");
    }

    // ================== MENU PELANGGAN ==================
    public static void menuPelanggan() {
        String[] pesananNama = new String[50];
        int[] pesananJumlah = new int[50];
        int banyakPesanan = 0;

        while (true) {
            tampilkanMenu();

            System.out.print("\nMasukkan nama menu (atau 'selesai'): ");
            String pilih = input.nextLine();

            if (pilih.equalsIgnoreCase("selesai")) break;

            Menu menuDipilih = cariMenu(pilih);

            if (menuDipilih == null) {
                System.out.println("Menu tidak ditemukan. Coba lagi.");
                continue;
            }

            System.out.print("Jumlah: ");
            int jml = input.nextInt();
            input.nextLine();

            pesananNama[banyakPesanan] = menuDipilih.getNama();
            pesananJumlah[banyakPesanan] = jml;
            banyakPesanan++;
        }

        cetakStruk(pesananNama, pesananJumlah, banyakPesanan);
    }

    // ================== TAMPILKAN MENU BERDASARKAN KATEGORI ==================
    public static void tampilkanMenuKategori(String kategori) {
        System.out.println("\n--- " + kategori.toUpperCase() + " ---");
        for (int i = 0; i < jumlahMenu; i++) {
            if (daftarMenu[i].getKategori().equalsIgnoreCase(kategori)) {
                System.out.println((i+1) + ". " + daftarMenu[i].getNama() + " - Rp " + daftarMenu[i].getHarga());
            }
        }
    }

    // ================== METHOD PROMO BUY 1 GET 1 ==================
public static int promoBuy1Get1(boolean adaMinuman, int total) {
    if (total > 50000 && adaMinuman) {
        System.out.println("\n🎁 SELAMAT! Anda berhak promo BUY 1 GET 1 (Bonus: Es Teh)");
        System.out.print("Ambil promo? (y/n): ");
        String pilih = input.nextLine();

        if (pilih.equalsIgnoreCase("y")) {
            System.out.println("Silakan pilih minuman untuk promo:");
            tampilkanMenuKategori("Minuman");

            System.out.print("Masukkan nama minuman: ");
            String namaMinum = input.nextLine();

            Menu m = cariMenu(namaMinum);

            if (m != null && m.getKategori().equalsIgnoreCase("Minuman")) {
                System.out.println("Promo berhasil! Anda membeli: " + m.getNama());
                System.out.println("Bonus gratis: Es Teh");

                return m.getHarga(); // Harga minuman yang dibeli (Es Teh gratis)
            } else {
                System.out.println("Minuman tidak valid. Promo dibatalkan.");
            }
        } else {
            System.out.println("Promo tidak diambil.");
        }
    }
    return 0;
}


    // ================== CETAK STRUK ==================
    public static void cetakStruk(String[] nama, int[] jumlah, int banyak) {

    StringBuilder daftar = new StringBuilder();
    int total = 0;
    boolean adaMinuman = false;

    // Hitung pesanan
    for (int i = 0; i < banyak; i++) {
        Menu m = cariMenu(nama[i]);
        int subtotal = m.getHarga() * jumlah[i];
        daftar.append(String.format("%-20s x%-3d = Rp %s\n", 
                m.getNama(), jumlah[i], df.format(subtotal)));

        total += subtotal;

        if (m.getKategori().equalsIgnoreCase("Minuman")) {
            adaMinuman = true;
        }
    }

    // PROMO
    hargaPromoTambahan = promoBuy1Get1(adaMinuman, total);

    // Pajak 10%
    double pajak = total * 0.10;

    // Service
    double service = 20000;

    // Diskon
    double diskon = 0;
    if (total > 100000) {
        diskon = total * 0.10;
    }

    // Total akhir
    boolean ambilPromo = hargaPromoTambahan > 0;
    double totalAkhir = total + pajak + service - diskon + hargaPromoTambahan;


    // ==================== CETAK STRUK PROFESSIONAL ====================
    DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd.MM.yyyy - HH:mm:ss");

    System.out.println("\n\n=================== STRUK PEMBAYARAN ===================");
    System.out.println("RESTO YARREU");
    System.out.println("Jl. kita masih panjang no. 27, Purwakarta");
    System.out.println("Tanggal: " + dtf.format(LocalDateTime.now()));
    System.out.println("-------------------------------------------------------");
    System.out.println("Pesanan:");
    System.out.println(daftar.toString());
    System.out.println("-------------------------------------------------------");

    System.out.printf("%-25s : Rp %s%n", "Total Harga", df.format(total));
    System.out.printf("%-25s : Rp %s%n", "Pajak (10%)", df.format(pajak));
    System.out.printf("%-25s : Rp %s%n", "Biaya Service", df.format(service));
    System.out.printf("%-25s : Rp %s%n", "Diskon", df.format(diskon));

    if (ambilPromo) {
        System.out.printf("%-25s : Rp %s%n", "Minuman Promo", df.format(hargaPromoTambahan));
        System.out.printf("%-25s : %s%n", "Bonus Promo", "1 Es Teh Manis (Gratis)");
    }

    System.out.println("-------------------------------------------------------");
    System.out.printf("%-25s : Rp %s%n", "TOTAL BAYAR", df.format(totalAkhir));
    System.out.println("=======================================================");
    System.out.println("   TERIMA KASIH ATAS KUNJUNGAN ANDA!");
    System.out.println("=======================================================\n");
}

    // ================== MENU PENGELOLA ==================
    public static void menuPengelola() {
        int pilih;
        do {
            System.out.println("\n===== MENU PENGELOLA =====");
            System.out.println("1. Tampilkan Menu");
            System.out.println("2. Tambah Menu");
            System.out.println("3. Ubah Harga Menu");
            System.out.println("4. Hapus Menu");
            System.out.println("5. Kembali");
            System.out.print("Pilih: ");
            pilih = input.nextInt();
            input.nextLine();

            switch (pilih) {
                case 1: tampilkanMenu(); break;
                case 2: tambahMenuBaru(); break;
                case 3: ubahHarga(); break;
                case 4: hapusMenu(); break;
            }
        } while (pilih != 5);
    }

    // ================== TAMPILKAN MENU ==================
    public static void tampilkanMenu() {
        System.out.println("\n--- MAKANAN ---");
        for (int i = 0; i < jumlahMenu; i++) {
            if (daftarMenu[i].getKategori().equalsIgnoreCase("Makanan")) {
                System.out.println((i+1) + ". " + daftarMenu[i].getNama() + " - Rp " + daftarMenu[i].getHarga());
            }
        }

        System.out.println("\n--- MINUMAN ---");
        for (int i = 0; i < jumlahMenu; i++) {
            if (daftarMenu[i].getKategori().equalsIgnoreCase("Minuman")) {
                System.out.println((i+1) + ". " + daftarMenu[i].getNama() + " - Rp " + daftarMenu[i].getHarga());
            }
        }
    }

    // ================== TAMBAH MENU ==================
    public static void tambahMenuBaru() {
        System.out.print("Nama menu: ");
        String nama = input.nextLine();

        System.out.print("Harga: ");
        int harga = input.nextInt();
        input.nextLine();

        System.out.print("Kategori (Makanan/Minuman): ");
        String kategori = input.nextLine();

        daftarMenu[jumlahMenu++] = new Menu(nama, harga, kategori);
        System.out.println("Menu berhasil ditambahkan!");
    }

    // ================== UBAH HARGA ==================
    public static void ubahHarga() {
        tampilkanMenu();
        System.out.print("Masukkan nomor menu: ");
        int nomor = input.nextInt();
        input.nextLine();

        if (nomor < 1 || nomor > jumlahMenu) {
            System.out.println("Nomor tidak valid.");
            return;
        }

        Menu m = daftarMenu[nomor - 1];

        System.out.println("Ubah harga untuk " + m.getNama());
        System.out.print("Harga baru: ");
        int hargaBaru = input.nextInt();
        input.nextLine();

        System.out.print("Konfirmasi ubah? (Ya/Tidak): ");
        String confirm = input.nextLine();

        if (confirm.equalsIgnoreCase("Ya")) {
            m.setHarga(hargaBaru);
            System.out.println("Harga berhasil diubah!");
        } else {
            System.out.println("Perubahan dibatalkan.");
        }
    }

    // ================== HAPUS MENU ==================
    public static void hapusMenu() {
        tampilkanMenu();
        System.out.print("Masukkan nomor menu yang akan dihapus: ");
        int nomor = input.nextInt();
        input.nextLine();

        if (nomor < 1 || nomor > jumlahMenu) {
            System.out.println("Nomor tidak valid.");
            return;
        }

        System.out.print("Yakin ingin menghapus? (Ya/Tidak): ");
        String confirm = input.nextLine();

        if (confirm.equalsIgnoreCase("Ya")) {
            for (int i = nomor - 1; i < jumlahMenu-1; i++) {
                daftarMenu[i] = daftarMenu[i+1];
            }
            jumlahMenu--;
            System.out.println("Menu berhasil dihapus!");
        } else {
            System.out.println("Penghapusan dibatalkan.");
        }
    }

    // ================== CARI MENU ==================
    public static Menu cariMenu(String nama) {
        for (int i = 0; i < jumlahMenu; i++) {
            if (daftarMenu[i].getNama().equalsIgnoreCase(nama)) {
                return daftarMenu[i];
            }
        }
        return null;
    }
}
