package pers.taoyao.hot100.tree;

import java.util.*;

/**
 *
 * @author admin
 * @date 2025/11/11
 * @Version v1.0
 * @description
 */
public class P437 {

    Map<TreeNode, TreeNode> parents = new HashMap<>();
    List<TreeNode> leafs = new ArrayList<>();
    Set<List<Integer>> pathSet = new HashSet<>();
    int sum = 0;

    public int pathSum(TreeNode root, int targetSum) {
        dfs(root);
        for (TreeNode leaf : leafs) {
            this.check(leaf, targetSum);
        }
        return sum;
    }

    private void check(TreeNode leaf, int targetSum) {
        List<TreeNode> path = new ArrayList<>();
        while (leaf != null) {
            path.add(leaf);
            leaf = parents.get(leaf);
        }
        Map<Integer, Integer> mp = new HashMap<>();
        int pre = 0;
        mp.put(0, 1);
        for (int i = 0; i < path.size(); i++) {
            pre += path.get(i).val;
            if (mp.containsKey(pre - targetSum)) {
                sum += mp.get(pre - targetSum);
            }
            mp.put(pre, mp.getOrDefault(pre, 0) + 1);
        }
    }

    private void dfs(TreeNode root) {
        if (root != null && root.left == null && root.right == null) {
            leafs.add(root);
        }
        if (root.left != null) {
            parents.put(root.left, root);
            dfs(root.left);
        }
        if (root.right != null) {
            parents.put(root.right, root);
            dfs(root.right);
        }
    }

    public static void main(String[] args) {
        List<Integer> arr = List.of(10,5,-3,3,2,0,11,3,-2,0,1);
        TreeNode root = new TreeNode();
        TreeNode.buildTree(arr, root);
        P437 p437 = new P437();
        p437.pathSum(root, 8);
    }
}
