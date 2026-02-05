package pers.taoyao.hot100.matrix;

import java.util.Arrays;

/**
 *
 * @author admin
 * @date 2025/11/5
 * @Version v1.0
 * @description
 */
public class P48 {

    public void rotate(int[][] matrix) {
        int n = matrix.length;
        int[][] newMatrix = new int[n][n];
        int ni = 0, nj = 0;
        for (int j = 0; j < n; j++) {
            for (int i = n - 1; i >= 0; i--) {
                newMatrix[ni][nj] = matrix[i][j];
                nj++;
            }
            nj = 0;
            ni++;
        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = newMatrix[i][j];
            }
        }
    }

    public void rotateT(int[][] matrix) {
        int n = matrix.length;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n / 2; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[i][n - j - 1];
                matrix[i][n - j - 1] = temp;
            }
        }
    }

}
