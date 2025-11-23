class Produk {
    // Atribut private untuk enkapsulasi
    private String kodeProduk;
    private String namaProduk;
    private double harga;
    private int stok;

    // Constructor berparameter
    public Produk(String kodeProduk, String namaProduk, double harga, int stok) {
        this.kodeProduk = kodeProduk;
        this.namaProduk = namaProduk;
        this.harga = harga;
        this.stok = stok;
    }

    // Getter dan Setter untuk enkapsulasi
    public String getKodeProduk() {
        return kodeProduk;
    }

    public void setKodeProduk(String kodeProduk) {
        this.kodeProduk = kodeProduk;
    }

    public String getNamaProduk() {
        return namaProduk;
    }

    public void setNamaProduk(String namaProduk) {
        this.namaProduk = namaProduk;
    }

    public double getHarga() {
        return harga;
    }

    public void setHarga(double harga) {
        this.harga = harga;
    }

    public int getStok() {
        return stok;
    }

    public void setStok(int stok) {
        this.stok = stok;
    }

    // Method 1: Mengurangi stok saat terjadi pembelian
    public boolean kurangiStok(int jumlah) {
        if (stok >= jumlah) {
            stok -= jumlah;
            return true;
        }
        return false;
    }

    // Method 2: Menambah stok produk
    public void tambahStok(int jumlah) {
        stok += jumlah;
    }

    // Method untuk menampilkan info produk (akan di-override di subclass)
    public String getInfo() {
        return String.format("Kode: %s | Nama: %s | Harga: Rp%.2f | Stok: %d", 
                             kodeProduk, namaProduk, harga, stok);
    }
}