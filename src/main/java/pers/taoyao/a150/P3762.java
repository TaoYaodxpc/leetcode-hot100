package pers.taoyao.a150;

import com.sun.source.tree.Tree;

import java.util.Arrays;

/**
 *
 * @author admin
 * @date 2025/12/2
 * @Version v1.0
 * @description
 */
public class P3762 {

    public long[] minOperations(int[] nums, int k, int[][] queries) {
        int len = queries.length;
        long[] res = new long[len];
        for (int i = 0; i < len; i++) {
            int l = queries[i][0], r = queries[i][1];
            int[] temp = Arrays.copyOfRange(nums, l, r + 1);
            Arrays.sort(temp);
            int mid = temp.length / 2;
            long sum = 0;
            for (int j = 0; j < temp.length; j++) {
                if (temp[j] == temp[mid]) {
                    continue;
                }
                if (Math.abs(temp[mid] - temp[j]) % k != 0) {
                    sum = -1;
                    break;
                }
                sum += Math.abs(temp[mid] - temp[j]) / k;
            }
            res[i] = sum;
        }
        return res;
    }

    public static void main(String[] args) {
        P3762 p3762 = new P3762();
        int[] nums = {1,4,7};
        int[][] queries = {{0,1},{0,2}};
        p3762.minOperations(nums, 3 , queries);
    }
}
