package pers.taoyao.a150;

/**
 *
 * @author admin
 * @date 2025/12/2
 * @Version v1.0
 * @description
 */
public class P383 {

    public boolean canConstruct(String ransomNote, String magazine) {
        int[] cnt = new int[26];
        int differ = 0;
        for (int i = 0; i < ransomNote.length(); i++) {
            int x = ransomNote.charAt(i) - 'a';
            if (cnt[x] == 0) {
                differ++;
            }
            cnt[x]++;
        }
        for (int i = 0; i < magazine.length(); i++) {
            int x = magazine.charAt(i) - 'a';
            cnt[x]--;
            if (cnt[x] == 0) {
                differ--;
            }
        }
        return differ == 0;
    }
}
