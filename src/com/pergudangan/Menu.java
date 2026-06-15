package com.pergudangan;

import java.util.List;
import java.util.Scanner;

/**
 * Class Menu mengelola antarmuka CLI dan menghubungkan
 * input user dengan operasi BST dan MinHeap.
 *
 * BST key = Product ID (1001, 1002, 1003, ...)
 * MinHeap key = Double (urgency score)
 */
public class Menu {

    private BST<Integer, Product>    bst;
    private MinHeap<Double, Product> heap;
    private Scanner                  sc;
    private int                      idCounter;

    public Menu(BST<Integer, Product> bst,
                MinHeap<Double, Product> heap, int nextId) {
        this.bst       = bst;
        this.heap      = heap;
        this.sc        = new Scanner(System.in);
        this.idCounter = nextId;
    }

    public void run() {
        boolean running = true;
        while (running) {
            printMenu();
            System.out.print("Pilih menu: ");
            String input = sc.nextLine().trim();
            System.out.println();

            switch (input) {
                case "1": cariById(); break;
                case "2": hapusBarang(); break;
                case "3": cariByNama(); break;
                case "4": tampilSemua(); break;
                case "5": lihatStokMin(); break;
                case "6": alertStokMenipis(); break;
                case "7": topKStok(); break;
                case "8": insertBarang(); break;
                case "9": updateData(); break;
                case "10": updateStok(); break;
                case "0": running = false; printBye(); break;
                default:  System.out.println("Pilihan tidak valid.\n");
            }
            if (running) {
                System.out.println("\nTekan Enter untuk kembali ke menu...");
                sc.nextLine();
            }
        }
        sc.close();
    }

    private void printMenu() {
        System.out.println("-----------------------------------------------");
        System.out.println("   SISTEM PERGUDANGAN BST & MIN HEAP");
        System.out.println("-----------------------------------------------");
        System.out.println("OPERASI BST");
        System.out.println("  1. Cari barang by ID");
        System.out.println("  2. Hapus barang by ID");
        System.out.println("  3. Cari barang by nama");
        System.out.println("  4. Tampil semua barang");
        System.out.println("-----------------------------------------------");
        System.out.println("OPERASI MIN HEAP");
        System.out.println("  5. Lihat barang paling kritis");
        System.out.println("  6. Alert barang stok menipis");
        System.out.println("  7. Top-K barang paling kritis");
        System.out.println("-----------------------------------------------");
        System.out.println("OPERASI GABUNGAN");
        System.out.println("  8. Tambah barang baru");
        System.out.println("  9. Update data barang by ID");
        System.out.println("  10. Update stok barang");
        System.out.println("-----------------------------------------------");
        System.out.println("  0. Keluar");
        System.out.println("-----------------------------------------------");
    }

    private void printTableHeader() {
        System.out.println("=".repeat(112));
        System.out.printf("| %-5s | %-15s | %-20s | %-20s | %-6s | %-5s | %-8s | %-8s |%n",
                "ID", "Product ID", "Nama Produk", "Kategori",
                "Stok", "RL", "Score(%)", "Urgency");
        System.out.println("=".repeat(112));
    }

    private void printTableFooter() {
        System.out.println("=".repeat(112));
    }

    // Cetak satu baris tabel
    private void printRow(Product p) {
        System.out.printf("| %-5d | %-15s | %-20s | %-20s | %-6d | %-5d | %-8.1f | %-8s |%n",
                p.productId, p.rawProductId, p.productName,
                p.category, p.stockQuantity, p.reorderLevel,
                p.getUrgencyScore(), p.getUrgencyLabel());
    }

    // FITUR 1: SEARCH BY ID
   private void cariById() {
        System.out.println("CARI BARANG BY ID");
        try {
            System.out.print("Masukkan Product ID: ");
            int id = Integer.parseInt(sc.nextLine().trim());
            
            // melakukan pencarian langsung ke node BST berdasarkan ID produk key
            Product p = bst.search(id);
            if (p != null) {
                System.out.println("Barang ditemukan:");
                p.printDetail();
            } else {
                System.out.println("Barang dengan ID " + id + " tidak ditemukan.");
            }
        // error jika input yang dimasukkan user bukan angka bulat
        } catch (NumberFormatException e) {
            System.out.println("ERROR: ID harus berupa angka.");
        }
    }

