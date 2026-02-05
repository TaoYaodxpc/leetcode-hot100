package pers.taoyao.hot100.binarysearch;

/**
 *
 * @author admin
 * @date 2025/11/15
 * @Version v1.0
 * @description
 */
public class P74 {

    public boolean searchMatrix(int[][] matrix, int target) {
        int row = matrix.length, col = matrix[0].length;
        int r = 0, c = col - 1;
        while (r < row && c >= 0) {
            if (matrix[r][c] < target) {
                r++;
            } else if (matrix[r][c] > target) {
                c--;
            } else {
                return true;
            }
        }
        return false;
    }

    public boolean searchMatrixBinary(int[][] matrix, int target) {
        int row = matrix.length, col = matrix[0].length;
        int l = 0, r = row * col - 1;
        while (l <= r) {
            int mid = (l + r) >> 1;
            if (matrix[mid / col][mid % col] > target) {
                r = mid - 1;
            } else if (matrix[mid / col][mid % col] < target) {
                l = mid + 1;
            } else {
                return true;
            }
        }
        return false;
    }
}
