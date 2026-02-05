package pers.taoyao.hot100.tree;

/**
 *
 * @author admin
 * @date 2025/11/11
 * @Version v1.0
 * @description
 */
public class P230 {

    public int kthSmallest(TreeNode root, int k) {
        int[] ans = new int[2];
        dfs(root, k, ans);
        return ans[1];
    }

    private void dfs(TreeNode root, int k, int[] ans) {
        if (root == null) {
            return;
        }
        dfs(root.left, k, ans);
        ans[0]++;
        if (ans[0] == k) {
            ans[1] = root.val;
        }
        dfs(root.right, k, ans);
    }
}