    // FITUR 2: DELETE BY ID
    private void hapusBarang() {
        System.out.println("HAPUS BARANG BY ID");
        try {
            System.out.print("Masukkan Product ID yang akan dihapus: ");
            int id = Integer.parseInt(sc.nextLine().trim());
            
            // cek apakah barangnya ada
            Product p = bst.search(id);
            if (p == null) {
                System.out.println("Barang dengan ID " + id + " tidak ditemukan.");
                return;
            }

            // tampilin info detail barang sebelum dihapus 
            System.out.println("Barang yang akan dihapus:");
            p.printDetail();
            System.out.print("Yakin ingin menghapus? (y/n): ");
            String konfirmasi = sc.nextLine().trim();

            if (konfirmasi.equalsIgnoreCase("y")) {
                // hapus node dari BST berdasarkan ID produk
                bst.delete(id);
                List<Product> all = bst.getAllProducts();
                // rebuild heap
                heap.rebuild(all, data -> data.getUrgencyScore());
                System.out.println("Barang dihapus dan heap disinkronkan.");
            } else {
                System.out.println("Penghapusan dibatalkan.");
            }
        //  Error format input untuk mencegah program crash jika user salah mengetik huruf
        } catch (NumberFormatException e) {
            System.out.println("ERROR: ID harus berupa angka.");
        }
    }

    // FITUR 3: SEARCH BY NAMA
    private void cariByNama() {
        System.out.println("CARI BARANG BY NAMA");
        System.out.print("Masukkan nama/keyword: ");
        String keyword = sc.nextLine().trim();
        // validasi untuk memastikan user tidak memasukkan keyword kosong
        if (keyword.isEmpty()) {
            System.out.println("ERROR: Keyword tidak boleh kosong.");
            return;
        }
        // cari barang yang namanya mirip melalui BST
        bst.searchByName(keyword);
    }

    // FITUR 4: TAMPILIN SEMUA BARANG (INORDER)
    private void tampilSemua() {
        System.out.println("SEMUA BARANG (Urut Ascending by Product ID)");
        // tampilin semua barang dari ID terkecil ke terbesar dengan traversal inorder BST
        bst.inOrder();
    }

    // FITUR 5: GET MIN
    private void lihatStokMin() {
        System.out.println("BARANG PALING KRITIS [O(1)]");
        // ambil data paling atas di Min Heap tanpa menghapusnya
        BTNode<Double, Product> node = heap.first();
        // cek, kalau gudang kosong dan heap belum ada isi, program langsung stop
        if (node == null) {
            System.out.println("Heap kosong.");
            return;
        }
        System.out.println("Barang dengan urgency PALING KRITIS:");
        node.getData().printDetail();
    }

    // FITUR 6: ALERT STOK MENIPIS
    private void alertStokMenipis() {
        System.out.println("ALERT: BARANG STOK MENIPIS");
        System.out.println("(Stok < Reorder Level, diurutkan by urgency score)");
        System.out.println();
        System.out.println("Keterangan urgency score (stok/reorderLevel x 100%):");
        System.out.println("  CRITICAL : score < 25%   - harus restock sekarang");
        System.out.println("  HIGH     : score < 50%   - segera restock");
        System.out.println("  MEDIUM   : score < 75%   - perlu perhatian");
        System.out.println("  LOW      : score < 100%  - mulai pantau");
        System.out.println("  AMAN     : score >= 100% - stok cukup");
        System.out.println();

        // kalau temp    Min Heap kosong, langsung keluar dari menu
        if (heap.isEmpty()) { System.out.println("Heap kosong."); return; }

        // buat temp heap dari barang yang stok < reorder level
        MinHeap<Double, Product> tempHeap = new MinHeap<>(heap.size() + 1);
        for (int i = 0; i < heap.size(); i++) {
            Product p = heap.getData(i);
            if (p.stockQuantity < p.reorderLevel) {
                // key dari p.getUrgencyScore()
                tempHeap.insert(p.getUrgencyScore(), p);
            }
        }
        if (tempHeap.isEmpty()) {
            System.out.println("Semua stok aman. Tidak ada yang di bawah reorder level.");
            return;
        }

        printTableHeader();
        // ambil dan hapus data paling atas supaya otomatis tercetak dari yang paling kritis
        while (!tempHeap.isEmpty()) {
            printRow(tempHeap.removeFirst().getData());
        }
        printTableFooter();
    }


