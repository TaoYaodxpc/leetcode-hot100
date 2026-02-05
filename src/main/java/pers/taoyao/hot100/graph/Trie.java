package pers.taoyao.hot100.graph;

import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author admin
 * @date 2025/11/13
 * @Version v1.0
 * @description
 */
class Trie {

    Node head;

    /**
     * 前缀树结点
     */
    static class Node {
        /**
         * 前缀树结点的下一节点集合
         */
        Map<Character, Node> characterNodeMap;

        Character c;
        /**
         * 当前节点是否存有单词
         */
        boolean flag = false;
    }

    public Trie() {
        head = new Node();
        head.characterNodeMap = new HashMap<>();
    }

    public void insert(String word) {
        if (word == null || word.isEmpty()) {
            return;
        }
        Node next = head;
        for (int i = 0; i < word.length(); i++) {
            if (next.characterNodeMap.containsKey(word.charAt(i))) {
                next = next.characterNodeMap.get(word.charAt(i));
            } else {
                Node newNode = new Node();
                newNode.c = word.charAt(i);
                newNode.characterNodeMap = new HashMap<>();
                next.characterNodeMap.put(newNode.c, newNode);
                next = newNode;
            }
        }
        // 3. 标记当前位置有单词存储
        next.flag = true;
    }

    public boolean search(String word) {
        if (word == null || word.isEmpty()) {
            return false;
        }
        Node node = head;
        for (int i = 0; i < word.length(); i++) {
            // 2.1 当前单词的字符可以在结点中的map中找到，继续遍历
            if (node.characterNodeMap.containsKey(word.charAt(i))) {
                node = node.characterNodeMap.get(word.charAt(i));
            } else {
                // 2.2 若不匹配，或者前缀树中没有存储那么长的单词
                return false;
            }
        }
        // 2.3 到这里，说明当前前缀树可以遍历完单词的所有结点，但是需要判断当前结点是否存有单词
        return node.flag;
    }

    public boolean startsWith(String prefix) {
        if (prefix == null || prefix.isEmpty()) {
            return false;
        }
        Node node = head;
        // 2.2 开始遍历单词，并通过 hashmap 不断映射得到下一节点
        for (int i = 0; i < prefix.length(); i++) {
            if (node.characterNodeMap.containsKey(prefix.charAt(i))) {
                node = node.characterNodeMap.get(prefix.charAt(i));
            } else {
                // 2.2 若不匹配，或者前缀树中没有存储那么长的单词
                return false;
            }
        }
        // 2.3 到这里，说明当前前缀树可以遍历完单词的所有结点，说明前缀树中拥有该前缀
        return true;
    }

    public static void main(String[] args) {
        Trie trie = new Trie();
        trie.insert("apple");
        trie.search("apple");   // 返回 True
        trie.search("app");     // 返回 False
        trie.startsWith("app"); // 返回 True
        trie.insert("app");
        trie.search("app");     // 返回 True
    }
}
