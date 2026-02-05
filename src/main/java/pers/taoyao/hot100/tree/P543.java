package pers.taoyao.hot100.tree;

/**
 *
 * @author admin
 * @date 2025/11/11
 * @Version v1.0
 * @description
 */
public class P543 {

    public int diameterOfBinaryTree(TreeNode root) {
        int[] ans = new int[1];
        getMaxHeight(root, ans);
        return ans[0];
    }

    public int getMaxHeight(TreeNode root, int[] ans) {
        if (root == null) {
            return 0;
        }
        int left = getMaxHeight(root.left, ans);
        int right = getMaxHeight(root.right, ans);
        ans[0] = Math.max(ans[0], left + right);
        return Math.max(left, right) + 1;
    }
}
