package pers.taoyao.acompetition.s485;

/**
 *
 * @author admin
 * @date 2026/1/31
 * @Version v1.0
 * @description
 */
public class Q1 {

    public int vowelConsonantScore(String s) {
        int c = 0, v = 0;
        for (int i = 0; i < s.length(); i++) {
            if (Character.isLetter(s.charAt(i))) {
                if ("aeiou".indexOf(s.charAt(i)) < 0) {
                    c++;
                } else {
                    v++;
                }
            }
        }
        return c == 0 ? 0 : v / c;
    }
}
