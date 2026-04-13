import java.util.ArrayList;
import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        // ================================================================
        //  BAGIAN 1 — OPERASI DASAR ARRAY
        // ================================================================
        System.out.println("=".repeat(60));
        System.out.println("           OPERASI DASAR ARRAY");
        System.out.println("=".repeat(60));

        int[] arr = {10, 20, 30, 40, 50};

        // Traversal
        ArrayOperations.traversal(arr);

        // Linear Search
        int linearIdx = ArrayOperations.linearSearch(arr, 30);
        System.out.println("Linear Search (30): " +
            (linearIdx >= 0 ? "Ditemukan di indeks " + linearIdx : "Tidak ditemukan"));

        // Binary Search (array harus sorted — arr sudah sorted)
        int binaryIdx = ArrayOperations.binarySearch(arr, 30);
        System.out.println("Binary Search (30): " +
            (binaryIdx >= 0 ? "Ditemukan di indeks " + binaryIdx : "Tidak ditemukan"));

        // Insertion
        arr = ArrayOperations.insert(arr, 2, 25);
        System.out.println("Array setelah insert 25 di index 2 : " + ArrayOperations.arrayToString(arr));

        // Deletion — hapus elemen di index 0 (nilai 10)
        arr = ArrayOperations.delete(arr, 0);
        System.out.println("Array setelah hapus index 0         : " + ArrayOperations.arrayToString(arr));

        // ================================================================
        //  BAGIAN 2 — OPERASI DASAR ARRAYLIST
        // ================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("        OPERASI DASAR ARRAYLIST");
        System.out.println("=".repeat(60));

        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(10, 20, 30, 40, 50));

        // Traversal
        ArrayListOperations.traversal(list);

        // Search
        int listIdx = ArrayListOperations.search(list, 30);
        System.out.println("Search (30): " +
            (listIdx >= 0 ? "Ditemukan di indeks " + listIdx : "Tidak ditemukan"));

        // Add element at specific index
        ArrayListOperations.addElementAt(list, 2, 25);
        System.out.println("ArrayList setelah insert 25 di index 2 : " + list);

        // Remove by value
        ArrayListOperations.removeByValue(list, 10);
        System.out.println("ArrayList setelah hapus nilai 10        : " + list);

        // Sort
        ArrayList<Integer> unsorted = new ArrayList<>(Arrays.asList(50, 10, 40, 20, 30));
        System.out.println("Sebelum sort : " + unsorted);
        ArrayListOperations.sort(unsorted);
        System.out.println("Sesudah sort : " + unsorted);

        // ================================================================
        //  BAGIAN 3 — PERBANDINGAN KINERJA (1000 elemen)
        // ================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("       PERBANDINGAN KINERJA (1000 ELEMEN)");
        System.out.println("=".repeat(60));
        Comparison.printComparisonTable();

        // ================================================================
        //  BAGIAN 4 — ANALISIS SINGKAT
        // ================================================================
        System.out.println("=".repeat(60));
        System.out.println("                ANALISIS");
        System.out.println("=".repeat(60));
        System.out.println("""
            1. MEMORI
               - Array    : Alokasi memori STATIS dan contiguous.
                            Lebih hemat karena tidak ada overhead object.
               - ArrayList: Alokasi DINAMIS dengan internal array + metadata
                            object. Ada overhead capacity management (~50%
                            resize factor saat kapasitas penuh).

            2. AKSES ELEMEN (Random Access)
               - Keduanya O(1) karena index-based access langsung ke memori.

            3. PENCARIAN (Linear)
               - Keduanya O(n) untuk linear search.
               - Array sedikit lebih cepat karena akses memori langsung
                 tanpa layer abstraksi.
               - Binary Search O(log n) hanya untuk sorted array/list.

            4. PENYISIPAN & PENGHAPUSAN (Tengah)
               - Keduanya O(n) karena harus shift elemen.
               - Array  : Pakai System.arraycopy() — sangat efisien di JVM.
               - ArrayList: Internally juga pakai System.arraycopy(),
                            tapi ada overhead boxing Integer vs int.

            5. PENGURUTAN
               - Arrays.sort()      : Dual-Pivot Quicksort → O(n log n).
               - Collections.sort() : TimSort → O(n log n).
               - Performa mirip, tapi Array menghindari unboxing overhead.

            KESIMPULAN:
               Gunakan ARRAY jika ukuran data tetap dan butuh performa
               maksimal (especially untuk primitives).
               Gunakan ARRAYLIST jika butuh ukuran dinamis dan kemudahan
               operasi koleksi (add/remove arbitrary).
            """);
    }
}
