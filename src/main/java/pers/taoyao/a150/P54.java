package pers.taoyao.a150;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author admin
 * @date 2025/12/2
 * @Version v1.0
 * @description
 */
public class P54 {

    int[] dy = {1, 0, -1, 0};
    int[] dx = {0, 1, 0, -1};

    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> res = new ArrayList<>();
        int row = matrix.length, col = matrix[0].length;
        int len = row * col;
        int x = 0, y = 0, cnt = 0;
        res.add(matrix[0][0]);
        matrix[0][0] = 200;
        for (int k = 1; k < len;) {
            int tempX = x + dx[cnt % 4];
            int tempY = y + dy[cnt % 4];
            if (tempX < 0 || tempX >= row || tempY < 0 || tempY >= col || matrix[tempX][tempY] == 200) {
                cnt++;
                continue;
            }
            x = tempX;
            y = tempY;
            res.add(matrix[x][y]);
            matrix[x][y] = 200;
            k++;
        }
        return res;
    }

    public static void main(String[] args) {
        P54 p54 = new P54();
        int[][] matrix = {{1,2,3},{4,5,6},{7,8,9}};
        p54.spiralOrder(matrix);
    }
}
