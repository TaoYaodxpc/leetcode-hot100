package pers.taoyao.a150;

/**
 *
 * @author admin
 * @date 2025/12/2
 * @Version v1.0
 * @description
 */
public class P150 {

    public void gameOfLife(int[][] board) {
        int row = board.length, col = board[0].length;
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                // 统计活细胞个数，2 表示死细胞复活，-1 表示活细胞死亡
                int live = 0;
                for (int x = i - 1; x < i + 2; x++) {
                    for (int y = j - 1; y < j + 2; y++) {
                        if (x < 0 || x >= row || y < 0 || y >= col || (x == i && y == j)) {
                            continue;
                        }
                        if (board[x][y] == 1 || board[x][y] == -1) {
                            live++;
                        }
                    }
                }
                if (live < 2 && board[i][j] == 1) {
                    board[i][j] = -1;
                } else if (live == 3 && board[i][j] == 0) {
                    board[i][j] = 2;
                } else if (live > 3 && board[i][j] == 1) {
                    board[i][j] = -1;
                }
            }
        }
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                if (board[i][j] == 2) {
                    board[i][j] = 1;
                }
                if (board[i][j] == -1) {
                    board[i][j] = 0;
                }
            }
        }
    }
}
