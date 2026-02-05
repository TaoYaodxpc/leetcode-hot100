package pers.taoyao.hot100.tree;

import java.util.List;

/**
 *
 * @author admin
 * @date 2025/11/12
 * @Version v1.0
 * @description
 */
public class P124 {

    int ans = 0;

    public int maxPathSum(TreeNode root) {
        if (root != null) {
            ans = root.val;
        }
        dfs(root);
        return ans;
    }

    public int dfs(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int left = dfs(root.left);
        int right = dfs(root.right);
        ans = Math.max(ans, Math.max(left, 0) + Math.max(right, 0) + root.val);
        return root.val + Math.max(Math.max(left, right), 0);
    }

    public static void main(String[] args) {
        List<Integer> arr = List.of(1,-2,3);
        TreeNode root = new TreeNode();
        TreeNode.buildTree(arr, root);
        P124 p124 = new P124();
        p124.maxPathSum(root);
    }
}
