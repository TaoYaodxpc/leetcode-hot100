package pers.taoyao.window;

/**
 *
 * @author admin
 * @date 2026/1/24
 * @Version v1.0
 * @description
 */
public class P2106 {

    public int maxTotalFruits(int[][] fruits, int startPos, int k) {
        int sum = 0;
        int l = 0;
        // 找到左侧可以到达的起始位置
        while (l < fruits.length && fruits[l][0] < startPos - k) {
            l++;
        }
        int i = l;
        // 计算从起始位置到 startPos 前的水果总数
        for (; i < fruits.length && fruits[i][0] <= startPos; i++) {
            sum += fruits[i][1];
        }
        int ans = sum;
        // 不断移动 l 和 r，计算能否拿到 [l, r] 区间内的所有水果
        for (int r = i; r < fruits.length && l <= r; ) {
            int step = 0;
            while (step < k && r < fruits.length) {
                int lDistance = Math.max(startPos - fruits[l][0], 0);
                int rDistance = fruits[r][0] - startPos;
                if (lDistance > rDistance) {
                    step = rDistance * 2 + lDistance;
                } else {
                    step = lDistance * 2 + rDistance;
                }
                if (step <= k) {
                    sum += fruits[r][1];
                    ans = Math.max(ans, sum);
                    r++;
                }
            }
            if (fruits[l][0] < startPos) {
                sum -= fruits[l][1];
            }
            l++;
        }
        return ans;
    }

    public static void main(String[] args) {
        P2106 p2106 = new P2106();
        int[][] fruits = {{0,9},{4,1},{5,7},{6,2},{7,4},{10,9}};
        int startPos = 5, k = 4;
        p2106.maxTotalFruits(fruits, startPos, k);
    }
}
