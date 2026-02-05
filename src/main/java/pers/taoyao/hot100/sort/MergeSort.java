package pers.taoyao.hot100.sort;

import java.util.Arrays;
import java.util.List;

/**
 *
 * @author admin
 * @date 2025/11/7
 * @Version v1.0
 * @description
 */
public class MergeSort {

    public static void mergeSort(int[] arr, int l, int r) {
        if (l < r) {
            int mid = (l + r) >> 1;
            mergeSort(arr, l, mid);
            mergeSort(arr, mid + 1, r);

            // 合并
            int[] temp = new int[r - l + 1];
            int li = l, ri = mid + 1, cnt = 0;
            while (li <= mid && ri <= r) {
                if (arr[li] < arr[ri]) {
                    temp[cnt++] = arr[li++];
                } else {
                    temp[cnt++] = arr[ri++];
                }
            }
            while (li <= mid) {
                temp[cnt++] = arr[li++];
            }
            while (ri <= r) {
                temp[cnt++] = arr[ri++];
            }
            int k = 0;
            for (int i = l; i <= r; i++) {
                arr[i] = temp[k++];
            }
        }
    }

    public static void main(String[] args) {
        int[] arr = {3, 1, 4, 6, 5};
        mergeSort(arr, 0, arr.length - 1);
        System.out.println(List.of(arr).toString());
    }
}
