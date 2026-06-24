package org.inventory;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);

        root.right.left = new Node(6);
        root.right.right = new Node(7);

        /*      1
              /   \
             2    3
            / \
            4 5   */


        StringBuilder sb = new StringBuilder();
        boolean nodeAvailable = true;
        sb.append(String.valueOf(root.getVal()) + "\n");
        Node traverseNode = root;
        Node prevNode = root;

        while(nodeAvailable){
            nodeAvailable = traverseNode.left!=null || traverseNode.right!=null;
            if(traverseNode.left==null && traverseNode.right==null){
                traverseNode = prevNode.right;
            }

            if(traverseNode.left!=null){
                sb.append("/");
            }
            if(traverseNode.right!=null){
                sb.append("\\" + "\n");
            }
            if(traverseNode.left!=null){
                sb.append(traverseNode.left.getVal());
            }

            if(traverseNode.right!=null){
                sb.append(traverseNode.right.getVal() +"\n");
            }
            prevNode = traverseNode;
            traverseNode = traverseNode.left;

        }


        System.out.println(sb.toString());




    }
}