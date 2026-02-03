package BST_2;

import java.util.LinkedList;
import java.util.Queue;

public class UATest {
    public static void main(String[] args) {
        node root = new node(5);
        TreeInsert(root, new node(3));
        TreeInsert(root, new node(6));
        TreeInsert(root, new node(2));
        TreeInsert(root, new node(10));
        TreeInsert(root, new node(8));
        TreeInsert(root, new node(9));
        TreeInsert(root, new node(11));
        TreeInsert(root, new node(7));
        TreeInsert(root, new node(4));
        TreeInsert(root, new node(12));
        TreeInsert(root, new node(1));
        TreeInsert(root, new node(13));

        //TreeDisplay(root);
        //System.out.println(TreeSearch(root, 11));
        TreeDelete(TreeSearch(root, 7));
        TreeDisplay(root);
    }

    public static node findSuccessor(node z){
        while(z.left != null){
            z = z.left;
        }
        return z.left;
    }
    public static node findPredecessor(node z){
        while(z != z.parent.left){
            z = z.right;
        }
        return z;
    }

    public static node TreeInsert(node root, node z){
        if(root == null){
            root = z;
        }else if(z.key < root.key){
            root.left = TreeInsert(root.left, z);
            root.left.parent = root;
        }else{
            root.right = TreeInsert(root.right, z);
            root.right.parent = root;
        }
        return root;
    }
    public static node TreeSearch(node root, int z){
        if(root == null || z == root.key){
            return root;
        }else if(z < root.key){
            return TreeSearch(root.left, z);
        }else{
            return TreeSearch(root.right, z);
        }
    }

    public static node TreeDelete(node z){
        if(z.left == null){
            transplant(z, z.right);
        }else if(z.right == null){
            transplant(z, z.left);
        }else{
            node y = findSuccessor(z.right);
            if(y.parent != z){
                transplant(y, y.right);
                y.right = z.right;
                y.right.parent = y;
            }
            transplant(z, y);
            y.left = z.left;
            y.left.parent = y;
        }
        return z;
    }

    public static void transplant(node u, node v){
        if(u.parent == null){
            //T.root = v;
        }else if(u.parent.left == u){
            u.parent.left = v;
        }else{
            u.parent.right = v;
        }
        if(v != null){
            v.parent = u.parent;
        }
    }

    public static void TreeDisplay(node root) {
        if (root == null) return;

        // Queue for BFS
        Queue<node> q = new LinkedList<>();
        q.add(root);

        // Keep track of levels
        while (!q.isEmpty()) {
            int levelSize = q.size();  // number of nodes in this level

            // Print all nodes in current level
            for (int i = 0; i < levelSize; i++) {
                node curr = q.poll();
                if (curr != null) {
                    System.out.print(curr.key + " ");
                    q.add(curr.left);
                    q.add(curr.right);
                } else {
                    // Use placeholder for missing nodes
                    System.out.print("  ");
                    q.add(null);
                    q.add(null);
                }
            }
            System.out.println();

            // stop if all next level are null
            boolean allNull = true;
            for (node n : q) {
                if (n != null) {
                    allNull = false;
                    break;
                }
            }
            if (allNull) break;
        }
    }
}
