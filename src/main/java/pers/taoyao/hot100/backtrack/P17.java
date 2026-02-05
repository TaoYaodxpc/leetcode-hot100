package pers.taoyao.hot100.backtrack;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author admin
 * @date 2025/11/14
 * @Version v1.0
 * @description
 */
public class P17 {

    String[] nums = {"abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};

    List<String> ans = new ArrayList<>();

    public List<String> letterCombinations(String digits) {
        dfsBetter(digits, 0, new StringBuffer());
        return ans;
    }

    private void dfsBetter(String digits, int index, StringBuffer word) {
        if (index >= digits.length()) {
            return;
        }
        String s = nums[digits.charAt(index) - '2'];
        for (int i = 0; i < s.length(); i++) {
            word.append(s.charAt(i));
            if (word.length() == digits.length()) {
                ans.add(word.toString());
            }
            dfsBetter(digits, index + 1, word);
            word.deleteCharAt(index);
        }
    }

    private void dfs(String digits, int index, String word) {
        if (index >= digits.length()) {
            return;
        }
        String s = nums[digits.charAt(index) - '2'];
        for (int i = 0; i < s.length(); i++) {
            String newS = new String(word);
            word += s.charAt(i);
            if (word.length() == digits.length()) {
                ans.add(word);
            }
            dfs(digits, index + 1, word);
            word = newS;
        }
    }
}
