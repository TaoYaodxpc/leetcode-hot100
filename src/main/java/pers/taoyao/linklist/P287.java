package pers.taoyao.linklist;

/**
 *
 * @author admin
 * @date 2026/1/16
 * @Version v1.0
 * @description
 */
public class P287 {

    public int findDuplicate(int[] nums) {
        int slow = 0, fast = 0, cnt = 0;
        while (cnt++ < nums.length) {
            slow = nums[slow];
            fast = nums[nums[fast]];
            if (slow == fast) {
                break;
            }
        }
        slow = 0;
        while (slow != fast) {
            slow = nums[slow];
            fast = nums[fast];
        }
        return slow;
    }
}
