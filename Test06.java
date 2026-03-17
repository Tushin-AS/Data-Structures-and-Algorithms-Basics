/**
 * ! Radix Sort 
 * ? using Bubble Sort
 */

import java.util.ArrayList;

public class Test06 {

    // ---- Bubble Sort ----
    public static void bubbleSort(int[] array) {
        int n = array.length;
        boolean swapped;

        for (int i = 1; i < n; i++) {
            swapped = false;
            for (int j = 0; j < n - i; j++) {
                if (array[j] > array[j + 1]) {
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) break;
        }
    }

    // 👉 Radix Sort
    public static void radixSort(int[] arr) {
        int max = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }

        int exp = 1;

        while (max / exp > 0) {
            ArrayList<ArrayList<Integer>> buckets = new ArrayList<>();
            for (int i = 0; i < 10; i++) {
                buckets.add(new ArrayList<>());
            }

            for (int num : arr) {
                int index = (num / exp) % 10;
                buckets.get(index).add(num);
            }

            int k = 0;

            for (ArrayList<Integer> bucket : buckets) {

                int size = bucket.size();
                int[] tempArray = new int[size];

                for (int i = 0; i < size; i++) {
                    tempArray[i] = bucket.get(i);
                }

                bubbleSort(tempArray);

                for (int num : tempArray) {
                    arr[k++] = num;
                }
            }

            exp *= 10;
        }
    }

    public static void printArray(int[] arr) {
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[] myArray = {170, 45, 75, 90, 802, 24, 2, 66};

        System.out.println("Original array:");
        printArray(myArray);

        radixSort(myArray);

        System.out.println("Sorted array:");
        printArray(myArray);
    }
}