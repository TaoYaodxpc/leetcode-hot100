package pers.taoyao.acompetition.s450;

import java.util.*;

/**
 *
 * @author admin
 * @date 2025/12/9
 * @Version v1.0
 * @description
 */
public class P3552 {

    int[] dx = {1, 0, -1, 0}; // m
    int[] dy = {0, 1, 0, -1}; // n

    public int minMoves(String[] matrix) {
        int m = matrix.length, n = matrix[0].length();
        List<int[]>[] pos = new ArrayList[26];
        Arrays.setAll(pos, p -> new ArrayList<>());
        // 记录字母的位置
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (Character.isLetter(matrix[i].charAt(j))) {
                    pos[matrix[i].charAt(j) - 'A'].addLast(new int[]{i, j});
                }
            }
        }
        int[][] dis = new int[m][n];
        Arrays.stream(dis).forEach(d -> Arrays.fill(d, Integer.MAX_VALUE));
        dis[0][0] = 0;
        Deque<int[]> queue = new ArrayDeque<>();
        queue.addLast(new int[]{0, 0});
        while (!queue.isEmpty()) {
            int x = queue.peekFirst()[0];
            int y = queue.pollFirst()[1];

            int d = dis[x][y];

            if (x == m - 1 && y == n - 1) {
                return d;
            }
            char c = matrix[x].charAt(y);
            // 使用所有传送门
            if (Character.isLetter(c)) {
                for (int[] p : pos[c - 'A']) {
                    int px = p[0], py = p[1];
                    if (d < dis[px][py]) {
                        dis[px][py] = d;
                        queue.addFirst(new int[]{px, py});
                    }
                }
                pos[c - 'A'].clear();
            }

            for (int i = 0; i < dx.length; i++) {
                int tempX = x + dx[i];
                int tempY = y + dy[i];

                if (tempX < 0 || tempX >= m || tempY < 0 || tempY >= n || matrix[tempX].charAt(tempY) == '#' || d + 1 >= dis[tempX][tempY]) {
                    continue;
                }
                dis[tempX][tempY] = d + 1;
                queue.addLast(new int[]{tempX, tempY});
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        P3552 p3552 = new P3552();
        String[] matrix = {".FB",".#.","GB."};
        p3552.minMoves(matrix);
    }
}
