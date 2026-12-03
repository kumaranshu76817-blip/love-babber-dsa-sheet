
public class bst {
    static class Node{
        int data;
        Node left;
        Node right;
        Node(int data){
            this.data = data;
        }
    }
    public static Node insert(Node root, int val){
        if(root == null){
            //base case
            root = new Node(val);
            return root;
        }

        if(root.data > val){
            //left subtree
            root.left = insert(root.left, val);

        }
        else{
            //right subtree
            root.right = insert(root.right, val);
        }

        return root;
    }

    public static void inorder(Node root){
        //base case
        if(root == null){
            return ;
        }
        inorder(root.left);
        System.out.print(root.data+ " ");
        inorder(root.right);
    }

    //search function in binary serach tree
    public static boolean  search(Node root, int key){
        if(root == null){
            return false;
        }
        if(root.data > key){
            return search(root.left, key);
        }
        else if(root.data == key){
            return true;
        }
        else{
            return search(root.right, key);
        }
    }

    public static Node delete(Node root, int val){
        if(root == null){
            return null;
        }
        if(root.data > val){
            root.left =  delete(root.left, val);
        }
        else if(root.data < val){
            root.right =   delete(root.right, val);
        }
        else{
            //case 1 
            if(root.left == null && root.right == null){
                return null;
            }


            //case 2 
            if(root.left == null){
                return root.right;
            }
            else if(root.right == null){
                return root.left;
            }

            //case 3 

            Node Is = inorderSuccesor(root.right);
            root.data = Is.data;
            root.right = delete(root.right , Is.data);
        }

        return root;
    }

    public static Node inorderSuccesor(Node root){
        while(root.left != null){
            root = root.left;
        }

        return root;
    }

    public static void main(String[] args) {
        int nodes[] = {5,1,3,4,2,7};
        Node root = null;
        for(int i=0; i<nodes.length; i++){
            root = insert(root, nodes[i]);
        }


        // System.out.print(root.data + " ");
        inorder(root);
        
        // inorder(root);
        if(search(root, 2)){
            System.out.println("found");
        }else{
            System.out.println("not found");
        }

        delete(root, 5);
        inorder(root);

    }
}
