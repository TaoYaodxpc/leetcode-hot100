package pers.taoyao.acompetition.s479;

import java.util.*;

/**
 *
 * @author admin
 * @date 2025/12/7
 * @Version v1.0
 * @description
 */
public class Q1 {

    public int[] sortByReflection(int[] nums) {
        int len = nums.length;
        Map<Integer, Integer> mp = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            String b = Integer.toBinaryString(nums[i]);
            StringBuffer rb = new StringBuffer(b).reverse();
            int temp = 0;
            for (int j = rb.length() - 1; j >= 0; j--) {
                temp += (int) ((rb.charAt(j) - '0') * Math.pow(2, rb.length() - j - 1));
            }
            mp.put(nums[i], temp);
        }
        Integer[] temp = new Integer[len];
        for (int i = 0; i < nums.length; i++) {
            temp[i] = nums[i];
        }
        Arrays.sort(temp, (o1, o2) -> {
            if (Objects.equals(mp.get(o1), mp.get(o2))) {
                return Integer.compare(o1, o2);
            }
            return Integer.compare(mp.get(o1), mp.get(o2));
        });
        for (int i = 0; i < temp.length; i++) {
            nums[i] = temp[i];
        }
        return nums;
    }

    public static void main(String[] args) {

    }
}