    // FITUR 7: TOP-K paling kritis
    private void topKStok() {
        System.out.println("TOP-K BARANG PALING KRITIS");
        try {
            System.out.print("Masukkan nilai K: ");
            int k = Integer.parseInt(sc.nextLine().trim());
            // validasi supaya data yang mau ditampilin harus di atas 0
            if (k <= 0) { System.out.println("ERROR: K harus > 0."); return; }

            int tampil = Math.min(k, heap.size());
            if (tampil == 0) { System.out.println("Heap kosong."); return; }

            // buat heap sementara agar heap asli tidak rusak
            MinHeap<Double, Product> tempHeap = new MinHeap<>(heap.size() + 1);
            for (int i = 0; i < heap.size(); i++) {
                tempHeap.insert(heap.getKey(i), heap.getData(i));
            }

            System.out.println("Top-" + tampil + " barang paling kritis:");
            printTableHeader();
            // loop sebanyak jumlah batas K yang ditentukan oleh user
            for (int i = 0; i < tampil; i++) {
                // keluarin dan hapus data teratas heap sementara satu per satu

                Product p = tempHeap.removeFirst().getData();
                printRow(p);
            }
            printTableFooter();

        // error jika input yang dimasukkan user bukan angka 
        } catch (NumberFormatException e) {
            System.out.println("ERROR: K harus berupa angka.");
        }
    }

    // FITUR 8: INSERT
    private void insertBarang() {
        System.out.println("TAMBAH BARANG BARU");
        try {
            System.out.print("Nama Produk   : "); String nama  = sc.nextLine().trim();
            System.out.print("Raw Product ID: "); String rawId = sc.nextLine().trim();
            System.out.print("Kategori      : "); String kat   = sc.nextLine().trim();
            System.out.print("Stok          : "); int stok     = Integer.parseInt(sc.nextLine().trim());
            System.out.print("Reorder Level : "); int rl       = Integer.parseInt(sc.nextLine().trim());

            // buat objek baru dari class Product berdasarkan inputan user
            Product p = new Product(idCounter, rawId, nama, kat, stok, rl);

            // insert ke BST dengan key productId
            bst.insert(p.productId, p);
            // insert ke Heap dengan key urgency score dari Product
            heap.insert(p.getUrgencyScore(), p);
            idCounter++;

            System.out.println("Barang berhasil ditambahkan! ID: " + p.productId);
            System.out.printf("Urgency Score : %.1f%% (%s)%n",
                    p.getUrgencyScore(), p.getUrgencyLabel());
        // error jika input yang dimasukkan user bukan angka di bagian stok dan reorder level
        } catch (NumberFormatException e) {
            System.out.println("ERROR: Stok dan Reorder Level harus angka.");
        }
    }

