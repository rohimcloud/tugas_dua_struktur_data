package tugasDua;
import java.util.Arrays;

public class TugasDua {

    // Fungsi pemanggil utama Merge Sort (lebih simple untuk dipanggil)
    public static void mergeSortDesc(int[] arr) {
        // Jika array kosong atau hanya satu elemen -> tidak perlu diurutkan
        if (arr == null || arr.length <= 1) return;
        mergeSortDesc(arr, 0, arr.length - 1);
    }

    // Fungsi Rekursif (Divide and Conquer)
    // Tujuan: membagi array menjadi dua bagian hingga ukuran menjadi 1 elemen
    private static void mergeSortDesc(int[] arr, int left, int right) {
        if (left >= right) return;  // basis rekursi: jika hanya 1 elemen, stop

        int mid = left + (right - left) / 2;  // menentukan titik tengah

        mergeSortDesc(arr, left, mid);        // proses bagian kiri secara rekursif
        mergeSortDesc(arr, mid + 1, right);   // proses bagian kanan secara rekursif

        mergeDesc(arr, left, mid, right);     // gabungkan kembali dua bagian yang sudah terurut
    }

    // Fungsi untuk menggabungkan dua subarray yang sudah terurut (descending)
    private static void mergeDesc(int[] arr, int left, int mid, int right) {

        // Hitung ukuran masing-masing subarray
        int n1 = mid - left + 1;
        int n2 = right - mid;

        // Array sementara sebagai penampung sementara bagian kiri dan kanan
        int[] L = new int[n1];
        int[] R = new int[n2];

        // Copy data kiri ke array L
        for (int i = 0; i < n1; i++)
            L[i] = arr[left + i];

        // Copy data kanan ke array R
        for (int j = 0; j < n2; j++)
            R[j] = arr[mid + 1 + j];

        // i = index L, j = index R, k = index array asli arr
        int i = 0, j = 0, k = left;

        // Proses penggabungan dua array yang sudah terurut
        while (i < n1 && j < n2) {
            // Untuk descending (besar ke kecil), gunakan >=
            // Jika nilai sama, pilih yang dari array kiri (L) agar sorting tetap stabil
            if (L[i] >= R[j]) {
                arr[k++] = L[i++];
            } else {
                arr[k++] = R[j++];
            }
        }

        // Jika masih terdapat sisa elemen di subarray kiri, salin semua ke arr
        while (i < n1)
            arr[k++] = L[i++];

        // Jika masih terdapat sisa elemen di subarray kanan, salin semua ke arr
        while (j < n2)
            arr[k++] = R[j++];
    }

    public static void main(String[] args) {

        // Deklarasi nilai sesuai instruksi tugas (minimal 8 elemen)
        int a1 = 1, a2 = 2, a3 = 3, a4 = 4, a5 = 5, a6 = 5, a7 = 7, a8 = 8, a9 = 9, a10 = 12;

        // Masukkan nilai ke dalam array
        int[] data = {a1, a2, a3, a4, a5, a6, a7, a8, a9, a10};

        System.out.println("=== MERGE SORT (DESCENDING) ===");
        System.out.println("Data Awal    : " + Arrays.toString(data));

        mergeSortDesc(data);  // panggil proses sorting

        System.out.println("Data Terurut : " + Arrays.toString(data)); // hasil setelah sorting
        System.out.println("================================");
    }
}
