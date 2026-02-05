package pers.taoyao.a150;

import java.util.Arrays;
import java.util.List;

/**
 *
 * @author admin
 * @date 2025/12/2
 * @Version v1.0
 * @description
 */
public class P48 {

    public void rotate(int[][] matrix) {
        int row = matrix.length, col = matrix[0].length;
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < i; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }
        Arrays.stream(matrix).forEach(m -> {
            for (int i = 0; i < m.length / 2; i++) {
                int temp = m[i];
                m[i] = m[m.length - i - 1];
                m[m.length - i - 1] = temp;
            }
        });
    }
}
