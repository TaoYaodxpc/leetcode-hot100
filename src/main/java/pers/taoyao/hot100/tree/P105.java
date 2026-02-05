package pers.taoyao.hot100.tree;

import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author admin
 * @date 2025/11/11
 * @Version v1.0
 * @description
 */
public class P105 {

    Map<Integer, Integer> mp = new HashMap<>();
    int index = 0;

    public TreeNode buildTreeBetter(int[] preorder, int[] inorder) {
        for (int i = 0; i < inorder.length; i++) {
            mp.put(inorder[i], i);
        }
        TreeNode root = dfs(preorder, inorder, 0, inorder.length - 1);
        return root;
    }

    private TreeNode dfsBetter(int[] preorder, int[] inorder, int l, int r) {
        if (l > r) {
            return null;
        }
        int mid = mp.get(preorder[index++]);
        TreeNode root = new TreeNode(inorder[mid]);
        TreeNode left = dfsBetter(preorder, inorder, l, mid - 1);
        TreeNode right = dfsBetter(preorder, inorder, mid + 1, r);
        root.left = left;
        root.right = right;
        return root;
    }

    /*=========================================================================================================*/

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        for (int i = 0; i < preorder.length; i++) {
            mp.put(preorder[i], i);
        }
        TreeNode root = dfs(preorder, inorder, 0, inorder.length - 1);
        return root;
    }

    private TreeNode dfs(int[] preorder, int[] inorder, int l, int r) {
        if (l > r) {
            return null;
        }
        int mid = this.getRoot(preorder, inorder, l, r);
        TreeNode root = new TreeNode(inorder[mid]);
        TreeNode left = dfs(preorder, inorder, l, mid - 1);
        TreeNode right = dfs(preorder, inorder, mid + 1, r);
        root.left = left;
        root.right = right;
        return root;
    }

    private int getRoot(int[] preorder, int[] inorder, int l, int r) {
        int minP = preorder.length;
        int mid = inorder.length - 1;
        for (int i = l; i <= r; i++) {
            if (minP > mp.get(inorder[i])) {
                mid = i;
                minP = mp.get(inorder[i]);
            }
        }
        return mid;
    }

    public static void main(String[] args) {
        P105 p105 = new P105();
        int[] preorder = {1,2};
        int[] inorder = {2,1};
        p105.buildTree(preorder, inorder);
    }
}
