package pers.taoyao.acompetition.s479;

import java.util.Arrays;

/**
 *
 * @author admin
 * @date 2025/12/7
 * @Version v1.0
 * @description
 */
public class Q3 {

    public long totalScore(int hp, int[] damage, int[] requirement) {
        int ans = 0, len = damage.length;
        int[] score = new int[len + 1];
        int[] need  = new int[len + 1];
        for (int i = len - 1; i >= 0; i--) {
            if (hp - damage[i] >= requirement[i]) {
                score[i]++;
            }
            int temp = hp - damage[i], j = i + 1;
            while (j < len) {
                if (temp - damage[j] >= requirement[j]) {
                    score[i]++;
                }
                temp -= damage[j];
                j++;
            }
        }
        return Arrays.stream(score).sum();
    }

    public static void main(String[] args) {
        Q3 q3 = new Q3();
        int[] damage = {1, 1, 1};
        int[] requirement = {1, 1, 1};
        q3.totalScore(3, damage, requirement);
    }
}
