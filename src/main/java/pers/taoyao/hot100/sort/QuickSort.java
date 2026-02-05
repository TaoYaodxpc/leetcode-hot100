package pers.taoyao.hot100.sort;

import java.util.List;

/**
 *
 * @author admin
 * @date 2025/11/7
 * @Version v1.0
 * @description
 */
public class QuickSort {

    private static void swap(int[] arr, int l, int r) {
        int temp = arr[l];
        arr[l] = arr[r];
        arr[r] = temp;
    }

    private static int partition(int[] arr, int l, int r) {
        int p = arr[l];
        while (l < r) {
            while (l < r && arr[r] >= p) r--;
            swap(arr, l, r);
            while (l < r && arr[l] <= p) l++;
            swap(arr, l, r);
        }
        return l;
    }

    private static void quickSort(int[] arr, int l, int r) {
        if (l < r) {
            int p = partition(arr, l, r);
            quickSort(arr, l, p - 1);
            quickSort(arr, p + 1, r);
        }
    }

    public static void main(String[] args) {
        int[] arr = {3, 1, 4, 6, 5};
        quickSort(arr, 0, arr.length - 1);
        System.out.println(List.of(arr).toString());
    }
}
