package pers.taoyao.a150;

import java.util.*;

/**
 *
 * @author admin
 * @date 2025/11/30
 * @Version v1.0
 * @description
 */
public class P392 {

    public boolean isSubsequence(String s, String t) {
        Map<Character, Deque<Integer>> mp = new HashMap<>();
        for (int i = 0; i < t.length(); i++) {
            Deque<Integer> temp;
            if (!mp.containsKey(t.charAt(i))) {
                temp = new LinkedList<>();
            } else {
                temp = mp.get(t.charAt(i));
            }
            temp.push(i);
            mp.put(t.charAt(i), temp);
        }
        int pre = -1;
        for (int i = 0; i < s.length(); i++) {
            if (!mp.containsKey(s.charAt(i))) {
                return false;
            }
            Deque<Integer> indexQueue = mp.get(s.charAt(i));
            if (indexQueue.isEmpty()) {
                return false;
            }
            Integer index = indexQueue.pollLast();
            while (pre > index && !indexQueue.isEmpty()) {
                index = indexQueue.pollLast();
            }
            if (pre > index) {
                return false;
            }
            pre = index;
        }
        return true;
    }

    public static void main(String[] args) {
        P392 p392 = new P392();
        String s = "ab", t = "baab";
        p392.isSubsequence(s, t);
    }
}
