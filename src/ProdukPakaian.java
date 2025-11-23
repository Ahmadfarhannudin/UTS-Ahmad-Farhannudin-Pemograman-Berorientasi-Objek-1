// ========== SUBCLASS 2 ==========
/**
 * Class ProdukPakaian - extends dari Produk
 */
class ProdukPakaian extends Produk {
    // Atribut tambahan khusus untuk produk pakaian
    private String ukuran;
    private String bahan;
    private String warna;

    // Constructor berparameter
    public ProdukPakaian(String kodeProduk, String namaProduk, double harga, 
                        int stok, String ukuran, String bahan, String warna) {
        super(kodeProduk, namaProduk, harga, stok);
        this.ukuran = ukuran;
        this.bahan = bahan;
        this.warna = warna;
    }

    // Getter dan Setter
    public String getUkuran() {
        return ukuran;
    }

    public void setUkuran(String ukuran) {
        this.ukuran = ukuran;
    }

    public String getBahan() {
        return bahan;
    }

    public void setBahan(String bahan) {
        this.bahan = bahan;
    }

    public String getWarna() {
        return warna;
    }

    public void setWarna(String warna) {
        this.warna = warna;
    }

    // Method 1: Mengecek apakah ukuran tersedia
    public boolean cekUkuranTersedia(String ukuranDicari) {
        return this.ukuran.equalsIgnoreCase(ukuranDicari);
    }

    // Method 2: Memberikan rekomendasi perawatan berdasarkan bahan
    public String rekomendasiPerawatan() {
        switch (bahan.toLowerCase()) {
            case "katun":
                return "Cuci dengan air dingin, jangan gunakan pemutih";
            case "sutra":
                return "Dry clean only atau cuci tangan dengan lembut";
            case "polyester":
                return "Dapat dicuci dengan mesin, suhu rendah";
            default:
                return "Ikuti petunjuk pada label produk";
        }
    }

    // Override method getInfo
    @Override
    public String getInfo() {
        return super.getInfo() + String.format(" | Ukuran: %s | Bahan: %s | Warna: %s", 
                                               ukuran, bahan, warna);
    }
}
