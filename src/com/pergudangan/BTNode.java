package com.pergudangan;

/**
 * Class BTNode merepresentasikan satu simpul (node).
 *
 * K = tipe key   (Integer — productId untuk BST, stockQuantity untuk Heap)
 * V = tipe value (Product — objek lengkap)
 */

// Node generik yang menyimpan pasangan key dan data
// Digunakan oleh BST dan Min Heap
public class BTNode<K, V> {
    // Key untuk proses pengurutan/pencarian
    private K key;
    // Data yang disimpan
    private V data;
    // Child kiri (digunakan BST)
    private BTNode<K, V> llink;
    // Child kanan (digunakan BST)
    private BTNode<K, V> rlink;

    // Membuat node baru dengan key dan data
    public BTNode(K key, V data) {
        this.key   = key;
        this.data  = data;
        this.llink = null;
        this.rlink = null;
    }

    // Mengambil dan mengubah nilai key
    public K getKey() {
        return key;
    }
    public void setKey(K key) {
        this.key = key;
    }

    // Mengambil dan mengubah data
    public V getData() {
        return data;
    }
    public void setData(V data) {
        this.data = data;
    }

    // Mengambil dan mengubah child kiri
    public BTNode<K,V> getLlink() {
        return llink;
    }
    public void setLlink(BTNode<K,V> llink) {
        this.llink = llink;
    }

    // Mengambil dan mengubah child kanan
    public BTNode<K,V> getRlink() {
        return rlink;
    }
    public void setRlink(BTNode<K,V> rlink) {
        this.rlink = rlink;
    }

     // Mengubah node menjadi format teks
    @Override
    public String toString() {
        return key + ":" + data;
    }
}
