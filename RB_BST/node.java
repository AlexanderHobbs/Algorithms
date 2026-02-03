package Algorithms.RB_BST;

public class node {
    node left, right, parent;
    int key;

    public node(int key_val){
        this.key = key_val;
        left = right = parent = null;
    }

}
