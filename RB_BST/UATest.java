
public class UATest{
    public static void main (String [] args){

    }

    public void Tree_Insert(node root, node new_node){
        if(new_node == null){
            return;
        }

        node current = root;
        while(current != null){
            if(current.key > new_node.key){
                current = current.right;
            }else{
                current = current.left;
            }
        }
        new_node.parent = current;
        if(current.key > new_node.key){
            current.left = new_node;
        }else{
            current.right = new_node;
        }

        Tree_Insert_FixUp(new_node.parent, new_node);

    }

    public void Tree_Insert_FixUp(node parent, node newNode){
       /*  while(parent != null && parent.color == "red"){
                if(new_node = parent.left){
                    if(parent.parent.right.color == "red"){
                        parent.color = black;
                        parent.parent.right.color = black;
                        parent.parent.color = red;
                    }else{
                    
                    }
                }
            }
       */
    }
} 
