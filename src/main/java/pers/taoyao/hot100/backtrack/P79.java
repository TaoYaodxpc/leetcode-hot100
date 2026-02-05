package pers.taoyao.hot100.backtrack;

/**
 *
 * @author admin
 * @date 2025/11/14
 * @Version v1.0
 * @description
 */
public class P79 {

    int[] dx = {1, 0, -1, 0};
    int[] dy = {0, 1, 0, -1};

    boolean ans = false;

    public boolean exist(char[][] board, String word) {
        int row = board.length, col = board[0].length;
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                if (word.charAt(0) == board[i][j]) {
                    char temp = board[i][j];
                    board[i][j] = '0';
                    dfs(board, word, 1, i, j);
                    board[i][j] = temp;
                }
            }
        }
        return ans;
    }

    private void dfs(char[][] board, String word, int index, int x, int y) {
        if (ans) return;
        if (index > word.length()) {
            return;
        } else if (index == word.length()) {
            ans = true;
            return;
        }
        for (int i = 0; i < 4; i++) {
            int tempX = x + dx[i];
            int tempY = y + dy[i];
            if (tempX < 0 || tempX >= board.length
                    || tempY < 0 || tempY >= board[0].length
                    || board[tempX][tempY] == '0'
                    || board[tempX][tempY] != word.charAt(index)) {
                continue;
            }
            char temp = board[tempX][tempY];
            board[tempX][tempY] = '0';
            dfs(board, word, index + 1, tempX, tempY);
            board[tempX][tempY] = temp;
        }
    }
}
