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
