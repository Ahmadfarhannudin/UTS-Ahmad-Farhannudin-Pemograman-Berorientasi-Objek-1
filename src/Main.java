
import java.util.ArrayList;
import java.util.Scanner;

// ========== CLASS MAIN ==========
/**
 * Class Main untuk menjalankan aplikasi
 */
public class Main {
    // ArrayList untuk menyimpan semua produk dan transaksi
    private static ArrayList<Produk> daftarProduk = new ArrayList<>();
    private static ArrayList<Transaksi> daftarTransaksi = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Inisialisasi data awal untuk demo
        inisialisasiData();
        
        boolean running = true;
        
        while (running) {
            tampilkanMenu();
            int pilihan = inputAngka("Pilih menu: ");
            
            switch (pilihan) {
                case 1:
                    tambahProduk();
                    break;
                case 2:
                    tampilkanSemuaProduk();
                    break;
                case 3:
                    cariProduk();
                    break;
                case 4:
                    ubahProduk();
                    break;
                case 5:
                    cekStatusProduk();
                    break;
                case 6:
                    buatTransaksi();
                    break;
                case 7:
                    tampilkanTransaksi();
                    break;
                case 8:
                    System.out.println("\nTerima kasih telah menggunakan aplikasi!");
                    running = false;
                    break;
                default:
                    System.out.println("\nPilihan tidak valid!");
            }
        }
        
