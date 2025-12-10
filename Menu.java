public class Menu {
    String nama;
    int harga;
    String kategori;

    // constructor kelas menu
    public Menu(String nama, int harga, String kategori) {
        this.nama = nama;
        this.harga = harga;
        this.kategori = kategori;
    }

    //getter methods untuk mengakses nilai atribut
    public String getNama() { return nama; }
    public int getHarga() { return harga; }
    public String getKategori() { return kategori; }
    
    //getter tambahan untuk ubah harga
    public void setHarga(int hargaBaru) { this.harga = hargaBaru; }

    //method untuk display detail menu
    @Override
    public String toString() {
        return nama + " - Rp " + harga + " (" + kategori + ")";
    }

}

