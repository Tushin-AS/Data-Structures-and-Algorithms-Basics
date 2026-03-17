/**
 * ! Quick Sort
 */

public class Test04 {

    public static int partition(int[] array, int l, int h) {
        int pivot = array[l];
        int i = l;
        int j = h;

        while (i < j) {

            while (i <= h && array[i] <= pivot) {
                i++;
            }

            while (j >= l && array[j] > pivot) {
                j--;
            }

            if (i < j) {
                int temp = array[i];
                array[i] = array[j];
                array[j] = temp;
            }
        }

        int temp = array[l];
        array[l] = array[j];
        array[j] = temp;

        return j;
    }

    public static void quickSort(int[] array, int l, int h) {
        if (l < h) {
            int j = partition(array, l, h);
            quickSort(array, l, j - 1);
            quickSort(array, j + 1, h);
        }
    }

    public static void printArray(int[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {

        int[] array = {10, 9, 8, 7, 6, 5, 4, 3, 2, 1};

        System.out.println("Unsorted Array:");
        printArray(array);

        quickSort(array, 0, array.length - 1);

        System.out.println("Sorted Array:");
        printArray(array);
    }
}