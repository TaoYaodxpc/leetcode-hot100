package pers.taoyao.hot100.matrix;

import java.util.ArrayList;
import java.util.List;

public class P54 {

    int[][] matrix = {{1,2,3},{4,5,6},{7,8,9}};

    /**
     * 利用 4 个变量表示边界
     * @return
     */
    public List<Integer> spiralOrder() {
        // 1. 初始化走的方向（右、下、左、上）
        int[] dx = {1, 0, -1, 0};
        int[] dy = {0, 1, 0, -1};
        int[] step = {1, 0, 0, 0}; // 控制 边界的改变
        List<Integer> ans = new ArrayList<>(); // 结果列表
        int left = 0;
        int right = matrix[0].length - 1;
        int top = 0;
        int bottom = matrix.length - 1;
        int index = 0;
        int i = 0, j = 0; // 遍历到的位置
        while (left <= right && top <= bottom) {
            // 2. 沿着此时 index 的方向一直走，直到越界
            while (i >= left && i <= right && j <= bottom && j >= top) {
                ans.add(matrix[j][i]);
                i += dx[index];
                j += dy[index];
            }
            // 3. 需要回溯到越界前的状态
            i -= dx[index];
            j -= dy[index];

            // 4. 更新边界值，每次转向只会更新一个边界
            top += step[index];
            right -= step[(index + 3) % 4];
            bottom -= step[(index + 2) % 4];
            left += step[(index + 1) % 4];

            // 5. 改变方向
            index = (index + 1) % 4;

            // 6. 要先转入要走的方向，不然 while 循环进不去
            i += dx[index];
            j += dy[index];
        }
        return ans;
    }

    /**
     * 利用矩阵本身标记走过的位置
     * @return
     */
    public List<Integer> spiralOrderTotal() {
        // 1. 初始化走的方向（右、下、左、上）
        int[] dx = {1, 0, -1, 0};
        int[] dy = {0, 1, 0, -1};
        List<Integer> ans = new ArrayList<>();
        int row_size = matrix.length;
        int col_size = matrix[0].length;
        int total = row_size * col_size;
        int directIndex = 0;
        int x = 0, y = 0;
        for (int i = 0; i < total; i++) {
            // 2. 加入结果
            ans.add(matrix[y][x]);
            // 3. 标记该节点已经走过了
            matrix[y][x] = 200;
            // 4. 判断下一步是否越界
            int nextX = x + dx[directIndex];
            int nextY = y + dy[directIndex];
            if (nextX < 0 || nextY < 0 || nextY >= row_size || nextX >= col_size || matrix[nextY][nextX] == 200) {
                directIndex = (directIndex + 1) % 4; // 越界则更新方向
            }
            x = x + dx[directIndex];
            y = y + dy[directIndex];
        }
        return ans;
    }

    public static void main(String[] args) {
        P54 p54 = new P54();
        p54.spiralOrderTotal();
    }
}