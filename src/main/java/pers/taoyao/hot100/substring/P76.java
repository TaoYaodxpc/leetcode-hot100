package pers.taoyao.hot100.substring;

/**
 *
 * @author admin
 * @date 2025/11/10
 * @Version v1.0
 * @description
 */
public class P76 {

    int[] aCount = new int[26];
    int[] ACount = new int[26];
    boolean[] aFlag = new boolean[26];
    boolean[] AFlag = new boolean[26];
    String S, T;
    int differ = 0;

    public String minWindow(String s, String t) {
        String ans = "";
        int sLen = s.length(), tLen = t.length();
        S = s;
        T = t;
        for (int i = 0; i < tLen; i++) {
            if (Character.isLowerCase(t.charAt(i))) {
                aCount[t.charAt(i) - 'a']++;
                aFlag[t.charAt(i) - 'a'] = true;
            } else {
                ACount[t.charAt(i) - 'A']++;
                AFlag[t.charAt(i) - 'A'] = true;
            }
        }
        for (int i = 0; i < 26; i++) {
            if (aCount[i] > 0) differ++;
            if (ACount[i] > 0) differ++;
        }
        for (int i = 0; i < sLen; i++) {
            reduceBorder(i);
        }
        if (differ > 0) {
            return ans;
        }
        int l = 0, r = sLen - 1;
        int[] index = new int[2];
        index[0] = l;
        index[1] = r;
        boolean[] flag = new boolean[2];
        while (r - l > tLen) {
            boolean bl = reduceBorder2(l);
            boolean br = reduceBorder2(r);
            if (!flag[0] && !bl) {
                flag[0] = true;
            }
            if (!flag[1] && !br) {
                flag[1] = true;
            }
            if (!bl && !br) {
                break;
            }
            if (bl) {
                if (differ == 0 || flag[0] == false) {
                    index[0] = l;
                    index[1] = r;
                    l++;
                }
            }
            if (br) {
                if (differ == 0 || flag[1] == false) {
                    index[0] = l;
                    index[1] = r;
                    r--;
                }
            }
        }
        ans = s.substring(index[0], index[1]);
        return ans;
    }

    public boolean reduceBorder2(int i) {
        if (Character.isLowerCase(S.charAt(i))) {
            int x = S.charAt(i) - 'a';
            if (aFlag[x]) {
                if (aCount[x] == 0) {
                    differ++;
                    return false;
                }
                aCount[x]++;
            }
        } else {
            int x = S.charAt(i) - 'A';
            if (AFlag[x]) {
                if (ACount[x] == 0) {
                    differ++;
                    return false;
                }
                ACount[x]++;
            }
        }
        return true;
    }

    public boolean reduceBorder(int i) {
        if (Character.isLowerCase(S.charAt(i))) {
            int x = S.charAt(i) - 'a';
            if (aFlag[x]) {
                if (aCount[x] == 1) {
                    differ--;
                }
                aCount[x]--;
                return true;
            }
        } else {
            int x = S.charAt(i) - 'A';
            if (AFlag[x]) {
                if (ACount[x] == 1) {
                    differ--;
                }
                ACount[x]--;
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        String s = "ADOBECODEBANC", t = "ABC";
        P76 p76 = new P76();
        p76.minWindow(s, t);
    }
}
