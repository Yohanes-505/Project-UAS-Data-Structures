package com.pergudangan;

import java.util.ArrayList;
import java.util.List;

/**
 * Class MinHeap mengimplementasikan Min Heap.
 *   - pakai ArrayList (java.util) sebagai array heap
 *
 * K = double urgencyScore
 * V = Product
 *
 * Properti Min Heap: parent.key <= children.key
 * Elemen dengan urgency score terkecil selalu di index [0] (root)
 *
 * URGENCY SCORE = (stockQuantity / reorderLevel) x 100%
 *   score < 25%   → CRITICAL  harus restock sekarang
 *   score < 50%   → HIGH      segera restock
 *   score < 75%   → MEDIUM    perlu perhatian
 *   score < 100%  → LOW       mulai pantau
 *   score >= 100% → AMAN      stok cukup
 *
 * TIE-BREAKER (kalau urgency score sama):
 *   productId lebih kecil → lebih atas
 */
public class MinHeap<K extends Comparable<? super K>, V> {

    private ArrayList<BTNode<K, V>> arrList;

    // constructor
    public MinHeap(int capacity) {
        arrList = new ArrayList<>(capacity);
    }

    // ngembaliin total isi bst
    public int size() {
        return arrList.size();
    }

    // ngambil key 
    public K getKey(int index) {
        return arrList.get(index).getKey();
    }

    // ngambil data produk
    public V getData(int index) {
        return arrList.get(index).getData();
    }

    // ngecek apakah min heap kosong
    public boolean isEmpty() {
        return arrList.isEmpty();
    }

    // Interface KeyExtractor — untuk rebuild()
    public interface KeyExtractor<K, V> {
        K getKey(V data); 
    }

    // IS SMALLER OR EQUAL, helper untuk heapifyMin
    // Membandingkan dua node berdasarkan key
    private boolean isSmallerOrEqual(int i, int j) {
        K keyI = arrList.get(i).getKey();
        K keyJ = arrList.get(j).getKey();

        int cmp = keyI.compareTo(keyJ);

        if (cmp < 0) return true;
        if (cmp > 0) return false;

        // productId lebih kecil duluan
        Product pi = (Product) arrList.get(i).getData();
        Product pj = (Product) arrList.get(j).getData();

        // Jika key sama, productId lebih kecil diprioritaskan
        return pi.productId <= pj.productId;
    }

    // HEAPIFY MIN
    // Menjaga sifat Min Heap pada subtree tertentu
    private void heapifyMin(int size, int i) {
        int smallest = i;
        int left     = 2 * i + 1;
        int right    = 2 * i + 2;

        // Cari child dengan nilai terkecil
        if (left  < size && isSmallerOrEqual(left,  smallest)) smallest = left;
        if (right < size && isSmallerOrEqual(right, smallest)) smallest = right;

        // Tukar posisi jika parent bukan yang terkecil
        if (smallest != i) {
            BTNode<K, V> temp = arrList.get(i);
            arrList.set(i, arrList.get(smallest));
            arrList.set(smallest, temp);
            // Perbaiki subtree secara rekursif
            heapifyMin(size, smallest);
        }
    }

    // INSERT
    // Menambahkan elemen baru ke dalam heap
    public void insert(K key, V data) {
        arrList.add(new BTNode<K, V>(key, data));
        int size = arrList.size();

        // Heapify dari bawah ke atas
        for (int i = size / 2 - 1; i >= 0; i = (i + 1) / 2 - 1) {
            heapifyMin(size, i);
            if (i == 0) break;
        }
    }

   // FIRST 
   // Lihat root TANPA menghapus 
    public BTNode<K, V> first() { 
        if (arrList.isEmpty()) return null; 
        return arrList.get(0); 
    } 
 
    // REMOVE FIRST
    // Ambil dan HAPUS root 
    public BTNode<K, V> removeFirst() {
        if (arrList.isEmpty()) return null;

        int n = arrList.size() - 1;

        // Tukar root dengan elemen terakhir
        BTNode<K, V> temp = arrList.get(0);
        arrList.set(0, arrList.get(n));
        arrList.set(n, temp);

        // Perbaiki heap setelah root dipindahkan
        heapifyMin(n, 0);

        // Hapus elemen terakhir (root lama)
        arrList.remove(n);
        
        return temp;
    }

    // BUILD HEAP
    // Membangun heap dari data yang sudah ada
    public void buildHeap() {
        int size = arrList.size();
        // Heapify dari node non-leaf terakhir ke root
        for (int i = size / 2 - 1; i >= 0; i--) {
            heapifyMin(size, i);
        }
    }

    // REBUILD 
    // Bangun ulang heap dari List terbaru
    public void rebuild(List<V> products, KeyExtractor<K, V> extractor) {
        // Kosongkan heap lama
        arrList.clear();
        // Masukkan seluruh data baru
        for (V data : products) {
            arrList.add(new BTNode<K, V>(extractor.getKey(data), data));
        }
        // Bentuk kembali menjadi Min Heap
        buildHeap();
    }
}