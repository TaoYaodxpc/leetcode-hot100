package pers.taoyao.window;

import java.util.Arrays;
import java.util.Comparator;

/**
 *
 * @author admin
 * @date 2026/1/24
 * @Version v1.0
 * @description
 */
public class P2271 {

    public int maximumWhiteTiles(int[][] tiles, int carpetLen) {
        Arrays.sort(tiles, Comparator.comparingInt(o -> o[0]));
        int maxRange = tiles[0][0] + carpetLen - 1;
        int sum = 0, ans = 0;
        int l = 0;
        for (int r = 0; r < tiles.length; ) {
            if (carpetLen <= tiles[l][1] - tiles[l][0] + 1) {
                return carpetLen;
            }
            while (r < tiles.length && tiles[r][1] < maxRange) {
                sum += tiles[r][1] - tiles[r][0] + 1;
                r++;
            }
            if (r < tiles.length && tiles[r][0] <= maxRange) {
                ans = Math.max(ans, sum + maxRange - tiles[r][0] + 1);
            } else {
                ans = Math.max(ans, sum);
            }
            sum -= (tiles[l][1] - tiles[l][0] + 1);
            l++;
            if (l < tiles.length) {
                maxRange = carpetLen + tiles[l][0] - 1;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        P2271 p2271 = new P2271();
        int[][] tiles = {{1,5},{10,11},{12,18},{20,25},{30,32}};
        int carpetLen = 10;
        p2271.maximumWhiteTiles(tiles, carpetLen);
    }
}
