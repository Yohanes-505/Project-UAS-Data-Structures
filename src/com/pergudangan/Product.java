package com.pergudangan;

/**
 * Class Product menyimpan semua atribut data barang dari dataset CSV.
 *
 * Digunakan sebagai VALUE (V) yang disimpan di BTNode:
 *   BST     → key: productId (Integer), value: Product
 *   MinHeap → key: urgencyScore (Double), value: Product
 */
public class Product {

    public int    productId;      // KEY BST - nomor urut baris CSV (1001, 1002, ...)
    public String rawProductId;   // Product_ID asli dari CSV ("29-205-1132")
    public String productName;    // Nama produk
    public String category;       // Kategori produk
    public int    stockQuantity;  // jumlah stok
    public int    reorderLevel;   // batas alert restock

    // constructor
    public Product(int productId, String rawProductId, String productName,
                   String category, int stockQuantity, int reorderLevel) {
        this.productId     = productId;
        this.rawProductId  = rawProductId;
        this.productName   = productName;
        this.category      = category;
        this.stockQuantity = stockQuantity;
        this.reorderLevel  = reorderLevel;
    }

    // URGENCY SCORE buat hitung tingkat kekritisan stok
    // makin kecil score makin kritis
    // ini bakal jadi key buat min heap
    public double getUrgencyScore() {
        if (reorderLevel == 0) return 999.0;
        return (double) stockQuantity / reorderLevel * 100.0;
    }

    // URGENCY LABEL
    public String getUrgencyLabel() {
        double score = getUrgencyScore();
        if (score <  25.0) return "CRITICAL";
        if (score <  50.0) return "HIGH";
        if (score <  75.0) return "MEDIUM";
        if (score < 100.0) return "LOW";
        return "AMAN";
    }

    // Tampilin detail lengkap produk
    public void printDetail() {
        System.out.println("-----------------------------------------------");
        System.out.println("Product ID   : " + productId + " (" + rawProductId + ")");
        System.out.println("Nama         : " + productName);
        System.out.println("Kategori     : " + category);
        System.out.println("Stok         : " + stockQuantity);
        System.out.println("Reorder Level: " + reorderLevel);
        System.out.printf ("Urgency Score: %.1f%% (%s)%n",
                getUrgencyScore(), getUrgencyLabel());
        if (stockQuantity < reorderLevel)
            System.out.println("Status       : STOK MENIPIS! Perlu restock.");
        else
            System.out.println("Status       : Stok aman.");
        System.out.println("-----------------------------------------------");
    }

    // Tampilin detail lengkap produk dalam tabel
    public void printRow() {
        System.out.printf("| %-5d | %-15s | %-20s | %-20s | %-6d | %-5d | %-8.1f | %-8s |%n",
            productId, rawProductId, productName,
            category, stockQuantity, reorderLevel,
            getUrgencyScore(), getUrgencyLabel());
    }

    // Ngubah objek Product menjadi baris tabel berformat string
    @Override
    public String toString() {
        return String.format("| %-5d | %-15s | %-20s | %-20s | %-6d | %-5d | %-8.1f | %-8s |",
            productId, rawProductId, productName,
            category, stockQuantity, reorderLevel,
            getUrgencyScore(), getUrgencyLabel());
    }    
}
