/**
 * Validate Binary Search Tree.
 *
 * Enonce : l'arbre est-il un BST ? Gauche STRICTEMENT < noeud < droite,
 * et ce pour TOUT le sous-arbre, pas seulement les enfants directs.
 *
 * Mauvaise reponse : if (left.val < root.val && right.val > root.val)
 * Contre-exemple :  5
 *                  / \
 *                 1   6
 *                    / \
 *                   4   7     4 < 6 mais 4 n'est PAS > 5. Invalide.
 *
 * Correct : chaque noeud a un intervalle (min, max) ouvert.
 * O(n) temps, O(h) pile.
 *
 * Piege : utiliser Integer.MIN/MAX_VALUE comme bornes. Un noeud
 * PEUT valoir Integer.MIN_VALUE. D'ou Long.MIN/MAX ou null.
 */
public class ValidateBST {

    public static boolean isValidBST(TreeNode root) {
        return validate(root, null, null);
    }

    private static boolean validate(TreeNode node, Integer min, Integer max) {
        if (node == null) {
            return true;
        }
        if (min != null && node.val <= min) {
            return false;
        }
        if (max != null && node.val >= max) {
            return false;
        }
        // A gauche : tout doit etre < node.val. A droite : > node.val.
        return validate(node.left, min, node.val)
                && validate(node.right, node.val, max);
    }

    public static void main(String[] args) {
        TreeNode valid = new TreeNode(2, new TreeNode(1), new TreeNode(3));
        TreeNode invalid = new TreeNode(5,
                new TreeNode(1),
                new TreeNode(6, new TreeNode(4), new TreeNode(7)));
        System.out.println(isValidBST(valid));   // true
        System.out.println(isValidBST(invalid)); // false
    }
}
