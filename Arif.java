import javax.swing.tree.TreeNode;

class Node {
    int data;
    Node left;
    Node right;

    Node(int data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}

class Arif{
    public static void kLevel(Node root, int level, int k) { // k level leetcode--1161
        if(root == null){
            return;
        }
        if(level == k){
            System.out.print(root.data + " ");
            return;
        }
        kLevel(root.left, level + 1, k);
        kLevel(root.right, level + 1, k);
    }

    public static Node lca(Node root, int n1,int n2){     //lowest common ancestor leetcode --
        if(root == null || root.data == n1 || root.data == n2){
            return root;
        }
        Node leftLca = lca(root.left, n1, n2);
        Node rightlca = lca(root.right, n1, n2);

        if(rightlca == null) return leftLca;
        if(leftLca == null) return rightlca;
        return root;
    }

    public static int transformTOSumTree(Node root){   // transform to sum tree leetcode -- 
        if(root == null){
            return 0;
        }
        int leftChild = transformTOSumTree(root.left);
        int rightChild = transformTOSumTree(root.right);
        int newLeft = root.left==null?0:root.left.data;
        int newRight = root.right==null?0:root.right.data;
        int data = root.data;
        root.data = newLeft+leftChild + newRight+rightChild;
        return data;
    }

   

    public TreeNode bstToGst(TreeNode root) {  // leetcode approach 1038. Binary Search Tree to Greater Sum Tree You must traverse the BST in reverse inorder (right → node → left) and maintain a global sum.
        if (root == null) return null;
        bstToGst(root.right);

        sum += root.val;     
        root.val = sum;     

        bstToGst(root.left);

        return root;
    }

    public static int kthAncestor(Node root, int n, int k){  // kth Ancestor
        if(root == null) return -1;
        if(root.data == n) return 0;
        int leftDis=kthAncestor(root.left, n, k);
        int rightDis=kthAncestor(root.right, n, k);
        if(leftDis==-1 && rightDis==-1){
            return -1;
        }
        int max = Math.max(leftDis,rightDis);
        if(max+1 == k) System.out.println(root.data);
        return max+1;
    }


    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(6);
        root.right.right = new Node(7);

        int n1=4,n2=7;
        System.out.println(transformTOSumTree(root)); 
    }
}

// solution (practice)
//Question 1 : Check if a Binary Tree is univalued or not
// A binary tree is uni-valued if every node in the tree has the same value.
// Given the root of a binary tree, return true if the given tree is uni-valued, or false otherwise.
import java.util.*;

class Solution {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
            left = right = null;
        }
    }

    static boolean isUnivalTree(Node root) {
        if (root == null) return true;

        if (root.left != null && root.data != root.left.data)
            return false;

        if (root.right != null && root.data != root.right.data)
            return false;

        return isUnivalTree(root.left) && isUnivalTree(root.right);
    }

    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(1);
        root.right = new Node(1);
        root.left.left = new Node(1);
        root.left.right = new Node(1);
        root.right.right = new Node(1);

        if (isUnivalTree(root)) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }
}


// question 2:
// 226. Invert Binary Tree
// Given the root of a binary tree, invert the tree, and return its root.
class Solution {
    public TreeNode invertTree(TreeNode root) {
        if (root == null) return null;

        TreeNode temp = root.left;
        root.left = root.right;
        root.right = temp;
        invertTree(root.left);
        invertTree(root.right);

        return root;
    }
}


// Question 3 : Delete leaf nodes with values as x
class Solution {

    public TreeNode removeLeafNodes(TreeNode root, int x) {
        if (root == null) return null;

        root.left = removeLeafNodes(root.left, x);
        root.right = removeLeafNodes(root.right, x);

        if (root.left == null && root.right == null && root.val == x) {
            return null; 
        }

        return root;
    }
}


//question 4: 652. Find Duplicate Subtrees
// Given the root of a binary tree, return all duplicate subtrees.
// For each kind of duplicate subtrees, you only need to return the root node of any one of them.
// Two trees are duplicate if they have the same structure with the same node values.
class Solution {

    Map<String, Integer> map = new HashMap<>();
    List<TreeNode> result = new ArrayList<>();

    public List<TreeNode> findDuplicateSubtrees(TreeNode root) {
        serialize(root);
        return result;
    }

    private String serialize(TreeNode root) {
        if (root == null) return "#"; 

        String s = root.val + "," + serialize(root.left) + "," + serialize(root.right);

        map.put(s, map.getOrDefault(s, 0) + 1);

        if (map.get(s) == 2) {
            result.add(root);
        }

        return s;
    }
}


// question 5: leetcode---124. Binary Tree Maximum Path Sum
//A path in a binary tree is a sequence of nodes where each pair of adjacent nodes in the sequence has an edge connecting them. A node can only appear in the sequence at most once. Note that the path does not need to pass through the root.
//The path sum of a path is the sum of the node's values in the path.
//Given the root of a binary tree, return the maximum path sum of any non-empty path.
class Solution {

    int maxSum = Integer.MIN_VALUE;

    public int maxPathSum(TreeNode root) {
        maxGain(root);
        return maxSum;
    }

    private int maxGain(TreeNode node) {
        if (node == null) return 0;

        int leftGain = Math.max(0, maxGain(node.left));
        int rightGain = Math.max(0, maxGain(node.right));
        int currentPath = node.val + leftGain + rightGain;
        maxSum = Math.max(maxSum, currentPath);
        return node.val + Math.max(leftGain, rightGain);
    }
}

// minimum distance between two nodes 
class Solution {
    public TreeNode lca(TreeNode root, int p, int q) {
        if (root == null || root.val == p || root.val == q) {
            return root;
        }
        
        TreeNode left = lca(root.left, p, q);
        TreeNode right = lca(root.right, p, q);
        
        if (left != null && right != null) return root;
        
        return left != null ? left : right;
    }
    public int findLevel(TreeNode root, int target, int level) {
        if (root == null) return -1;
        if (root.val == target) return level;
        
        int left = findLevel(root.left, target, level + 1);
        if (left != -1) return left;
        
        return findLevel(root.right, target, level + 1);
    }
    public int findDistance(TreeNode root, int p, int q) {
        TreeNode lcaNode = lca(root, p, q);
        
        int d1 = findLevel(lcaNode, p, 0);
        int d2 = findLevel(lcaNode, q, 0);
        
        return d1 + d2;
    }
}

