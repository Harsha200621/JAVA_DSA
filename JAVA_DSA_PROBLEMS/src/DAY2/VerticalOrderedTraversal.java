package DAY2;

import java.util.*;

public class VerticalOrderedTraversal {

    static class TreeNode {
        int val;
        TreeNode left, right;

        TreeNode(int v) {
            val = v;
        }
    }

    static class Pair {
        TreeNode node;
        int col;

        Pair(TreeNode n, int c) {
            node = n;
            col = c;
        }
    }

    public static void verticalOrder(TreeNode root) {

        if (root == null)
            return;

        HashMap<Integer, ArrayList<Integer>> map = new HashMap<>();
        Queue<Pair> q = new LinkedList<>();

        int min = 0, max = 0;

        q.add(new Pair(root, 0));

        while (!q.isEmpty()) {
            Pair p = q.poll();

            TreeNode curr = p.node;
            int col = p.col;

            map.putIfAbsent(col, new ArrayList<>());
            map.get(col).add(curr.val);

            min = Math.min(min, col);
            max = Math.max(max, col);

            if (curr.left != null)
                q.add(new Pair(curr.left, col - 1));

            if (curr.right != null)
                q.add(new Pair(curr.right, col + 1));
        }

        // Print result
        for (int i = min; i <= max; i++) {
            System.out.println(map.get(i));
        }
    }

    public static void main(String[] args) {

        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        root.right.right = new TreeNode(6);

        verticalOrder(root);
    }
}