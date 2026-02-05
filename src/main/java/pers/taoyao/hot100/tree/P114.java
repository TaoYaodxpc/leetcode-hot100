package pers.taoyao.hot100.tree;

/**
 *
 * @author admin
 * @date 2025/11/11
 * @Version v1.0
 * @description
 */
public class P114 {

    public void flattenBetter(TreeNode root) {
        if (root == null) {
            return;
        }
        TreeNode curr = root;
        while (curr != null) {
            if (curr.left != null) {
                TreeNode left = curr.left;
                TreeNode right = curr.right;
                curr.right = left;
                curr.left = null;
                while (left.right != null) {
                    left = left.right;
                }
                left.right = right;
            }
            curr = curr.right;
        }
    }

    public void flatten(TreeNode root) {
        if (root == null) {
            return;
        }
        dfs(root);
    }

    private TreeNode dfs(TreeNode root) {
        if (root == null) {
            return null;
        }
        TreeNode left = dfs(root.left);
        TreeNode right = dfs(root.right);
        // 将左子树变成根节点的右子树
        root.right = left;
        // 将根节点的左孩子置空
        root.left = null;
        // 将原先根节点的右子树挂在原先左子树的最右孩子的右节点
        while (left != null && left.right != null) {
            left = left.right;
        }
        if (left != null) {
            left.right = right;
        } else {
            root.right = right;
        }
        return root;
    }
}
