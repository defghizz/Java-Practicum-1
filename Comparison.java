import java.util.ArrayList;
import java.util.Arrays;

public class Comparison {

    private static final int DATA_SIZE = 1000;

    // ==================== BENCHMARK HELPERS ====================

    // Generate array dengan DATA_SIZE elemen berurutan
    private static int[] generateArray(int size) {
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) arr[i] = i + 1;
        return arr;
    }

    // Generate ArrayList dengan DATA_SIZE elemen berurutan
    private static ArrayList<Integer> generateArrayList(int size) {
        ArrayList<Integer> list = new ArrayList<>();
        for (int i = 0; i < size; i++) list.add(i + 1);
        return list;
    }

    // ==================== BENCHMARK METHODS ====================

    public static long benchmarkArrayLinearSearch(int target) {
        int[] arr = generateArray(DATA_SIZE);
        long start = System.nanoTime();
        ArrayOperations.linearSearch(arr, target);
        return System.nanoTime() - start;
    }

    public static long benchmarkArrayBinarySearch(int target) {
        int[] arr = generateArray(DATA_SIZE); // already sorted
        long start = System.nanoTime();
        ArrayOperations.binarySearch(arr, target);
        return System.nanoTime() - start;
    }

    public static long benchmarkArrayListSearch(int target) {
        ArrayList<Integer> list = generateArrayList(DATA_SIZE);
        long start = System.nanoTime();
        ArrayListOperations.search(list, target);
        return System.nanoTime() - start;
    }

    public static long benchmarkArrayInsertion(int index, int value) {
        int[] arr = generateArray(DATA_SIZE);
        long start = System.nanoTime();
        ArrayOperations.insert(arr, index, value);
        return System.nanoTime() - start;
    }

    public static long benchmarkArrayListInsertion(int index, int value) {
        ArrayList<Integer> list = generateArrayList(DATA_SIZE);
        long start = System.nanoTime();
        ArrayListOperations.addElementAt(list, index, value);
        return System.nanoTime() - start;
    }

    public static long benchmarkArrayDeletion(int index) {
        int[] arr = generateArray(DATA_SIZE);
        long start = System.nanoTime();
        ArrayOperations.delete(arr, index);
        return System.nanoTime() - start;
    }

    public static long benchmarkArrayListDeletion(int index) {
        ArrayList<Integer> list = generateArrayList(DATA_SIZE);
        long start = System.nanoTime();
        ArrayListOperations.removeByIndex(list, index);
        return System.nanoTime() - start;
    }

    public static long benchmarkArrayListSort() {
        ArrayList<Integer> list = generateArrayList(DATA_SIZE);
        // Shuffle dulu biar fair
        java.util.Collections.shuffle(list);
        long start = System.nanoTime();
        ArrayListOperations.sort(list);
        return System.nanoTime() - start;
    }

    public static long benchmarkArraySort() {
        int[] arr = generateArray(DATA_SIZE);
        // Shuffle manual
        java.util.Random rng = new java.util.Random(42);
        for (int i = arr.length - 1; i > 0; i--) {
            int j = rng.nextInt(i + 1);
            int tmp = arr[i]; arr[i] = arr[j]; arr[j] = tmp;
        }
        long start = System.nanoTime();
        Arrays.sort(arr);
        return System.nanoTime() - start;
    }

    // ==================== PRINT TABLE ====================

    private static void printDivider() {
        System.out.println("+" + "-".repeat(28) + "+" + "-".repeat(18) + "+" + "-".repeat(18) + "+");
    }

    public static void printComparisonTable() {
        int searchTarget = DATA_SIZE / 2;    // elemen di tengah
        int insertIndex  = DATA_SIZE / 2;
        int deleteIndex  = DATA_SIZE / 2;

        long arrayLinear     = benchmarkArrayLinearSearch(searchTarget);
        long arrayBinary     = benchmarkArrayBinarySearch(searchTarget);
        long arrayListSearch = benchmarkArrayListSearch(searchTarget);
        long arrayInsert     = benchmarkArrayInsertion(insertIndex, 9999);
        long alInsert        = benchmarkArrayListInsertion(insertIndex, 9999);
        long arrayDelete     = benchmarkArrayDeletion(deleteIndex);
        long alDelete        = benchmarkArrayListDeletion(deleteIndex);
        long arraySort       = benchmarkArraySort();
        long alSort          = benchmarkArrayListSort();

        System.out.println("\n╔══════════════════════════════════════════════════════════════╗");
        System.out.println("║        PERBANDINGAN KINERJA ARRAY vs ARRAYLIST               ║");
        System.out.printf ("║              (Data Size: %-5d elemen)                        ║%n", DATA_SIZE);
        System.out.println("╚══════════════════════════════════════════════════════════════╝");

        printDivider();
        System.out.printf("| %-26s | %-16s | %-16s |%n", "Operasi", "Array (ns)", "ArrayList (ns)");
        printDivider();
        System.out.printf("| %-26s | %,16d | %-16s |%n", "Linear Search",        arrayLinear,     arrayListSearch + " (indexOf)");
        System.out.printf("| %-26s | %,16d | %-16s |%n", "Binary Search",        arrayBinary,     "N/A");
        System.out.printf("| %-26s | %,16d | %,16d |%n", "Insertion (mid index)", arrayInsert,    alInsert);
        System.out.printf("| %-26s | %,16d | %,16d |%n", "Deletion (mid index)",  arrayDelete,    alDelete);
        System.out.printf("| %-26s | %,16d | %,16d |%n", "Sort",                  arraySort,      alSort);
        printDivider();

        System.out.println("\nKeterangan:");
        System.out.println("  * Binary Search hanya berlaku pada Array yang sudah ter-sort.");
        System.out.println("  * ArrayList indexOf() = linear search internal.");
        System.out.println("  * Waktu dalam nanosecond (ns). 1 ms = 1.000.000 ns.");
        System.out.printf ("  * Search target: %d | Insert/Delete index: %d%n%n", searchTarget, insertIndex);
    }
}
