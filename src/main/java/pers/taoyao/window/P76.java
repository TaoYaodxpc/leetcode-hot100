package pers.taoyao.window;

/**
 *
 * @author admin
 * @date 2026/1/25
 * @Version v1.0
 * @description
 */
public class P76 {

    public String minWindow(String s, String t) {
        int[] letterCnt = new int[200];
        char[] sArr = s.toCharArray();
        char[] tArr = t.toCharArray();
        int diff = 0;
        for (char c : tArr) {
            letterCnt[c]++;
            if (letterCnt[c] == 1) {
                diff++;
            }
        }
        int l = 0;
        int n = sArr.length;
        int ansLeft = -1, ansRight = n;
        for (int r = 0; r < n; r++) {
            letterCnt[sArr[r]]--;
            if (letterCnt[sArr[r]] == 0) {
                diff--;
            }
            while (diff == 0) {
                if (ansRight - ansLeft > r - l) {
                    ansRight = r;
                    ansLeft = l;
                }
                letterCnt[sArr[l]]++;
                if (letterCnt[sArr[l]] == 1) {
                    diff++;
                }
                l++;
            }
        }
        return ansLeft < 0 ? "" : s.substring(ansLeft, ansRight + 1);
    }
}
