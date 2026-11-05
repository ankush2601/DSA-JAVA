package Tree;

public class BinaryTree {
    public static class Node {      // Node class
        int data;
        Node left;
        Node right;


        Node(int data){            // constructor
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }
    public static class BinaryTreeB{
        static int ind = -1;                            //ind update
        public static Node buildTree(int nodes[]){      //implementation of tree for the preorder
            ind++;
            if(nodes[ind] == -1){
                return null;
            }
            Node newNode = new Node(nodes[ind]);
            newNode.left = buildTree(nodes);
            newNode.right = buildTree(nodes);
            return newNode;
        }
        public static void inOrder(Node root ){
           if(root == null){
               return ;
           }
           inOrder(root.left);
           System.out.print(root.data+" ");
           inOrder(root.right);

        }
        public static void postOrder(Node root){

            if(root == null){   //base case
                return;
            }
            postOrder(root.left);
            postOrder(root.right);
            System.out.println(root.data+" ");
        }
    }

    public static void main(String[] args){
        int node[]={1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};
        BinaryTreeB tree = new BinaryTreeB();
        Node root = tree.buildTree(node);

        tree.inOrder(root);
        tree.postOrder(root);

    }
}
