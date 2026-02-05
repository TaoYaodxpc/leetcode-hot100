package pers.taoyao.competition;

/**
 *
 * @author admin
 * @date 2025/12/5
 * @Version v1.0
 * @description
 */
public class P3734 {

    String ans = "";
    boolean flag = false;

    public String lexPalindromicPermutation(String s, String target) {
        int[] cnt = new int[26];
        for (int i = 0; i < s.length(); i++) {
            cnt[s.charAt(i) - 'a']++;
        }
        int odd = 0;
        for (int i : cnt) {
            if (i % 2 == 1) {
                odd++;
            }
        }
        if ((s.length() % 2 == 1 && odd != 1) || (s.length() % 2 == 0 && odd != 0)) {
            return ans;
        }
        dfs(cnt, target, new StringBuffer());
        return ans;
    }

    private void dfs(int[] cnt, String target, StringBuffer temp) {
        if (!ans.isEmpty()) {
            return;
        }
        if (temp.length() == (target.length() + 1) / 2) {
            StringBuffer res = new StringBuffer(temp);
            for (int i = (target.length() + 1) / 2; i < target.length(); i++) {
                res.append(temp.charAt(target.length() - i - 1));
            }
            for (int i = 0; i < target.length(); i++) {
                if (res.charAt(i) > target.charAt(i)) {
                    ans = res.toString();
                    return;
                } else if (res.charAt(i) < target.charAt(i)) {
                    return;
                }
            }
            return;
        }
        for (int i = 0; i < cnt.length; i++) {
            char c = (char) (i + 'a');
            if (cnt[i] > 1 && (flag || c >= target.charAt(temp.length()))) {
                if (c > target.charAt(temp.length())) {
                    flag = true;
                }
                temp.append((char) (i + 'a'));
                cnt[i] -= 2;
                dfs(cnt, target, temp);
                temp.deleteCharAt(temp.length() - 1);
                cnt[i] += 2;
            } else if (cnt[i] == 1) {
                if (temp.length() == target.length() / 2) {
                    temp.append((char) (i + 'a'));
                    cnt[i]--;
                    dfs(cnt, target, temp);
                    temp.deleteCharAt(temp.length() - 1);
                    cnt[i] += 1;
                }
            }
        }
    }

    public static void main(String[] args) {
        P3734 p3734 = new P3734();
        String s = "abb", target = "bba";
        p3734.lexPalindromicPermutation(s, target);
    }
}
