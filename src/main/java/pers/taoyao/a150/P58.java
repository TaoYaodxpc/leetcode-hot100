package pers.taoyao.a150;

/**
 *
 * @author admin
 * @date 2025/11/30
 * @Version v1.0
 * @description
 */
public class P58 {

    public int lengthOfLastWord(String s) {
        int len = s.length(), cnt = 0;
        int index = len - 1;
        while (index >= 0 && s.charAt(index) == ' ') {
            index--;
        }
        while (index >= 0 && s.charAt(index) != ' ') {
            index--;
            cnt++;
        }
        return cnt;
    }
}
