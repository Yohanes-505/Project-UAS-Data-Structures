# Sistem Manajemen Stok Gudang (Java)

Proyek akhir ini dirancang untuk mengoptimalkan manajemen inventaris pergudangan menggunakan kombinasi struktur data Binary Search Tree (BST) dan Min Heap. Dikembangkan sebagai salah satu syarat kelulusan mata kuliah Data Structures.

## Anggota Kelompok
* Yohanes Phandry - (535250054)
* Owen Benedict Lukman - (535250067)
* Calvin Emanuel Suhendra - (535250080)
* Gilbert Imanuel Susanto - (535250087)

---

## Arsitektur dan Struktur Data

Sistem ini diimplementasikan menggunakan bahasa pemrograman Java dengan pembagian class utama sebagai berikut:

1. **Binary Search Tree (BST)**
   * **Fungsi:** Berperan sebagai database utama untuk menyimpan, mencari, memperbarui, dan menghapus data produk berdasarkan ID atau Nama Produk.
   * **Operasi Utama:** `insertNode()`, `search()`, `deleteNode()`, `inOrderRec()`, `searchByNameRec()`, `updateData()`.

2. **Min Heap**
   * **Fungsi:** Berperan sebagai Priority Queue untuk menentukan produk yang paling mendesak untuk dilakukan restock berdasarkan perhitungan Urgency Score.
   * **Operasi Utama:** `heapifyMin()`, `insert()`, `removeFirst()`, `buildHeap()`, `rebuild()`.

3. **CSV Loader**
   * **Fungsi:** Membaca data inventaris awal secara otomatis dari file dataset eksternal (`grocery_inventory.csv`).

4. **Product dan BTNode**
   * **Fungsi:** Model data produk yang menyimpan informasi stok, harga, nama, serta kalkulasi otomatis label urgensi (`getUrgencyScore()`, `getUrgencyLabel()`).

---

## Fitur Utama Sistem
* **Manajemen CRUD Produk:** Operasi tambah, cari, edit, dan hapus data barang pada BST.
* **Sistem Antrean Restock Otomatis:** Menampilkan daftar barang yang harus diisi ulang berdasarkan tingkat kelangkaan stok.
* **Automated Data Seeding:** Integrasi pembacaan data otomatis dari file CSV saat program diinisialisasi.
* **Interactive CLI Menu:** Tampilan menu interaktif berbasis terminal.

---
Program Studi Teknik Informatika, Fakultas Teknologi Informasi, Universitas Tarumanagara.
Juni 2026.