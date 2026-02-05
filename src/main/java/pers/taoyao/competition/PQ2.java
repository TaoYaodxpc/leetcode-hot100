package pers.taoyao.competition;

import java.util.Arrays;
import java.util.Comparator;

/**
 *
 * @author admin
 * @date 2025/12/2
 * @Version v1.0
 * @description
 */
public class PQ2 {

    public int numberOfWeakCharacters(int[][] properties) {
        int cnt = 0;
        Arrays.sort(properties, (o1, o2) -> o1[0] == o2[0] ? o2[1] - o1[1] : o1[0] - o2[0]);
        int len = properties.length;
        int max_defense = 0;
        for (int i = len - 1; i >= 0; i--) {
            if (max_defense < properties[i][1]) {
                max_defense = properties[i][1];
            } else {
                cnt++;
            }
        }
        return cnt;
    }

    public static void main(String[] args) {
        PQ2 pq2 = new PQ2();
        int[][] properties = {{5,5},{6,3},{3,6}};
        pq2.numberOfWeakCharacters(properties);
    }
}
