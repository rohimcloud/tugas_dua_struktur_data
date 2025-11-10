# 🧠 Struktur Data - Tugas 2 Praktikum Sorting (Merge Sort & Counting Sort)

Repositori ini berisi dua implementasi algoritma sorting menggunakan bahasa Java:

1. **Merge Sort (Descending / terbesar → terkecil)**
2. **Counting Sort (Descending / terbesar → terkecil)**

Program ini dibuat untuk memenuhi Tugas Praktikum Mata Kuliah **MSIM4202 – Struktur Data**.

---

## 📌 Deskripsi Tugas

> Buat program Java yang mengurutkan data dari **terbesar ke terkecil (descending)** menggunakan:
>
> ✅ Merge Sort  
> ✅ Counting Sort  
>
> Gunakan minimal **8 variabel** (`a1, a2, ..., a8`) sebagai input array.

---

## 🔧 Teknologi & Bahasa Pemrograman

| Komponen             | Detail                  |
|----------------------|-------------------------|
| Bahasa Pemrograman   | Java (JDK 8+)           |
| IDE / Editor         | VSCode / IntelliJ / Eclipse / NetBeans |
| Metode Sorting       | Merge Sort & Counting Sort |

---

## 📂 Struktur Folder / File

```sh
/tugas_dua_struktur_data
│
├── TugasDuaMergeSort.java # Implementasi Merge Sort (descending)
├── TugasDuaCountingSort.java # Implementasi Counting Sort (descending)
└── README.md # Dokumentasi (file ini)
```


---

## 🚀 Cara Menjalankan Program

1. Clone repo atau download folder
2. Pastikan Java sudah terinstall:

```sh
java -version
javac TugasDuaMergeSort.java
javac TugasDuaCountingSort.java
```

## ✅ Output Program
1. Merge Sort (Descending)
```sh
=== MERGE SORT (DESCENDING) ===
Data Awal    : [1, 2, 3, 4, 5, 5, 7, 8, 9, 12]
Data Terurut : [12, 9, 8, 7, 5, 5, 4, 3, 2, 1]
================================
```
2. Counting Sort (Descending)
```sh
==== Counting Sort ====
Data Awal    : [1, 2, 3, 4, 5, 6, 10, 1, 1, 7]
Data Terurut : [10, 7, 6, 5, 4, 3, 2, 1, 1, 1]
=======================
```

## 🧠 Penjelasan Singkat Algoritma
🔹 Merge Sort (Descending)
- Termasuk algoritma Divide and Conquer
- Memecah array menjadi dua bagian, lalu menggabungkannya kembali dalam keadaan terurut
- Urutan descending dilakukan pada proses merge

| Faktor Analisis  | Nilai                       |
| ---------------- | --------------------------- |
| Time Complexity  | `O(n log n)`                |
| Space Complexity | `O(n)`                      |
| Kelebihan        | Stabil & performa konsisten |
| Kekurangan       | Membutuhkan memori tambahan |

🔹 Counting Sort (Descending)
- Tidak melakukan perbandingan antar elemen
- Menghitung frekuensi tiap elemen lalu menuliskannya kembali sesuai urutan
- Cocok untuk data integer dengan rentang nilai tidak terlalu besar

| Faktor Analisis  | Nilai                               |
| ---------------- | ----------------------------------- |
| Time Complexity  | `O(n + k)` (k = range nilai)        |
| Space Complexity | `O(k)`                              |
| Kelebihan        | Sangat cepat jika range kecil       |
| Kekurangan       | Boros memori jika range nilai besar |

## ✨ Kesimpulan
| Algoritma     | Cocok Untuk                                      |
| ------------- | ------------------------------------------------ |
| Merge Sort    | Data besar, butuh stabilitas, performa konsisten |
| Counting Sort | Rentang nilai kecil, ingin eksekusi super cepat  |

Kedua algoritma menghasilkan data terurut dari terbesar ke terkecil (descending) sesuai instruksi tugas.