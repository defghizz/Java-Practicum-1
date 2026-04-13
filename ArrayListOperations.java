import java.util.ArrayList;
import java.util.Collections;

public class ArrayListOperations {

    // ==================== ADD ELEMENT ====================
    public static void addElement(ArrayList<Integer> list, int value) {
        list.add(value);
    }

    // Tambah di posisi tertentu
    public static void addElementAt(ArrayList<Integer> list, int index, int value) {
        list.add(index, value);
    }

    // ==================== REMOVE ELEMENT ====================
    // Hapus berdasarkan value (bukan index)
    public static boolean removeByValue(ArrayList<Integer> list, int value) {
        return list.remove(Integer.valueOf(value));
    }

    // Hapus berdasarkan index
    public static void removeByIndex(ArrayList<Integer> list, int index) {
        if (index >= 0 && index < list.size()) {
            list.remove(index);
        } else {
            System.out.println("Index tidak valid!");
        }
    }

    // ==================== SEARCH ====================
    public static int search(ArrayList<Integer> list, int target) {
        return list.indexOf(target);
    }

    // ==================== SORT ====================
    public static void sort(ArrayList<Integer> list) {
        Collections.sort(list);
    }

    // ==================== TRAVERSAL ====================
    public static void traversal(ArrayList<Integer> list) {
        System.out.println("ArrayList Traversal: " + list);
    }
}
