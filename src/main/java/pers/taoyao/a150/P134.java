package pers.taoyao.a150;

/**
 *
 * @author admin
 * @date 2025/11/29
 * @Version v1.0
 * @description
 */
public class P134 {

    public int canCompleteCircuit(int[] gas, int[] cost) {
        int len = gas.length;
        for (int i = 0; i < len; i++) {
            int cnt = 0, sum_gas = 0, sum_cost = 0;
            if (gas[i] < cost[i]) {
                continue;
            }
            while (cnt < len) {
                int index = (i + cnt) % len;
                sum_gas += gas[index];
                sum_cost += cost[index];
                if (sum_gas < sum_cost) {
                    break;
                }
                cnt++;
            }
            if (cnt == len) {
                return i;
            } else {
                i = i + cnt;
            }
        }
        return -1;
    }

}
