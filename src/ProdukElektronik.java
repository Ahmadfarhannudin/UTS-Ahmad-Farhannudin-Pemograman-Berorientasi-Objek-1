// ========== SUBCLASS 1 ==========
/**
 * Class ProdukElektronik - extends dari Produk
 */
class ProdukElektronik extends Produk {
    // Atribut tambahan khusus untuk produk elektronik
    private String garansi;
    private int dayaWatt;
    private String merek;

    // Constructor berparameter
    public ProdukElektronik(String kodeProduk, String namaProduk, double harga, 
                           int stok, String garansi, int dayaWatt, String merek) {
        super(kodeProduk, namaProduk, harga, stok);
        this.garansi = garansi;
        this.dayaWatt = dayaWatt;
        this.merek = merek;
    }

    // Getter dan Setter
    public String getGaransi() {
        return garansi;
    }

    public void setGaransi(String garansi) {
        this.garansi = garansi;
    }

    public int getDayaWatt() {
        return dayaWatt;
    }

    public void setDayaWatt(int dayaWatt) {
        this.dayaWatt = dayaWatt;
    }

    public String getMerek() {
        return merek;
    }

    public void setMerek(String merek) {
        this.merek = merek;
    }

    // Method 1: Mengecek apakah garansi masih aktif
    public boolean cekGaransiAktif() {
        return !garansi.equalsIgnoreCase("habis");
    }

    // Method 2: Menghitung estimasi biaya listrik per bulan (asumsi 8 jam/hari)
    public double hitungBiayaListrik(double tarifPerKwh) {
        double kwh = (dayaWatt / 1000.0) * 8 * 30; // 8 jam/hari, 30 hari/bulan
        return kwh * tarifPerKwh;
    }

    // Override method getInfo
    @Override
    public String getInfo() {
        return super.getInfo() + String.format(" | Merek: %s | Garansi: %s | Daya: %dW", 
                                               merek, garansi, dayaWatt);
    }
}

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