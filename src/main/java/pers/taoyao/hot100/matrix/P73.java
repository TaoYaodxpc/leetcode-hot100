package pers.taoyao.hot100.matrix;

import java.util.Arrays;

/**
 *
 * @author admin
 * @date 2025/11/11
 * @Version v1.0
 * @description
 */
public class P73 {

    public void setZeroes(int[][] matrix) {
        boolean row_flag = false, col_flag = false;
        int row_len = matrix.length, col_len = matrix[0].length;
        // 1. 首先标记，第一行和第一列是否有 0
        for (int i = 0; i < row_len; i++) {
            if (matrix[i][0] == 0) {
                row_flag = true;
                break;
            }
        }
        for (int i = 0; i < col_len; i++) {
            if (matrix[0][i] == 0) {
                col_flag = true;
                break;
            }
        }
        // 2. 对于其它行的零，matrix[i][j] = 0，则把 matrix[i][0] 和 matrix[0][j] 标记为 0
        for (int i = 1; i < row_len; i++) {
            for (int j = 1; j < col_len; j++) {
                if (matrix[i][j] == 0) {
                    matrix[i][0] = 0;
                    matrix[0][j] = 0;
                }
            }
        }
        // 3. 遍历并标记
        for (int i = 1; i < row_len; i++) {
            for (int j = 1; j < col_len; j++) {
                if (matrix[i][0] == 0 || matrix[0][j] == 0) {
                    matrix[i][j] = 0;
                }
            }
        }
        // 4. 处理第一行和第一列
        if (col_flag) {
            Arrays.fill(matrix[0], 0);
        }
        if (row_flag) {
            for (int i = 0; i < row_len; i++) {
                matrix[i][0] = 0;
            }
        }
    }
}
