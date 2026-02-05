package pers.taoyao.a150;

/**
 *
 * @author admin
 * @date 2025/11/30
 * @Version v1.0
 * @description
 */
public class P167 {

    public int[] twoSum(int[] numbers, int target) {
        for (int i = 0; i < numbers.length; i++) {
            int temp = target - numbers[i];
            int l = i + 1, r = numbers.length - 1;
            while (l <= r) {
                int mid = (l + r) >> 1;
                if (numbers[mid] < temp) {
                    l = mid + 1;
                } else if (numbers[mid] > temp) {
                    r = mid - 1;
                } else {
                    return new int[]{i + 1, mid + 1};
                }
            }
        }
        return null;
    }

    public int[] twoSumBetter(int[] numbers, int target) {
        int len = numbers.length;
        int l = 0, r = len - 1;
        while (l < r) {
            int sum = numbers[l] + numbers[r];
            if (sum > target) {
                r--;
            } else if (sum < target) {
                l++;
            } else {
                return new int[]{l + 1, r + 1};
            }
        }
        return null;
    }
}
