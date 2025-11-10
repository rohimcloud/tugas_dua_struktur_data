package tugasDua;
import java.util.Arrays;

public class TugasDuaCountingSort {

    // Counting Sort (Descending Order)
    public static void countingSortDesc(int[] arr) {

        // Validasi: jika array kosong atau hanya memiliki 1 elemen,
        // maka tidak perlu dilakukan sorting
        if (arr == null || arr.length <= 1) return;

        
        // (1) Menentukan nilai minimum dan maksimum dalam array
        
        // Tujuan: mendapatkan nilai terkecil dan terbesar untuk menentukan rentang nilai (range)
        int min = arr[0];
        int max = arr[0];
        for (int v : arr) {
            if (v < min) min = v; // update nilai terkecil
            if (v > max) max = v; // update nilai terbesar
        }

        
        // (2) Menghitung range (selisih nilai max dan min + 1)
        
        // Range menentukan panjang array count (jumlah slot yang diperlukan)
        int range = max - min + 1;

        // Array count digunakan untuk menyimpan frekuensi kemunculan setiap angka
        // index 0 -> nilai "min"
        // index range-1 -> nilai "max"
        int[] count = new int[range];

        
        // (3) Mengisi array count dengan frekuensi kemunculan nilai
        
        for (int v : arr) {
            count[v - min]++;         // offset dengan min agar index tidak negatif
        }

        
        // (4) Menuliskan kembali hasil sorting ke array asli (descending)
        
        int k = 0;                     // index penulisan pada array hasil

        // lakukan dari nilai terbesar (max) ke terkecil (min)
        for (int val = max; val >= min; val--) {

            int freq = count[val - min];  // berapa kali nilai 'val' muncul

            // tulis kembali nilai val ke array sebanyak frekuensinya
            while (freq-- > 0) {
                arr[k++] = val;
            }
        }
    }

    public static void main(String[] args) {

        // Deklarasi nilai sesuai instruksi tugas (boleh ada nilai duplikat)
        int a1 = 1, a2 = 2, a3 = 3, a4 = 4, a5 = 5, a6 = 6, a7 = 10, a8 = 1, a9 = 1, a10 = 7;

        // Memasukkan nilai ke dalam array
        int[] data = { a1, a2, a3, a4, a5, a6, a7, a8, a9, a10 };

        System.out.println("==== Counting Sort ====");
        System.out.println("Data Awal    : " + Arrays.toString(data));

        countingSortDesc(data); // proses sorting

        System.out.println("Data Terurut : " + Arrays.toString(data)); // descending output
        System.out.println("=======================");
    }
}
