package com.pergudangan;

import java.util.ArrayList;
import java.util.List;

/**
 * Class BST mengimplementasikan Binary Search Tree.
 * Pola mengikuti BinarySearchTree dosen tapi:
 *   - pakai ArrayList (java.util) untuk getAllProducts()
 *
 * K = Integer productId
 * V = Product
 *
 */
public class BST<K extends Comparable<? super K>, V> {

    private BTNode<K, V> root;

    // constructor
    public BST() {
        root = null;
    }

    // ngembaliin total isi BST
    public int size() {
        return getAllProducts().size();
    }

    // INSERT
    // Insert data baru ke root node dalam BST
    public void insert(K key, V data) {
        root = insertNode(root, key, data);
    }

    // Insert data ke dalam node BST
    private BTNode<K, V> insertNode(BTNode<K, V> node, K key, V data) {
        // Kalau node kosong, buat node baru
        if (node == null) {
            return new BTNode<K, V>(key, data);
        }
        // Menentukan apakah node akan masuk ke kiri atau kanan dengan memakai key data
        // Node masuk ke kiri
        else if (key.compareTo(node.getKey()) < 0) {
            node.setLlink(insertNode(node.getLlink(), key, data));
            return node;
        }
        // Node masuk ke kanan
        else {
            node.setRlink(insertNode(node.getRlink(), key, data));
            return node;
        }
    }


    // SEARCH
    // Mencari data dengan key nya dan mengembalikan data sebagai outputnya
    public V search(K key) {
        BTNode<K, V> result = find(root, key);
        // kalau data tidak ada, maka dikembalikan data null
        if (result == null) return null;
        return result.getData();
    }

    // Mencari node dengan key yang sama dengan yang dicari
    private BTNode<K, V> find(BTNode<K, V> node, K key) {
        if (node == null) {
            return null;
        }
        // Memakai equals() untuk perbandingan exact
        if (node.getKey().equals(key)) {
            return node;
        }
        // Jika node yang dicari berada di kanan
        else if (node.getKey().compareTo(key) < 0) {
            return find(node.getRlink(), key);
        }
        // Jika node yang dicari berada di kiri
        else {
            return find(node.getLlink(), key);
        }
    }

    // DELETE
    // Menghapus node dalam BST
    public void delete(K key) {
        root = deleteNode(root, key);
    }

    // Menghapus node dengan key yang sama dengan yang dicari
    private BTNode<K, V> deleteNode(BTNode<K, V> node, K key) {
        if (node == null) return node;

        // Mencari node yang ada di sisi kanan
        else if (node.getKey().compareTo(key) < 0) {
            node.setRlink(deleteNode(node.getRlink(), key));
            return node;
        }
        // Mencari node yang ada di sisi kiri
        else if (node.getKey().compareTo(key) > 0) {
            node.setLlink(deleteNode(node.getLlink(), key));
            return node;
        }
        // Menghapus node yang sudah ditemukan
        // Kasus 1: Jika tidak ada anak pada sisi kiri
        if (node.getLlink() == null) {
            return node.getRlink();
        }
        // Kasus 2: Jika tidak ada anak di sisi kanan
        else if (node.getRlink() == null) {
            return node.getLlink();
        }
        // Kasus 3: Jika ada anak di kedua sisi
        else {
            BTNode<K, V> parent = node;
            BTNode<K, V> child  = node.getLlink();

            while (child.getRlink() != null) {
                parent = child;
                child  = child.getRlink();
            }

            if (parent != node) parent.setRlink(child.getLlink());
            else                parent.setLlink(child.getLlink());

            node.setKey(child.getKey());
            node.setData(child.getData());

            return node;
        }
    }

    // INORDER
    // Mencari BST secara inorder traversal
    public void inOrder() {
        if (root == null) { System.out.println("  BST kosong."); return; }
        printHeader();
        inOrderRec(root);
        printFooter();
    }

    // Melakukan pencarian inorder
    private void inOrderRec(BTNode<K, V> node) {
        if (node != null) {
            inOrderRec(node.getLlink());
            System.out.println("  " + node.getData().toString());
            inOrderRec(node.getRlink());
        }
    }

    // SEARCH BY NAME
    // Mencari produk dengan nama barang
    public void searchByName(String keyword) {
        List<V> results = new ArrayList<>();
        searchByNameRec(root, keyword.toLowerCase(), results);

        if (results.isEmpty()) {
            System.out.println("  Tidak ditemukan barang dengan nama \"" + keyword + "\".");
        } else {
            System.out.println("  Ditemukan " + results.size() + " barang:");
            printHeader();
            for (V item : results) {
                Product p = (Product) item;
                p.printRow();
            }
            printFooter();
        }
    }

    // Mencari nama berdasarkan string yang sesuai
    private void searchByNameRec(BTNode<K, V> node, String keyword, List<V> results) {
        if (node != null) {
            searchByNameRec(node.getLlink(), keyword, results);
            Product p = (Product) node.getData();
            if (p.productName.toLowerCase().contains(keyword))
                results.add(node.getData());
            searchByNameRec(node.getRlink(), keyword, results);
        }
    }

    // GET ALL PRODUCTS
    // Mencari semua list dari produk dan memberikan output berupa list tabel produk
    public List<V> getAllProducts() {
        List<V> list = new ArrayList<>();
        getAllRec(root, list);
        return list;
    }

    // Mencari data produk dengan menggunakan key dan value
    private void getAllRec(BTNode<K, V> node, List<V> list) {
        if (node != null) {
            getAllRec(node.getLlink(), list);
            list.add(node.getData());
            getAllRec(node.getRlink(), list);
        }
    }

    // UPDATE DATA
    // Method buat memperbarui nilai data pada sebuah node 
    public boolean updateData(K key, V newData) {
        
        // Manggil method find buat cari node yang punya itu
        BTNode<K, V> node = find(root, key);
        // Jika hasilnya null key gaada di tree
        if (node == null) return false;
        // Jika node ditemukan perbarui data di dalam node tersebut
        node.setData(newData);
        return true;
    }

    private void printHeader() {
        System.out.println("  " + "=".repeat(112));
        System.out.printf("| %-5s | %-15s | %-20s | %-20s | %-6s | %-5s | %-8s | %-8s |%n",
                "ID", "Product ID", "Nama Produk", "Kategori",
                "Stok", "RL", "Score(%)", "Urgency");
        System.out.println("  " + "=".repeat(112));
    }

    private void printFooter() {
        System.out.println("  " + "=".repeat(112));
    }
}
