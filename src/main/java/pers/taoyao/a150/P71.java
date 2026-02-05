package pers.taoyao.a150;

import java.util.Stack;

/**
 *
 * @author admin
 * @date 2025/12/6
 * @Version v1.0
 * @description
 */
public class P71 {

    public String simplifyPath(String path) {
        Stack<String> words = new Stack<>();
        String[] split = path.split("/");
        for (int i = 0; i < split.length; i++) {
            if (split[i].equals("..")) {
                if (!words.isEmpty()) {
                    words.pop();
                }
            } else if (!split[i].isEmpty() && !split[i].equals(".")){
                words.push(split[i]);
            }
        }
        return "/" + String.join("/", words);
    }

    public static void main(String[] args) {
        P71 p71 = new P71();
        p71.simplifyPath("/../");
    }
}
