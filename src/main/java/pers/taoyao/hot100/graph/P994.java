package pers.taoyao.hot100.graph;

import java.util.ArrayDeque;
import java.util.Queue;

/**
 *
 * @author admin
 * @date 2025/11/12
 * @Version v1.0
 * @description
 */
public class P994 {

    int[] dx = {1, 0, -1, 0};
    int[] dy = {0, 1, 0, -1};

    public int orangesRotting(int[][] grid) {
        Queue<int[]> queue = new ArrayDeque<>();
        int m = grid.length, n = grid[0].length;
        int[][] path = new int[m][n];
        int ans = 0, cnt = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 2) {
                    queue.offer(new int[]{i, j});
                }
                if (grid[i][j] != 0) {
                    cnt++;
                }
            }
        }
        while (!queue.isEmpty()) {
            int[] arr = queue.poll();
            cnt--;
            for (int i = 0; i < dx.length; i++) {
                int tempX = arr[0] + dx[i];
                int tempY = arr[1] + dy[i];
                if (tempX < 0 || tempX >= m || tempY < 0 || tempY >= n || grid[tempX][tempY] != 1) {
                    continue;
                }
                queue.offer(new int[]{tempX, tempY});
                path[tempX][tempY] += path[arr[0]][arr[1]] + 1;
                grid[tempX][tempY] = 2;
                ans = Math.max(ans, path[tempX][tempY]);
            }
        }
        return cnt == 0 ? ans : -1;
    }

    public static void main(String[] args) {
        P994 p994 = new P994();
        int[][] grid = {{2,1,1},{1,1,0},{0,1,1}};
        p994.orangesRotting(grid);
    }
}
