package pers.taoyao.acompetition.s478;

import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author admin
 * @date 2025/12/7
 * @Version v1.0
 * @description
 */
public class P3761 {

    public int minMirrorPairDistance(int[] nums) {
        Map<Integer, Integer> indexMap = new HashMap<>();
        int len = nums.length, ans = len;
        for (int i = 0; i < len; i++) {
            StringBuffer nsr = new StringBuffer(Integer.toString(nums[i])).reverse();
            int x = 0;
            for (int j = nsr.length() - 1; j >= 0; j--) {
                x += (int) ((nsr.charAt(j) - '0') * Math.pow(10, nsr.length() - j - 1));
            }
            Integer l = indexMap.getOrDefault(nums[i], -len);
            ans = Math.min(ans, i - l);
            indexMap.put(x, i);
        }
        return ans == len ? -1 : ans;
    }

    public int minMirrorPairDistanceBetter(int[] nums) {
        Map<String, Integer> indexMap = new HashMap<>();
        int len = nums.length, ans = len;
        for (int i = 0; i < len; i++) {
            Integer l = indexMap.getOrDefault(Integer.toString(nums[i]), -len);
            ans = Math.min(ans, i - l);
            while (nums[i] % 10 == 0) {
                nums[i] /= 10;
            }
            indexMap.put(new StringBuffer(Integer.toString(nums[i])).reverse().toString(), i);
        }
        return ans == len ? -1 : ans;
    }

    public int minMirrorPairDistanceBest(int[] nums) {
        int len = nums.length, ans = len;
        Map<Integer, Integer> indexMap = new HashMap<>(len);
        for (int i = 0; i < len; i++) {
            Integer l = indexMap.getOrDefault(nums[i], -len);
            ans = Math.min(ans, i - l);
            int rev = 0;
            for (; nums[i] > 0; nums[i] /= 10) {
                rev = rev * 10 + nums[i] % 10;
            }
            indexMap.put(rev, i);
        }
        return ans == len ? -1 : ans;
    }
}
