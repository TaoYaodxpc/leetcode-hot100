package pers.taoyao.a150;

/**
 *
 * @author admin
 * @date 2025/12/1
 * @Version v1.0
 * @description
 */
public class P36 {

    int[][] row = new int[10][10];
    int[][] col = new int[10][10];
    int[][][] grid = new int[4][4][10];

    public boolean isValidSudoku(char[][] board) {
        int len = 9;
        for (int i = 0; i < len; i++) {
            for (int j = 0; j < len; j++) {
                if (Character.isDigit(board[i][j])) {
                    int x = board[i][j] - '0';
                    row[i][x]++;
                    col[j][x]++;
                    grid[i / 3][j / 3][x]++;
                    if (row[i][x] > 1 || col[j][x] > 1 || grid[i / 3][j / 3][x] > 1) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

}
