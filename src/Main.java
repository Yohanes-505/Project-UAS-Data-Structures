import com.pergudangan.*;

import java.util.List;

public class Main {

    private static final String CSV_PATH = "data/grocery_inventory.csv";

    public static void main(String[] args) {

        printBanner();

        System.out.println("-----------------------------------------------");
        System.out.println("Memuat data dari: " + CSV_PATH);
        List<Product> products = CSVLoader.load(CSV_PATH);

        // Kondisi kalo data tidak ada
        if (products.isEmpty()) {
            System.out.println("ERROR: Tidak ada data yang berhasil dimuat.");
            return;
        }
        System.out.println("Berhasil memuat " + products.size() + " data barang.\n");

        // Inisialisasi BST dan Min Heap
        BST<Integer, Product>    bst     = new BST<>();
        MinHeap<Double, Product> minHeap = new MinHeap<>(products.size() * 2);

        System.out.println("Memasukkan data ke BST dan Min Heap...");

        // Insert ke BST dari tengah agar tidak skewed
        insertBalanced(bst, products, 0, products.size() - 1);
        // Insert ke Min Heap
        for (Product p : products) {
            minHeap.insert(p.getUrgencyScore(), p);
        }

        // Tampilin total isi bst dan min heap
        System.out.println("BST      : " + bst.size() + " node (key: productId)");
        System.out.println("Min Heap : " + minHeap.size() + " elemen (key: urgencyScore)");

        // Jalanin menu
        int nextId = 1001 + products.size();
        Menu menu  = new Menu(bst, minHeap, nextId);
        menu.run();
    }
    
    // Menyisipkan elemen dari list ke BST secara seimbang
    private static void insertBalanced(BST<Integer, Product> bst, List<Product> list, int lo, int hi) {
        // Kalo kosong berenti
        if (lo > hi) return;
        // Ambil indeks tengah sebagai root subtree saat ini
        int mid = (lo + hi) / 2;      
        // Sisipkan elemen tengah ke BST
        bst.insert(list.get(mid).productId, list.get(mid)); 
        // Rekursi ke setengah kiri
        insertBalanced(bst, list, lo, mid - 1);  
        // Rekursi ke setengah kanan
        insertBalanced(bst, list, mid + 1, hi);  
    }

    private static void printBanner() {
        System.out.println();
        System.out.println("-----------------------------------------------");
        System.out.println("Sistem Manajemen Stok Gudang");
        System.out.println("Menggunakan BST dan Min Heap");
        System.out.println("-----------------------------------------------");
        System.out.println("535250054 - Yohanes Phandry");
        System.out.println("535250067 - Owen Benedict Lukman");
        System.out.println("535250080 - Calvin Emanuel Suhendra");
        System.out.println("535250087 - Gilbert Imanuel Susanto");
        System.out.println("-----------------------------------------------");
        System.out.println("TI B 25 - Universitas Tarumanagara 2026");
        System.out.println("-----------------------------------------------");
        System.out.println();
    }
}