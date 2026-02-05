package pers.taoyao.hot100.matrix;

/**
 *
 * @author admin
 * @date 2025/11/5
 * @Version v1.0
 * @description
 */
public class P240 {

    int[][] matrix = {{1,4,7,11,15},{2,5,8,12,19},{3,6,9,16,22},{10,13,14,17,24},{18,21,23,26,30}};
    // int[][] matrix = {{1,2,3,4,5},{6,7,8,9,10},{11,12,13,14,15},{16,17,18,19,20},{21,22,23,24,25}};
    // int[][] matrix = {{-5}};
    // int[][] matrix = {{5},{6}};
    public boolean searchMatrixTree(int target) {
        // 小：左   大：下
        int rows = matrix.length;
        int cols = matrix[0].length;
        int r = 0, c = cols - 1;
        while (r >= 0 && r < rows && c >= 0 && c < cols) {
            if (target < matrix[r][c]) {
                c--;
            } else if (target > matrix[r][c]) {
                r++;
            } else {
                return true;
            }
        }
        return false;
    }

    public boolean searchMatrix(int target) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int[] temp = new int[rows];
        for (int i = 0; i < rows; i++) {
            temp[i] = matrix[i][0];
        }
        int r = binarySearch(temp, 0, rows, target);
        if (r >= 0 && r < rows)
            if (matrix[r][0] == target)
                return true;
        if (r == rows)
            r--;
        for (int i = 0; i <= r; i++) {
            int c = binarySearch(matrix[i], 0, cols, target);
            if (c >= 0 && c < cols)
                if (matrix[i][c] == target) {
                    return true;
                }
        }
        return false;
    }

    public int binarySearch(int[] arr, int l, int r, int target) {
        while (l < r) {
            int mid = (l + r) >> 1;
            if (arr[mid] > target) {
                r = mid - 1;
            } else if (arr[mid] < target) {
                l = mid + 1;
            } else {
                return mid;
            }
        }
        return l;
    }

    public static void main(String[] args) {
        P240 p240 = new P240();
        p240.searchMatrix(20);
    }
}
