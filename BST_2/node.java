package BST_2;

public class node {
    node left;
    node right;
    node parent;
    int key;
    
    public node(int x){
        key = x;
        left = right = parent = null;
    }
}