        scanner.close();
    }

    // Method untuk menampilkan menu utama
    private static void tampilkanMenu() {
        System.out.println("\n==========================================");
        System.out.println("   APLIKASI KATALOG PRODUK TOKO");
        System.out.println("==========================================");
        System.out.println("1. Tambah Produk");
        System.out.println("2. Tampilkan Semua Produk");
        System.out.println("3. Cari Produk");
        System.out.println("4. Ubah Data Produk");
        System.out.println("5. Cek Status Produk");
        System.out.println("6. Buat Transaksi Pembelian");
        System.out.println("7. Tampilkan Riwayat Transaksi");
        System.out.println("8. Keluar");
        System.out.println("==========================================");
    }

    // Method untuk menambah produk baru
    private static void tambahProduk() {
        System.out.println("\n=== TAMBAH PRODUK BARU ===");
        System.out.println("Jenis Produk:");
        System.out.println("1. Elektronik");
        System.out.println("2. Pakaian");
        
        int jenis = inputAngka("Pilih jenis produk: ");
        
        System.out.print("Kode Produk: ");
        String kode = scanner.nextLine();
        System.out.print("Nama Produk: ");
        String nama = scanner.nextLine();
        double harga = inputDouble("Harga: Rp");
        int stok = inputAngka("Stok: ");
        
        if (jenis == 1) {
            // Input untuk Produk Elektronik
            System.out.print("Merek: ");
            String merek = scanner.nextLine();
            System.out.print("Garansi (contoh: 1 tahun): ");
            String garansi = scanner.nextLine();
            int daya = inputAngka("Daya (Watt): ");
            
            ProdukElektronik produk = new ProdukElektronik(kode, nama, harga, stok, 
                                                           garansi, daya, merek);
            daftarProduk.add(produk);
            System.out.println("\n✓ Produk Elektronik berhasil ditambahkan!");
            
        } else if (jenis == 2) {
            // Input untuk Produk Pakaian
            System.out.print("Ukuran (S/M/L/XL): ");
            String ukuran = scanner.nextLine();
            System.out.print("Bahan: ");
            String bahan = scanner.nextLine();
            System.out.print("Warna: ");
            String warna = scanner.nextLine();
            
            ProdukPakaian produk = new ProdukPakaian(kode, nama, harga, stok, 
                                                     ukuran, bahan, warna);
            daftarProduk.add(produk);
            System.out.println("\n✓ Produk Pakaian berhasil ditambahkan!");
            
        } else {
            System.out.println("\n✗ Jenis produk tidak valid!");
        }
    }

    // Method untuk menampilkan semua produk
    private static void tampilkanSemuaProduk() {
        System.out.println("\n=== DAFTAR SEMUA PRODUK ===");
        
        if (daftarProduk.isEmpty()) {
            System.out.println("Belum ada produk tersedia.");
            return;
        }
        
        // Tampilkan Produk Elektronik dalam tabel
        System.out.println("\n>> PRODUK ELEKTRONIK");
        System.out.println("+--------+----------------------+-------------+------+------------+---------+-----------+");
        System.out.println("| Kode   | Nama Produk          | Harga       | Stok | Merek      | Garansi | Daya (W)  |");
        System.out.println("+--------+----------------------+-------------+------+------------+---------+-----------+");
        
        boolean adaElektronik = false;
        for (Produk p : daftarProduk) {
            if (p instanceof ProdukElektronik) {
                ProdukElektronik pe = (ProdukElektronik) p;
                System.out.printf("| %-6s | %-20s | Rp%9.0f | %4d | %-10s | %-7s | %9d |\n",
                    pe.getKodeProduk(),
                    pe.getNamaProduk().length() > 20 ? pe.getNamaProduk().substring(0, 20) : pe.getNamaProduk(),
                    pe.getHarga(),
                    pe.getStok(),
                    pe.getMerek().length() > 10 ? pe.getMerek().substring(0, 10) : pe.getMerek(),
                    pe.getGaransi().length() > 7 ? pe.getGaransi().substring(0, 7) : pe.getGaransi(),
                    pe.getDayaWatt());
                adaElektronik = true;
            }
        }
        
        if (!adaElektronik) {
            System.out.println("|                           Tidak ada produk elektronik                               |");
        }
        System.out.println("+--------+----------------------+-------------+------+------------+---------+-----------+");
        
        // Tampilkan Produk Pakaian dalam tabel
        System.out.println("\n>> PRODUK PAKAIAN");
        System.out.println("+--------+----------------------+-------------+------+--------+------------+-----------+");
        System.out.println("| Kode   | Nama Produk          | Harga       | Stok | Ukuran | Bahan      | Warna     |");
        System.out.println("+--------+----------------------+-------------+------+--------+------------+-----------+");
        
        boolean adaPakaian = false;
        for (Produk p : daftarProduk) {
            if (p instanceof ProdukPakaian) {
                ProdukPakaian pp = (ProdukPakaian) p;
                System.out.printf("| %-6s | %-20s | Rp%9.0f | %4d | %-6s | %-10s | %-9s |\n",
                    pp.getKodeProduk(),
                    pp.getNamaProduk().length() > 20 ? pp.getNamaProduk().substring(0, 20) : pp.getNamaProduk(),
                    pp.getHarga(),
                    pp.getStok(),
                    pp.getUkuran(),
                    pp.getBahan().length() > 10 ? pp.getBahan().substring(0, 10) : pp.getBahan(),
                    pp.getWarna().length() > 9 ? pp.getWarna().substring(0, 9) : pp.getWarna());
                adaPakaian = true;
            }
        }
        
        if (!adaPakaian) {
            System.out.println("|                         Tidak ada produk pakaian                                    |");
        }
        System.out.println("+--------+----------------------+-------------+------+--------+------------+-----------+");
    }

    // Method untuk mencari produk berdasarkan kode
    private static void cariProduk() {
        System.out.println("\n=== CARI PRODUK ===");
        System.out.print("Masukkan kode produk: ");
        String kode = scanner.nextLine();
        
        Produk produk = cariProdukByKode(kode);
        
        if (produk == null) {
            System.out.println("\n✗ Produk tidak ditemukan!");
            return;
        }
        
        System.out.println("\n✓ PRODUK DITEMUKAN");
        
        // Tampilkan dalam format tabel sesuai jenis produk
        if (produk instanceof ProdukElektronik) {
            ProdukElektronik pe = (ProdukElektronik) produk;
            
            System.out.println("\n>> PRODUK ELEKTRONIK");
            System.out.println("+--------+----------------------+-------------+------+------------+---------+-----------+");
            System.out.println("| Kode   | Nama Produk          | Harga       | Stok | Merek      | Garansi | Daya (W)  |");
            System.out.println("+--------+----------------------+-------------+------+------------+---------+-----------+");
            System.out.printf("| %-6s | %-20s | Rp%9.0f | %4d | %-10s | %-7s | %9d |\n",
                pe.getKodeProduk(),
                pe.getNamaProduk().length() > 20 ? pe.getNamaProduk().substring(0, 20) : pe.getNamaProduk(),
                pe.getHarga(),
                pe.getStok(),
                pe.getMerek().length() > 10 ? pe.getMerek().substring(0, 10) : pe.getMerek(),
                pe.getGaransi().length() > 7 ? pe.getGaransi().substring(0, 7) : pe.getGaransi(),
                pe.getDayaWatt());
            System.out.println("+--------+----------------------+-------------+------+------------+---------+-----------+");
            
        } else if (produk instanceof ProdukPakaian) {
            ProdukPakaian pp = (ProdukPakaian) produk;
            
            System.out.println("\n>> PRODUK PAKAIAN");
            System.out.println("+--------+----------------------+-------------+------+--------+------------+-----------+");
            System.out.println("| Kode   | Nama Produk          | Harga       | Stok | Ukuran | Bahan      | Warna     |");
            System.out.println("+--------+----------------------+-------------+------+--------+------------+-----------+");
            System.out.printf("| %-6s | %-20s | Rp%9.0f | %4d | %-6s | %-10s | %-9s |\n",
                pp.getKodeProduk(),
                pp.getNamaProduk().length() > 20 ? pp.getNamaProduk().substring(0, 20) : pp.getNamaProduk(),
                pp.getHarga(),
                pp.getStok(),
                pp.getUkuran(),
                pp.getBahan().length() > 10 ? pp.getBahan().substring(0, 10) : pp.getBahan(),
                pp.getWarna().length() > 9 ? pp.getWarna().substring(0, 9) : pp.getWarna());
            System.out.println("+--------+----------------------+-------------+------+--------+------------+-----------+");
        }
    }


    // Method helper untuk mencari produk berdasarkan kode
    private static Produk cariProdukByKode(String kode) {
        for (Produk p : daftarProduk) {
            if (p.getKodeProduk().equalsIgnoreCase(kode)) {
                return p;
            }
        }
        return null;
    }

    // Method untuk mengubah data produk
    private static void ubahProduk() {
        System.out.println("\n=== UBAH DATA PRODUK ===");
        System.out.print("Masukkan kode produk yang akan diubah: ");
        String kode = scanner.nextLine();
        
        Produk produk = cariProdukByKode(kode);
        
        if (produk == null) {
            System.out.println("\n✗ Produk tidak ditemukan!");
            return;
        }
        
        System.out.println("\n✓ PRODUK DITEMUKAN");
        
        // Tampilkan data saat ini dalam tabel
        if (produk instanceof ProdukElektronik) {
            ProdukElektronik pe = (ProdukElektronik) produk;
            
            System.out.println("\n>> DATA PRODUK ELEKTRONIK SAAT INI");
            System.out.println("+--------+----------------------+-------------+------+------------+---------+-----------+");
            System.out.println("| Kode   | Nama Produk          | Harga       | Stok | Merek      | Garansi | Daya (W)  |");
            System.out.println("+--------+----------------------+-------------+------+------------+---------+-----------+");
            System.out.printf("| %-6s | %-20s | Rp%9.0f | %4d | %-10s | %-7s | %9d |\n",
                pe.getKodeProduk(),
                pe.getNamaProduk().length() > 20 ? pe.getNamaProduk().substring(0, 20) : pe.getNamaProduk(),
                pe.getHarga(),
                pe.getStok(),
                pe.getMerek().length() > 10 ? pe.getMerek().substring(0, 10) : pe.getMerek(),
                pe.getGaransi().length() > 7 ? pe.getGaransi().substring(0, 7) : pe.getGaransi(),
                pe.getDayaWatt());
            System.out.println("+--------+----------------------+-------------+------+------------+---------+-----------+");
            
        } else if (produk instanceof ProdukPakaian) {
            ProdukPakaian pp = (ProdukPakaian) produk;
            
            System.out.println("\n>> DATA PRODUK PAKAIAN SAAT INI");
            System.out.println("+--------+----------------------+-------------+------+--------+------------+-----------+");
            System.out.println("| Kode   | Nama Produk          | Harga       | Stok | Ukuran | Bahan      | Warna     |");
            System.out.println("+--------+----------------------+-------------+------+--------+------------+-----------+");
            System.out.printf("| %-6s | %-20s | Rp%9.0f | %4d | %-6s | %-10s | %-9s |\n",
                pp.getKodeProduk(),
                pp.getNamaProduk().length() > 20 ? pp.getNamaProduk().substring(0, 20) : pp.getNamaProduk(),
                pp.getHarga(),
                pp.getStok(),
                pp.getUkuran(),
                pp.getBahan().length() > 10 ? pp.getBahan().substring(0, 10) : pp.getBahan(),
                pp.getWarna().length() > 9 ? pp.getWarna().substring(0, 9) : pp.getWarna());
            System.out.println("+--------+----------------------+-------------+------+--------+------------+-----------+");
        }
        
        // Menu pilihan ubah data
        System.out.println("\nPilih data yang akan diubah:");
        System.out.println("1. Nama Produk");
        System.out.println("2. Harga");
        System.out.println("3. Tambah Stok");
        
        int pilihan = inputAngka("Pilihan: ");
        
        switch (pilihan) {
            case 1:
                System.out.print("Nama baru: ");
                String namaBaru = scanner.nextLine();
                produk.setNamaProduk(namaBaru);
                System.out.println("\n✓ Nama produk berhasil diubah!");
                break;
            case 2:
                double hargaBaru = inputDouble("Harga baru: Rp");
                produk.setHarga(hargaBaru);
                System.out.println("\n✓ Harga berhasil diubah!");
                break;
            case 3:
                int tambahStok = inputAngka("Jumlah stok yang ditambahkan: ");
                produk.tambahStok(tambahStok);
                System.out.println("\n✓ Stok berhasil ditambahkan!");
                break;
            default:
                System.out.println("\n✗ Pilihan tidak valid!");
                return;
        }
        
        // Tampilkan data setelah diubah dalam tabel
        System.out.println("\n>> DATA SETELAH DIUBAH");
        
        if (produk instanceof ProdukElektronik) {
            ProdukElektronik pe = (ProdukElektronik) produk;
            
            System.out.println("+--------+----------------------+-------------+------+------------+---------+-----------+");
            System.out.println("| Kode   | Nama Produk          | Harga       | Stok | Merek      | Garansi | Daya (W)  |");
            System.out.println("+--------+----------------------+-------------+------+------------+---------+-----------+");
            System.out.printf("| %-6s | %-20s | Rp%9.0f | %4d | %-10s | %-7s | %9d |\n",
                pe.getKodeProduk(),
                pe.getNamaProduk().length() > 20 ? pe.getNamaProduk().substring(0, 20) : pe.getNamaProduk(),
                pe.getHarga(),
                pe.getStok(),
                pe.getMerek().length() > 10 ? pe.getMerek().substring(0, 10) : pe.getMerek(),
                pe.getGaransi().length() > 7 ? pe.getGaransi().substring(0, 7) : pe.getGaransi(),
                pe.getDayaWatt());
            System.out.println("+--------+----------------------+-------------+------+------------+---------+-----------+");
            
        } else if (produk instanceof ProdukPakaian) {
            ProdukPakaian pp = (ProdukPakaian) produk;
            
            System.out.println("+--------+----------------------+-------------+------+--------+------------+-----------+");
            System.out.println("| Kode   | Nama Produk          | Harga       | Stok | Ukuran | Bahan      | Warna     |");
            System.out.println("+--------+----------------------+-------------+------+--------+------------+-----------+");
            System.out.printf("| %-6s | %-20s | Rp%9.0f | %4d | %-6s | %-10s | %-9s |\n",
                pp.getKodeProduk(),
                pp.getNamaProduk().length() > 20 ? pp.getNamaProduk().substring(0, 20) : pp.getNamaProduk(),
                pp.getHarga(),
                pp.getStok(),
                pp.getUkuran(),
                pp.getBahan().length() > 10 ? pp.getBahan().substring(0, 10) : pp.getBahan(),
                pp.getWarna().length() > 9 ? pp.getWarna().substring(0, 9) : pp.getWarna());
            System.out.println("+--------+----------------------+-------------+------+--------+------------+-----------+");
        }
    }

    // Method untuk mengecek status produk
    private static void cekStatusProduk() {
        System.out.println("\n=== CEK STATUS PRODUK ===");
        System.out.print("Masukkan kode produk: ");
        String kode = scanner.nextLine();
        
        Produk produk = cariProdukByKode(kode);
        
        if (produk == null) {
            System.out.println("\n✗ Produk tidak ditemukan!");
            return;
        }
        
        // Header tabel
        System.out.println("\n+----------------------+-----------------------------------------------+");
        System.out.println("|      INFORMASI       |                    DETAIL                     |");
        System.out.println("+----------------------+-----------------------------------------------+");
        
        // Informasi umum produk
        System.out.printf("| %-20s | %-45s |\n", "Kode Produk", produk.getKodeProduk());
        System.out.printf("| %-20s | %-45s |\n", "Nama Produk", produk.getNamaProduk());
        System.out.printf("| %-20s | Rp %-42.0f |\n", "Harga", produk.getHarga());
        System.out.printf("| %-20s | %-45d |\n", "Stok Tersedia", produk.getStok());
        
        // Status stok dengan indikator
        String statusStok;
        if (produk.getStok() == 0) {
            statusStok = "✗ HABIS";
        } else if (produk.getStok() < 5) {
            statusStok = "⚠ STOK MENIPIS (Segera restok!)";
        } else {
            statusStok = "✓ TERSEDIA";
        }
        System.out.printf("| %-20s | %-45s |\n", "Status Stok", statusStok);
        
        System.out.println("+----------------------+-----------------------------------------------+");
        
        // Informasi khusus berdasarkan jenis produk
        if (produk instanceof ProdukElektronik) {
            ProdukElektronik pe = (ProdukElektronik) produk;
            
            System.out.println("|             INFORMASI KHUSUS PRODUK ELEKTRONIK                     |");
            System.out.println("+----------------------+-----------------------------------------------+");
            System.out.printf("| %-20s | %-45s |\n", "Merek", pe.getMerek());
            System.out.printf("| %-20s | %-45s |\n", "Garansi", pe.getGaransi());
            
            String statusGaransi = pe.cekGaransiAktif() ? "✓ AKTIF" : "✗ HABIS";
            System.out.printf("| %-20s | %-45s |\n", "Status Garansi", statusGaransi);
            
            System.out.printf("| %-20s | %-43d W |\n", "Daya Listrik", pe.getDayaWatt());
            
            double biayaListrik = pe.hitungBiayaListrik(1444);
            System.out.printf("| %-20s | Rp %-39.0f |\n", "Biaya Listrik/Bulan", biayaListrik);
            System.out.printf("| %-20s | %-45s |\n", "", "(asumsi 8 jam/hari, tarif Rp1.444/kWh)");
            
            System.out.println("+----------------------+-----------------------------------------------+");
            
        } else if (produk instanceof ProdukPakaian) {
            ProdukPakaian pp = (ProdukPakaian) produk;
            
            System.out.println("|              INFORMASI KHUSUS PRODUK PAKAIAN                       |");
            System.out.println("+----------------------+-----------------------------------------------+");
            System.out.printf("| %-20s | %-45s |\n", "Ukuran", pp.getUkuran());
            System.out.printf("| %-20s | %-45s |\n", "Bahan", pp.getBahan());
            System.out.printf("| %-20s | %-45s |\n", "Warna", pp.getWarna());
            System.out.println("+----------------------+-----------------------------------------------+");
            System.out.println("|                   REKOMENDASI PERAWATAN                            |");
            System.out.println("+--------------------------------------------------------------------+");
            
            String rekomendasi = pp.rekomendasiPerawatan();
            // Wrap text jika terlalu panjang
            if (rekomendasi.length() > 66) {
                String[] words = rekomendasi.split(" ");
                StringBuilder line = new StringBuilder("| ");
                for (String word : words) {
                    if (line.length() + word.length() > 66) {
                        System.out.printf("%-68s |\n", line.toString());
                        line = new StringBuilder("| " + word + " ");
                    } else {
                        line.append(word).append(" ");
                    }
                }
                if (line.length() > 2) {
                    System.out.printf("%-68s |\n", line.toString());
                }
            } else {
                System.out.printf("| %-66s |\n", rekomendasi);
            }
            
            System.out.println("+--------------------------------------------------------------------+");
        }
    }

    // Method untuk membuat transaksi pembelian
    private static void buatTransaksi() {
        System.out.println("\n=== BUAT TRANSAKSI PEMBELIAN ===");
        
        String kodeTransaksi = "TRX" + System.currentTimeMillis();
        System.out.print("Tanggal transaksi (contoh: 23-11-2025): ");
        String tanggal = scanner.nextLine();
        
        Transaksi transaksi = new Transaksi(kodeTransaksi, tanggal);
        
        boolean tambahLagi = true;
        
        while (tambahLagi) {
            System.out.print("\nKode produk yang dibeli: ");
            String kode = scanner.nextLine();
            
            Produk produk = cariProdukByKode(kode);
            
            if (produk == null) {
                System.out.println("✗ Produk tidak ditemukan!");
                continue;
            }
            
            System.out.println("Produk: " + produk.getNamaProduk());
            System.out.println("Stok tersedia: " + produk.getStok());
            
            int jumlah = inputAngka("Jumlah beli: ");
            
            if (transaksi.tambahProduk(produk, jumlah)) {
                System.out.println("✓ Produk berhasil ditambahkan ke transaksi!");
            } else {
                System.out.println("✗ Stok tidak mencukupi!");
            }
            
            System.out.print("\nTambah produk lagi? (y/n): ");
            String jawab = scanner.nextLine();
            tambahLagi = jawab.equalsIgnoreCase("y");
        }
        
        daftarTransaksi.add(transaksi);
        transaksi.tampilkanDetail();
        System.out.println("✓ Transaksi berhasil disimpan!");
    }

    // Method untuk menampilkan riwayat transaksi
    private static void tampilkanTransaksi() {
        System.out.println("\n=== RIWAYAT TRANSAKSI ===");
        
        if (daftarTransaksi.isEmpty()) {
            System.out.println("Belum ada transaksi.");
            return;
        }
        
        // Tabel ringkasan transaksi
        System.out.println("\n>> RINGKASAN TRANSAKSI");
        System.out.println("+----------------+-------------+-------------+");
        System.out.println("| Kode Transaksi | Tanggal     | Total       |");
        System.out.println("+----------------+-------------+-------------+");
        
        for (Transaksi t : daftarTransaksi) {
            // Potong kode transaksi dengan aman
            String kodePendek = t.getKodeTransaksi();
            if (kodePendek.length() > 14) {
                kodePendek = kodePendek.substring(0, 14);
            }
            
            System.out.printf("| %-14s | %-11s | Rp%9.0f |\n",
                kodePendek,
                t.getTanggal(),
                t.getTotalHarga());
        }
        
        System.out.println("+----------------+-------------+-------------+");
        
        // Tampilkan detail jika user mau
        System.out.print("\nLihat detail transaksi? (y/n): ");
        String jawab = scanner.nextLine();
        
        if (jawab.equalsIgnoreCase("y")) {
            System.out.print("Masukkan nomor urut transaksi (1-" + daftarTransaksi.size() + "): ");
            try {
                int nomor = Integer.parseInt(scanner.nextLine());
                if (nomor > 0 && nomor <= daftarTransaksi.size()) {
                    daftarTransaksi.get(nomor - 1).tampilkanDetail();
                } else {
                    System.out.println("Nomor tidak valid!");
                }
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka!");
            }
        }
    }

    // Method helper untuk input angka dengan validasi
    private static int inputAngka(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int angka = Integer.parseInt(scanner.nextLine());
                return angka;
            } catch (NumberFormatException e) {
                System.out.println("✗ Input harus berupa angka!");
            }
        }
    }

    // Method helper untuk input double dengan validasi
    private static double inputDouble(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                double angka = Double.parseDouble(scanner.nextLine());
                return angka;
            } catch (NumberFormatException e) {
                System.out.println("✗ Input harus berupa angka!");
            }
        }
    }

    // Method untuk inisialisasi data awal (untuk demo)
    private static void inisialisasiData() {
        // Menambahkan beberapa produk elektronik
        daftarProduk.add(new ProdukElektronik("E001", "Kulkas 2 Pintu", 3500000, 5, 
                                              "2 tahun", 150, "Samsung"));
        daftarProduk.add(new ProdukElektronik("E002", "TV LED 43 inch", 4200000, 8, 
                                              "1 tahun", 100, "LG"));
        daftarProduk.add(new ProdukElektronik("E003", "Mesin Cuci", 2800000, 3, 
                                              "1 tahun", 350, "Sharp"));
        
        // Menambahkan beberapa produk pakaian
        daftarProduk.add(new ProdukPakaian("P001", "Kaos Polos Premium", 85000, 20, 
                                           "L", "Katun", "Hitam"));
        daftarProduk.add(new ProdukPakaian("P002", "Kemeja Formal", 175000, 15, 
                                           "M", "Polyester", "Putih"));
        daftarProduk.add(new ProdukPakaian("P003", "Jaket Hoodie", 250000, 10, 
                                           "XL", "Fleece", "Navy"));
    }
}