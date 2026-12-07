import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

/**
 * Binary Tree Level Order Traversal (BFS).
 *
 * Enonce : liste des valeurs, niveau par niveau.
 *     3
 *    / \
 *   9  20
 *     /  \
 *    15   7   -> [[3],[9,20],[15,7]]
 *
 * Queue (BFS). Astuce : a chaque tour, size = queue.size() = largeur
 * du niveau courant. On ne mixe pas les niveaux.
 *
 * O(n) temps, O(n) espace (le niveau le plus large).
 *
 * Piege : DFS avec un parametre "depth" marche aussi, mais BFS est
 * l'attendu. Oublier de capturer size AVANT la boucle interne
 * (la queue change pendant le tour).
 */
public class LevelOrderTraversal {

    public static List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        if (root == null) {
            return result;
        }
        Queue<TreeNode> queue = new ArrayDeque<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            int size = queue.size(); // LARGEUR figee du niveau
            List<Integer> level = new ArrayList<>(size);
            for (int i = 0; i < size; i++) {
                TreeNode node = queue.poll();
                level.add(node.val);
                if (node.left != null) {
                    queue.add(node.left);
                }
                if (node.right != null) {
                    queue.add(node.right);
                }
            }
            result.add(level);
        }
        return result;
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(3,
                new TreeNode(9),
                new TreeNode(20, new TreeNode(15), new TreeNode(7)));
        System.out.println(levelOrder(root));
    }
}
