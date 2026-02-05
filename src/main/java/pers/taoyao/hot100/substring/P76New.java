package pers.taoyao.hot100.substring;

/**
 *
 * @author admin
 * @date 2025/11/10
 * @Version v1.0
 * @description
 */
public class P76New {

    int[] aCount = new int[26];
    int[] ACount = new int[26];
    boolean[] aFlag = new boolean[26];
    boolean[] AFlag = new boolean[26];
    int differ = 0;
    String S, T;

    public String minWindow(String s, String t) {
        int l = 0, r = 0;
        S = s; T = t;
        int sLen = s.length(), tLen = t.length();
        // 1. 记录 t 的每个元素个数
        for (int i = 0; i < tLen; i++) {
            if (Character.isLowerCase(t.charAt(i))) {
                aCount[t.charAt(i) - 'a']++;
                aFlag[t.charAt(i) - 'a'] = true;
            } else {
                ACount[t.charAt(i) - 'A']++;
                AFlag[t.charAt(i) - 'A'] = true;
            }
        }
        // 2. 记录 t 的拥有的不同元素个数
        for (int i = 0; i < 26; i++) {
            if (aCount[i] > 0) differ++;
            if (ACount[i] > 0) differ++;
        }
        int[] index = new int[2];
        index[1] = -1;
        int minLen = sLen;
        while (r < sLen) {
            // 3. 首先移动右边界，直到满足[l, r]包含 t 字符串
            while (r < sLen) {
                if (!reduceRBorder(r)) {
                    r++;
                } else {
                    r++;
                    break;
                }
            }
            // 4. 记录最小的[l, r] 区间长度
            if (l <= r && l < sLen && r - 1 < sLen && differ == 0 && minLen > r - l) {
                index[0] = l;
                index[1] = r - 1;
                minLen = index[1] - index[0];
            }
            // 没有满足条件的 l 和 r
            if (differ > 0) break;
            // 5. 移动左边界，直到[l, r]不包含 t 字符串
            while (l < sLen) {
                if (!reduceLBorder(l)) {
                    l++;
                } else {
                    l++;
                    break;
                }
            }
            // 6. 记录最小的[l, r] 区间长度
            if (l <= r && l - 1 < sLen && r - 1 < sLen && differ == 1 && minLen > r - l) {
                index[0] = l - 1;
                index[1] = r - 1;
                minLen = index[1] - index[0];
            }
        }
        return s.substring(index[0], index[1] + 1);
    }

    public boolean reduceLBorder(int i) {
        if (Character.isLowerCase(S.charAt(i))) {
            int x = S.charAt(i) - 'a';
            if (aFlag[x]) {
                if (aCount[x] == 0) {
                    differ++;
                }
                aCount[x]++;
            }
        } else {
            int x = S.charAt(i) - 'A';
            if (AFlag[x]) {
                if (ACount[x] == 0) {
                    differ++;
                }
                ACount[x]++;
            }
        }
        if (differ > 0) {
            return true;
        }
        return false;
    }

    public boolean reduceRBorder(int i) {
        if (Character.isLowerCase(S.charAt(i))) {
            int x = S.charAt(i) - 'a';
            if (aFlag[x]) {
                if (aCount[x] == 1) {
                    differ--;
                }
                aCount[x]--;
            }
        } else {
            int x = S.charAt(i) - 'A';
            if (AFlag[x]) {
                if (ACount[x] == 1) {
                    differ--;
                }
                ACount[x]--;
            }
        }
        if (differ == 0) {
            return true;
        }
        return false;
    }

    public static void main(String[] args) {
        String s = "a", t = "a";
        P76New p76 = new P76New();
        p76.minWindow(s, t);
    }
}