    // FITUR 9: UPDATE DATA BARANG BY ID (Kecuali stok)
    private void updateData() {
        System.out.println("UPDATE DATA BARANG");
        System.out.println("(Nama, Raw Product ID, Kategori, Reorder Level)");
        try {
            System.out.print("Masukkan Product ID: ");
            int id = Integer.parseInt(sc.nextLine().trim());

            // cari barang yang mau diubah posisinya di BST
            Product p = bst.search(id);
            if (p == null) {
                System.out.println("Barang dengan ID " + id + " tidak ditemukan.");
                return;
            }

            System.out.println("Data saat ini:");
            p.printDetail();
            System.out.println("\nKosongkan (Enter) untuk melewati field.");

            System.out.print("Nama baru          : ");
            String namaBaru = sc.nextLine().trim();

            System.out.print("Raw Product ID baru: ");
            String rawIdBaru = sc.nextLine().trim();

            System.out.print("Kategori baru      : ");
            String katBaru = sc.nextLine().trim();

            System.out.print("Reorder Level baru : ");
            String rlStr = sc.nextLine().trim();

            // konfirmasi sebelum simpan
            System.out.print("\nSimpan perubahan? (y/n): ");
            String konfirmasi = sc.nextLine().trim();
            if (!konfirmasi.equalsIgnoreCase("y")) {
                System.out.println("Update dibatalkan.");
                return;
            }

            // update atribut produk jika user mengisi input data baru
            if (!namaBaru.isEmpty())  p.productName   = namaBaru;
            if (!rawIdBaru.isEmpty()) p.rawProductId  = rawIdBaru;
            if (!katBaru.isEmpty())   p.category      = katBaru;

            // memastikan reorder level yang baru valid dan tidak negatif
            if (!rlStr.isEmpty()) {
                int rlBaru = Integer.parseInt(rlStr);
                if (rlBaru < 0) { System.out.println("ERROR: Reorder Level tidak boleh negatif."); return; }
                p.reorderLevel = rlBaru;
            }

            // rebuild heap karena reorder level bisa mengubah urgency score
            List<Product> all = bst.getAllProducts();
            heap.rebuild(all, data -> data.getUrgencyScore());

            System.out.println("Data barang berhasil diperbarui!");
            p.printDetail();

            // error jika input yang dimasukkan user bukan angka 
        } catch (NumberFormatException e) {
            System.out.println("ERROR: Input tidak valid.");
        }
    }

    // FITUR 10: UPDATE STOK
    private void updateStok() {
        System.out.println("UPDATE STOK BARANG [BST + Heap]");
        try {
            System.out.print("Masukkan Product ID: ");
            int id = Integer.parseInt(sc.nextLine().trim());

            // memastikan barang yang akan diubah stoknya ada di BST
            Product p = bst.search(id);
            if (p == null) {
                System.out.println("Barang dengan ID " + id + " tidak ditemukan.");
                return;
            }

            System.out.println("Barang          : " + p.productName);
            System.out.println("Stok saat ini   : " + p.stockQuantity);
            System.out.printf("Urgency saat ini: %.1f%% (%s)%n",
                    p.getUrgencyScore(), p.getUrgencyLabel());

            // memastikan jumlah stok barang tidak bernilai negatif
            System.out.print("Stok baru: ");
            int stokBaru = Integer.parseInt(sc.nextLine().trim());

            if (stokBaru < 0) {
                System.out.println("ERROR: Stok tidak boleh negatif.");
                return;
            }

            // update stok di objek Product
            p.stockQuantity = stokBaru;

            // rebuild heap — key dari p.getUrgencyScore() yang sudah terupdate
            List<Product> all = bst.getAllProducts();

            // rebuild Min Heap berdasarkan nilai kuantitas stok yang baru
            heap.rebuild(all, data -> data.getUrgencyScore());

            System.out.println("Stok diupdate menjadi " + stokBaru + " dan heap disinkronkan.");
            System.out.printf("Urgency baru    : %.1f%% (%s)%n",
                    p.getUrgencyScore(), p.getUrgencyLabel());

        // error jika input yang dimasukkan user bukan angka
        } catch (NumberFormatException e) {
            System.out.println("ERROR: Input harus berupa angka.");
        }
    }
    // tampilin pesan penutup saat user memilih untuk keluar dari sistem 
    private void printBye() {
        System.out.println("Terima kasih telah menggunakan Sistem Pergudangan kami.");
    }
}