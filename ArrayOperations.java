public class ArrayOperations {

    // ==================== TRAVERSAL ====================
    public static void traversal(int[] arr) {
        System.out.print("Array Traversal: [");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) System.out.print(", ");
        }
        System.out.println("]");
    }

    // ==================== LINEAR SEARCH ====================
    public static int linearSearch(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) return i;
        }
        return -1;
    }

    // ==================== BINARY SEARCH ====================
    // Array harus sudah dalam keadaan sorted
    public static int binarySearch(int[] arr, int target) {
        int low = 0, high = arr.length - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (arr[mid] == target)      return mid;
            else if (arr[mid] < target)  low = mid + 1;
            else                         high = mid - 1;
        }
        return -1;
    }

    // ==================== INSERTION ====================
    // Menyisipkan nilai pada posisi (index) tertentu; returns array baru dengan size+1
    public static int[] insert(int[] arr, int index, int value) {
        int[] newArr = new int[arr.length + 1];
        // Salin elemen sebelum index
        System.arraycopy(arr, 0, newArr, 0, index);
        // Sisipkan nilai baru
        newArr[index] = value;
        // Salin elemen setelah index
        System.arraycopy(arr, index, newArr, index + 1, arr.length - index);
        return newArr;
    }

    // ==================== DELETION ====================
    // Menghapus elemen pada index tertentu; returns array baru dengan size-1
    public static int[] delete(int[] arr, int index) {
        if (index < 0 || index >= arr.length) {
            System.out.println("Index tidak valid!");
            return arr;
        }
        int[] newArr = new int[arr.length - 1];
        System.arraycopy(arr, 0, newArr, 0, index);
        System.arraycopy(arr, index + 1, newArr, index, arr.length - index - 1);
        return newArr;
    }

    // ==================== HELPER: Print Array ====================
    public static String arrayToString(int[] arr) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < arr.length; i++) {
            sb.append(arr[i]);
            if (i < arr.length - 1) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }
}
