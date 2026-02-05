package pers.taoyao.hot100.tree;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 *
 * @author admin
 * @date 2025/11/12
 * @Version v1.0
 * @description
 */
public class P236 {

    Map<TreeNode, TreeNode> parents = new HashMap<>();
    Set<TreeNode> visits = new HashSet<>();

    public TreeNode lowestCommonAncestorHashMap(TreeNode root, TreeNode p, TreeNode q) {
        dfsHashMap(root);
        while (p != null) {
            visits.add(p);
            p = parents.get(p);
        }
        while (q != null) {
            if (visits.contains(q)) {
                return q;
            }
            q = parents.get(q);
        }
        return null;
    }

    public void dfsHashMap(TreeNode root) {
        if (root.left != null) {
            parents.put(root.left, root);
            dfsHashMap(root.left);
        }
        if (root.right != null) {
            parents.put(root.right, root);
            dfsHashMap(root.right);
        }
    }

    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        TreeNode[] ans = new TreeNode[1];
        dfs(root, p, q, ans);
        return ans[0];
    }

    private boolean dfs(TreeNode root, TreeNode p, TreeNode q, TreeNode[] ans) {
        if (root == null) {
            return false;
        }
        boolean left = dfs(root.left, p, q, ans);
        boolean right = dfs(root.right, p, q, ans);
        if ((left && right) || ((root == p || q == root) && (left || right))) {
            ans[0] = root;
        }
        return left || right || p == root || q == root;
    }
}
