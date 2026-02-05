package pers.taoyao.doublepointer;

import java.util.Arrays;

/**
 *
 * @author admin
 * @date 2026/1/30
 * @Version v1.0
 * @description
 */
public class P948 {

    public int bagOfTokensScore(int[] tokens, int power) {
        int len = tokens.length;
        Arrays.sort(tokens);
        int l = 0, r = len - 1, score = 0;
        while (l <= r) {
            if (score == 0 && power < tokens[l]) break;
            if (power >= tokens[l]) {
                power -= tokens[l];
                score++;
                l++;
            } else {
                if (l == r) {
                    break;
                }
                score--;
                power += tokens[r];
                r--;
            }
        }
        return score;
    }
}
