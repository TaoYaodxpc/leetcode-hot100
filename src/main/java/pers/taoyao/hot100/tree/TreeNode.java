package pers.taoyao.hot100.tree;

import java.util.ArrayDeque;
import java.util.List;
import java.util.Queue;

/**
 *
 * @author admin
 * @date 2025/11/11
 * @Version v1.0
 * @description
 */
public class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode() {}
    TreeNode(int val) { this.val = val; }
    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
    public static void buildTree(List<Integer> arr, TreeNode root) {
        Queue<TreeNode> queue = new ArrayDeque<>();
        root.val = arr.get(0);
        queue.offer(root);
        for (int i = 1; i < arr.size(); i += 2) {
            TreeNode left = null;
            TreeNode right = null;
            if (arr.get(i) != 0) {
                left = new TreeNode(arr.get(i));
            }
            if (i + 1 < arr.size() && arr.get(i + 1) != 0)
                right = new TreeNode(arr.get(i + 1));
            TreeNode node = queue.poll();
            if (left != null) {
                queue.offer(left);
            }
            if (right != null) {
                queue.offer(right);
            }
            node.left = left;
            node.right = right;
        }
    }
}
