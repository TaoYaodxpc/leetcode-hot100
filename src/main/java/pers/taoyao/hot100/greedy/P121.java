package pers.taoyao.hot100.greedy;

/**
 *
 * @author admin
 * @date 2025/11/19
 * @Version v1.0
 * @description
 */
public class P121 {

    public int maxProfit(int[] prices) {
        int ans = 0, minPrice = prices[0];
        for (int i = 1; i < prices.length; i++) {
            ans = Math.max(ans, prices[i] - minPrice);
            minPrice = Math.min(minPrice, prices[i]);
        }
        return ans;
    }
}
