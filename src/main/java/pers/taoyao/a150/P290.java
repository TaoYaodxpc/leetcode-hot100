package pers.taoyao.a150;

import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author admin
 * @date 2025/12/2
 * @Version v1.0
 * @description
 */
public class P290 {

    public boolean wordPattern(String pattern, String s) {
        Map<Character, String> mpS = new HashMap<>();
        Map<String, Character> mpC = new HashMap<>();
        String[] words = s.split(" ");
        if (pattern.length() != words.length) {
            return false;
        }
        for (int i = 0; i < pattern.length(); i++) {
            String ts = mpS.get(pattern.charAt(i));
            Character tc = mpC.get(words[i]);
            if (ts == null && tc == null) {
                mpS.put(pattern.charAt(i), words[i]);
                mpC.put(words[i], pattern.charAt(i));
            } else if (!words[i].equals(ts) || pattern.charAt(i) != tc) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        P290 p290 = new P290();
        String pattern = "abba", s = "dog cat cat dog";
        p290.wordPattern(pattern, s);
    }
}
