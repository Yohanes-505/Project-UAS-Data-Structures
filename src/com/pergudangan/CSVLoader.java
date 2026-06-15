package com.pergudangan;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Class CSVLoader membaca file CSV dataset Kaggle
 * dan mengkonversinya menjadi List<Product>.
 *
 * Format CSV:
 * Product_ID,Product_Name,Catagory,Stock_Quantity,Reorder_Level
 *
 * productId integer di-generate dari nomor urut baris (mulai 1001).
 * rawProductId menyimpan Product_ID asli dari CSV untuk display.
 */
public class CSVLoader {

    // Method utama untuk membaca file CSV
    // dan mengubah setiap baris menjadi objek Product
    public static List<Product> load(String filepath) {
        // Menyimpan seluruh data produk hasil pembacaan CSV
        List<Product> products = new ArrayList<>();
        // ID internal dimulai dari 1001
        int idCounter = 1001;

        // Membuka file CSV dan memastikan file ditutup otomatis
        try (BufferedReader br = new BufferedReader(new FileReader(filepath))) {
            String  line;
            boolean isHeader = true;

            // Membaca file sampai akhir
            while ((line = br.readLine()) != null) {
                // Lewati header CSV
                if (isHeader) { isHeader = false; continue; }
                // Lewati baris kosong
                if (line.trim().isEmpty()) continue;

                // Memisahkan kolom-kolom CSV
                String[] cols = parseCSVLine(line);
                // Validasi minimal 5 kolom
                if (cols.length < 5) {
                    System.out.println("Peringatan: baris dilewati (kolom kurang) -> " + line);
                    continue;
                }

                try {
                    // Mengambil data dari setiap kolom CSV
                    String rawProductId  = cols[0].trim();
                    String productName   = cols[1].trim();
                    String category      = cols[2].trim();
                    // Mengubah stok dan reorder level menjadi integer
                    int stockQuantity = Integer.parseInt(cols[3].trim());
                    int reorderLevel  = Integer.parseInt(cols[4].trim());

                    // Membuat objek Product lalu menambahkannya ke List
                    products.add(new Product(
                        idCounter++, rawProductId,
                        productName, category,
                        stockQuantity, reorderLevel
                    ));

                // Jika format angka salah, baris akan dilewati
                } catch (NumberFormatException e) {
                    System.out.println("Peringatan: baris dilewati → " + line);
                }
            }
        // Jika file tidak ditemukan atau gagal dibaca
        } catch (IOException e) {
            System.out.println("ERROR: File tidak ditemukan → " + filepath);
            System.out.println("Pastikan file CSV ada di folder data/");
        }
        // Mengembalikan seluruh data produk
        return products;
    }

    // Parse satu baris CSV (handle nilai dalam tanda kutip)
    private static String[] parseCSVLine(String line) {
        List<String> result  = new ArrayList<>();
        StringBuilder sb     = new StringBuilder();
        boolean inQuotes     = false;

        // Membaca setiap karakter dalam satu baris CSV
        for (char c : line.toCharArray()) {
            if (c == '"') {
                inQuotes = !inQuotes;
            }
            else if (c==',' && !inQuotes) {
                result.add(sb.toString()); sb.setLength(0);
            }
            else {
                sb.append(c);
            }
        }
        // Menambahkan kolom terakhir
        result.add(sb.toString());
        // Mengubah List menjadi array String
        return result.toArray(new String[0]);
    }
}
