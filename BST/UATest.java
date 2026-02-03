package BST;

import BST.node;

public class UATest {
    public static void main (String [] args){
        node tree = new node(5);
        TreeInsert(tree, new node(20));
        TreeInsert(tree, new node(15));
        TreeInsert(tree, new node(40));
        TreeInsert(tree, new node(30));
        TreeInsert(tree, new node(4));
        TreeInsert(tree, new node(3));
        TreeInsert(tree, new node(2));
        
        //System.out.println(search(tree, 44));

       display(tree);
       System.out.println();
       System.out.println(TreeDelete(search(tree, 20)));
       display(tree);

        

    }

    public static void transplant(node u, node v){
        if(u.parent == null){
            //t.root = v
        }
        else if(u.parent.left == u){
            u.parent.left = v;
        }else{
            u.parent.right = v;
        }
        if(v != null){
            v.parent = u.parent;
        }
    }

    public static int TreeDelete(node z){
        if(z.left == null){
            transplant(z, z.right);
            return z.key;
        }else if(z.right == null){
            transplant(z, z.left);
            return z.key;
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
            return z.key;
        }
    }

    public static node findSuccessor(node z){
        while(z.left != null){
            z = z.left;
        }
        return z;
    }

    public static node TreeInsert(node root, node z){
        
        if(root == null){
            root = z;
            return root;
        }

        if(root.key > z.key){
            root.left = TreeInsert(root.left, z);
            root.left.parent = root;
        }else{
            root.right = TreeInsert(root.right, z);
            root.right.parent = root;
        }

        return root;
    }

    public static node search(node tree, int x){
        if(tree == null || tree.key == x){
            return tree;
        }

        if(tree.key > x){
            return search(tree.left, x);
        }else{
            return search(tree.right, x);
        }
    }

    public static void display(node root){
        if(root != null){
            display(root.left);
            System.out.print(root.key + " ");
            display(root.right);
        }
    }
}
