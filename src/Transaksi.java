
import java.util.ArrayList;

// ========== CLASS RELASI (COMPOSITION) ==========
/**
 * Class Transaksi - mengelola pembelian produk
 * Menggunakan Composition: Transaksi menciptakan dan mengelola daftar ItemTransaksi
 */
class Transaksi {
    // Atribut private
    private String kodeTransaksi;
    private String tanggal;
    private ArrayList<ItemTransaksi> daftarItem; // Composition: Transaksi memiliki ItemTransaksi
    private double totalHarga;

    // Inner class untuk menyimpan detail item dalam transaksi
    private class ItemTransaksi {
        private Produk produk;
        private int jumlah;

        public ItemTransaksi(Produk produk, int jumlah) {
            this.produk = produk;
            this.jumlah = jumlah;
        }

        public Produk getProduk() {
            return produk;
        }

        public int getJumlah() {
            return jumlah;
        }

        public double getSubtotal() {
            return produk.getHarga() * jumlah;
        }
    }

    // Constructor berparameter
    public Transaksi(String kodeTransaksi, String tanggal) {
        this.kodeTransaksi = kodeTransaksi;
        this.tanggal = tanggal;
        this.daftarItem = new ArrayList<>(); // Composition: dibuat di dalam constructor
        this.totalHarga = 0;
    }

    // Getter
    public String getKodeTransaksi() {
        return kodeTransaksi;
    }

    public String getTanggal() {
        return tanggal;
    }

    public double getTotalHarga() {
        return totalHarga;
    }

    // Method 1: Menambahkan produk ke transaksi
    public boolean tambahProduk(Produk produk, int jumlah) {
        if (produk.kurangiStok(jumlah)) {
            ItemTransaksi item = new ItemTransaksi(produk, jumlah);
            daftarItem.add(item);
            hitungTotal();
            return true;
        }
        return false;
    }

    // Method 2: Menghitung total harga transaksi
    private void hitungTotal() {
        totalHarga = 0;
        for (ItemTransaksi item : daftarItem) {
            totalHarga += item.getSubtotal();
        }
    }

    // Method tambahan: Menampilkan detail transaksi
    public void tampilkanDetail() {
        System.out.println("\n========== DETAIL TRANSAKSI ==========");
        System.out.println("Kode Transaksi: " + kodeTransaksi);
        System.out.println("Tanggal: " + tanggal);
        System.out.println("--------------------------------------");
        
        for (ItemTransaksi item : daftarItem) {
            System.out.printf("%s (x%d) - Rp%.2f\n", 
                            item.getProduk().getNamaProduk(), 
                            item.getJumlah(), 
                            item.getSubtotal());
        }
        
        System.out.println("--------------------------------------");
        System.out.printf("TOTAL: Rp%.2f\n", totalHarga);
        System.out.println("======================================\n");
    }
}
