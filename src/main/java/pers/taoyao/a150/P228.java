package pers.taoyao.a150;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author admin
 * @date 2025/12/2
 * @Version v1.0
 * @description
 */
public class P228 {

    public List<String> summaryRanges(int[] nums) {
        List<String> res = new ArrayList<>();
        int l = 0, r = 0;
        while (r < nums.length - 1) {
            if (nums[r] != nums[r + 1] - 1) {
                if (l == r) {
                    res.add(nums[l] + "");
                } else {
                    res.add(nums[l] + "->" + nums[r]);
                }
                l = r + 1;
            }
            r++;
        }
        if (r == nums.length - 1) {
            if (l == r) {
                res.add(nums[l] + "");
            } else {
                res.add(nums[l] + "->" + nums[r]);
            }
        }
        return res;
    }
}
