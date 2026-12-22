class Solution {

    List<List<TreeNode>> ans = new ArrayList<>();
    Set<TreeNode> set = new HashSet<>();

    public TreeNode lcaDeepestLeaves(TreeNode root) {

        if (root == null) return null;

        bfs(root);

        List<TreeNode> lastLevel = ans.get(ans.size() - 1);

        set.addAll(lastLevel);

        return lca(root);
    }

    public TreeNode lca(TreeNode root) {

        if (root == null) return null;

        if (set.contains(root)) {
            return root;
        }

        TreeNode left = lca(root.left);
        TreeNode right = lca(root.right);

        if (left != null && right != null) return root;

        if (left != null) return left;

        return right;
    }

    public void bfs(TreeNode root) {

        Queue<TreeNode> queue = new LinkedList<>();

        queue.offer(root);

        while (!queue.isEmpty()) {

            int size = queue.size();

            List<TreeNode> level = new ArrayList<>();

            for (int i = 0; i < size; i++) {

                TreeNode node = queue.poll();

                level.add(node);

                if (node.left != null)
                    queue.offer(node.left);

                if (node.right != null)
                    queue.offer(node.right);
            }

            ans.add(level);
        }
    }
}