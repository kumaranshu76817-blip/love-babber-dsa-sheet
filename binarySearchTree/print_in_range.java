public class print_in_range {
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
           root = new Node(val);
           return root;
        }
        if(root.data > val){
            root.left =  insert(root.left, val);
        }
        else {
            root.right = insert(root.right, val);
        }

        return root;
    }

    public static void inorder(Node root){
        if(root == null){
            return;
        }
        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    public static void inRange(Node root , int x, int y){
        if(root == null){
            return;
        }
        if(root.data >= x && root.data <= y){
            inRange(root.left, x, y);
            System.out.print(root.data + " ");
            inRange(root.right, x, y);
        }

        else if(root.data >= y){
            inRange(root.left, x, y);
        }
        else{
            inRange(root.right, x, y);
        }
    }

    public static void main(String[] args) {
        int [] nodes = {5,4,3,2,6,7};
        Node root = null;
        for(int i=0; i<nodes.length; i++){
            root = insert(root, nodes[i]);
        }

        // inorder(root);


        //print in range
        inRange(root, 2, 7);

    }
}
