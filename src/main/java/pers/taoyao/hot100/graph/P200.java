package pers.taoyao.hot100.graph;

/**
 *
 * @author admin
 * @date 2025/11/12
 * @Version v1.0
 * @description
 */
public class P200 {

    int[] dx = {1, 0, -1, 0};
    int[] dy = {0, 1, 0, -1};

    public int numIslands(char[][] grid) {
        int row = grid.length, col = grid[0].length;
        int ans = 0;
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                if (grid[i][j] == '1') {
                    ans++;
                    dfs(grid, i, j);
                }
            }
        }
        return ans;
    }

    private void dfs(char[][] grid, int x, int y) {
        grid[x][y] = '0';
        for (int i = 0; i < dx.length; i++) {
            int tempX = x + dx[i];
            int tempY = y + dy[i];
            if (tempX < 0 || tempX >= grid.length || tempY < 0 || tempY >= grid[0].length || grid[tempX][tempY] == '0') {
                continue;
            }
            grid[x][y] = '0';
            dfs(grid, tempX, tempY);
        }
    }
}
