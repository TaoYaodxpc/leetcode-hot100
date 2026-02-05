package pers.taoyao.linklist;

import java.util.HashSet;
import java.util.Set;

/**
 *
 * @author admin
 * @date 2026/1/16
 * @Version v1.0
 * @description
 */
public class P457 {

    public boolean circularArrayLoopBetter(int[] nums) {
        int len = nums.length;
        for (int i = 0; i < len; i++) {
            if (nums[i] == 0) {
                continue;
            }
            int indexSlow = i, indexFast = i;
            while (nums[indexSlow] * nums[indexFast] > 0 && nums[indexSlow] * nums[getIndex(nums, indexFast)] > 0) {
                indexSlow = getIndex(nums, indexSlow);
                indexFast = getIndex(nums, indexFast);
                indexFast = getIndex(nums, indexFast);
                if (indexFast == indexSlow) {
                    if (indexSlow != getIndex(nums, indexFast)) {
                        return true;
                    } else {
                        break;
                    }
                }
            }
            int index = i;
            while (nums[index] * nums[getIndex(nums, index)] > 0) {
                int temp = index;
                index = getIndex(nums, index);
                nums[temp] = 0;
            }
        }
        return false;
    }

    public boolean circularArrayLoop(int[] nums) {
        int len = nums.length;
        for (int i = 0; i < len; i++) {
            int indexSlow = i, indexFast = i;
            int cnt = 0;
            while (cnt++ < len) {
                indexSlow = getIndex(nums, indexSlow);
                indexFast = getIndex(nums, indexFast);
                indexFast = getIndex(nums, indexFast);
                if (indexFast == indexSlow) {
                    break;
                }
            }
            int indexCnt = 1;
            int greatCnt = 0, smallCnt = 0;
            int i1 = nums[indexSlow] > 0 ? greatCnt++ : smallCnt++;
            indexSlow = getIndex(nums, indexSlow);
            while (indexSlow != indexFast) {
                i1 = nums[indexSlow] > 0 ? greatCnt++ : smallCnt++;
                indexSlow = getIndex(nums, indexSlow);
                indexCnt++;
            }
            if (indexCnt > 1 && (greatCnt == indexCnt || smallCnt == indexCnt)) {
                return true;
            }
        }
        return false;
    }

    private int getIndex(int[] arr, int index) {
        return ((index + arr[index]) % arr.length + arr.length) % arr.length;
    }
}
