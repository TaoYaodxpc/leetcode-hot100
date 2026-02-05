package pers.taoyao.acompetition.s479;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 *
 * @author admin
 * @date 2025/12/7
 * @Version v1.0
 * @description
 */
public class Q2 {

    public int largestPrime(int n) {
        int ans = 0, sum = 0;
        List<Integer> primeList = new ArrayList<>();
        Set<Integer> set = new HashSet<>();
        for (int i = 2; i <= n; i++) {
            if (isPrime(i)) {
                sum += i;
                if (isPrime(sum) && sum <= n) {
                    ans = sum;
                }
                if (sum > n) {
                    break;
                }
            }
        }
        return ans;
    }

    private boolean isPrime(int i) {
        if (i < 2) {
            return false;
        }
        for (int j = 2; j * j <= i; j++) {
            if (i % j == 0) {
                return false;
            }
        }
        return true;
    }
}
