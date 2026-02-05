package pers.taoyao.acompetition.s450;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author admin
 * @date 2025/12/9
 * @Version v1.0
 * @description
 */
public class P3551 {

    public int minSwaps(int[] nums) {
        int len = nums.length;
        Map<Integer, Integer> mp = new HashMap<>(); // num -> temp;
        Integer[] numsTemp = new Integer[len];
        for (int i = 0; i < len; i++) {
            numsTemp[i] = nums[i];
        }
        for (int num : nums) {
            int sum = 0, temp = num;
            while (temp != 0) {
                sum += temp % 10;
                temp /= 10;
            }
            mp.put(num, sum);
        }
        Arrays.sort(numsTemp, (o1, o2) -> mp.get(o1).equals(mp.get(o2)) ? Integer.compare(o1, o2) : Integer.compare(mp.get(o1), mp.get(o2)));
        for (int i = 0; i < len; i++) {
            mp.put(numsTemp[i], i);
        }
        int cnt = 0;
        for (int i = 0; i < len;) {
            Integer index = mp.get(nums[i]);
            if (index != i) {
                int temp = nums[index];
                nums[index] = nums[i];
                nums[i] = temp;
                cnt++;
            } else {
                i++;
            }
        }
        return cnt;
    }
}
