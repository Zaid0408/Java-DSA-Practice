import java.util.Queue;
import java.util.Stack;
import java.util.TreeMap;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

public class BinTree {

    static class node{
        int data;
        node left;
        node right;
        node(int data){
            this.data=data;
            this.left=null;
            this.right=null;
        }
    }

    static class ListNode{
        int data;
        ListNode next;
        ListNode(){
            this(0);
        }
        ListNode(int data){
            this.data=data;
        }
        ListNode(int data, ListNode next){
            this.data=data;
            this.next=next;
        }
    }

    // PATTERN 1: Core tree construction, traversal, and level-order processing

    static int idx=-1;

    static node maketreePre(int nodes[]){// make tree from given preordered list
        idx++;
        if(nodes[idx]==-1 || idx>=nodes.length){
            return null;
        }
        node newNode=new node(nodes[idx]);
        newNode.left=maketreePre(nodes);
        newNode.right=maketreePre(nodes);
        return newNode;
    }

    void PreOrder(node root){ // PreOrder Traversal
        if(root==null){
            System.out.print("null ,");
            return;
        }
        System.out.print(root.data+" ,");
        PreOrder(root.left);
        PreOrder(root.right);
    }

    void InOrder(node root){//  InOrder Traversal
        if(root==null){
            System.out.print("null ,");
            return;}
        InOrder(root.left);
        System.out.print(root.data+" ,");
        InOrder(root.right);
    }

    void PostOrder(node root){// PostOrder Traversal
        if(root==null){
            System.out.print("null ,");
            return;}
        PostOrder(root.left);
        PostOrder(root.right);
        System.out.print(root.data+" ,");
    }

    /**
     * Given the root of a binary tree, return the values of its nodes level by level.
     * Visit nodes from left to right within each level, starting at the root.
     * Return the levels as a list of lists; an empty tree produces an empty result.
     */
    // leetcode 102. Binary Tree Level Order Traversal
    void levelOrder(node root){ // Iterative approach
        List<Integer> res=new ArrayList<>(); // how a single list is storing the levl order traversal.
        /*
         * Remember that level order traversal is a breadth first search technique.
         * check leetcode question level order for better approach
         */
        if(root==null){
            return;
        }
        Queue<node> q=new LinkedList<>();
        q.add(root);
        q.add(null);
        while(!q.isEmpty()){
            node curr=q.remove();
            if(curr==null){
                System.out.println();
                if(q.isEmpty()){
                    break;
                }
                else{
                    q.add(null);
                    continue;
                }
            }
            else{
                res.add(curr.data);
                System.out.print(curr.data+" ,");
                if(curr.left!=null){
                    q.add(curr.left);
                }
                if(curr.right!=null){
                    q.add(curr.right);
                }
            }
        }

    }

    // leetcode 102. Binary Tree Level Order Traversal (dfs)
    public void traverse(node root,List<List<Integer>> ans, int level) // level=0 initially
    { // Level order traversal store result in ans arraylist.
        // dfs traversal recursion approach
        if(root==null)
            return;
        if(ans.size()==level){
            List<Integer> l=new ArrayList<>();
            l.add(root.data);

        }
        else{
            ans.get(level).add(root.data);
        }
        traverse(root.left,ans,level+1);
        traverse(root.right,ans,level+1);
    }

    /**
     * Return the binary tree's node values one level at a time.
     * Alternate the direction at each level: left-to-right, then right-to-left.
     * The first level, containing the root, is read from left to right.
     */
    // leetcode 103. Binary Tree Zigzag Level Order Traversal
    // same logic as level order traversal(dfs here) just reverse the alternate rows in the list.
    public List<List<Integer>> zigzagLevelOrder(node root) {
        List<List<Integer>> ans=new ArrayList<>();
        traverse(root,ans,0);
        for(int i=0;i<ans.size();i++)
        {
            if(i%2==1)
            {
                Collections.reverse(ans.get(i));
            }
        }
        return ans;
    }
    // leetcode 199 . Rightside view of the binary tree 
    // Given the root of a binary tree, imagine yourself standing on the right side of it, 
    // return the values of the nodes you can see ordered from top to bottom.
    public List<Integer> rightSideView(node root) {
        List<Integer> ans=new ArrayList<>();
        rightSideTraversal(root,0,ans);
        return ans;
    }
    public void rightSideTraversal(node root,int level,List<Integer> ans)
    {
        if(root==null)
            return;
        if(ans.size()==level)
        {
            ans.add(root.data);
        }

        rightSideTraversal(root.right,level+1,ans); 
        // this is the main difference between level order traversal and right side traveral
        // level order claculates root.left first and then root.right
        // this does the opposite by doing the opposite when ans.size()==level the rightost element comes first
        // in this level order traversla we check from right side instead of left
        rightSideTraversal(root.left,level+1,ans);

    }

    public void dfs(node root) {
        // dfs traversal on tree iterative
        // dfs uses stack and bfs uses queue
        if (root == null) return;

        Stack<node> stack = new Stack<>();
        stack.push(root);

        while (!stack.isEmpty()) {
            node currentNode = stack.pop();
            System.out.print(currentNode.data + " ");  // Visit the node

            // Push right child first so that left child is processed first
            // when we pop the left child willget printed first
            if (currentNode.right != null) {
                stack.push(currentNode.right);
            }
            if (currentNode.left != null) {
                stack.push(currentNode.left);
            }
        }
    }

    public void dfs2(node root, int depth,List<List<Integer>> result) {
        if (root == null) return;

        // Ensure the ArrayList has space for the current depth level
        if (depth >= result.size()) {
            result.add(new ArrayList<>());  // Create a new list for the current depth
        }

        // Add the current node's value to the list corresponding to the current depth
        result.get(depth).add(root.data);

        // Recursively visit the left subtree
        dfs2(root.left, depth + 1,result);

        // Recursively visit the right subtree
        dfs2(root.right, depth + 1,result);
    }

    public void bfs(node root) {
        // bfs using a queue
        if(root==null){
            return;
        }
        Queue<node> q=new LinkedList<>();
        q.add(root);
        while(!q.isEmpty()){
            node curr=q.remove(); // pop the parent
            System.out.print(curr.data+" ,");
            if(curr.left!=null){ // add left child to the queue
                q.add(curr.left);
            }
            if(curr.right!=null){ // add right child
                q.add(curr.right);
            }
        }
    }

    public static void KLevel(node root, int k){
        if(root==null)
            return;
        if(k==3){ // k=3 means 3rd level
            System.out.print(root.data+" ,");
        }
        KLevel(root.left, k+1);
        KLevel(root.right, k+1);
    }

    /**
     * Find the level of a binary tree whose node values have the greatest sum.
     * Levels are numbered starting at 1 for the root.
     * If multiple levels tie, return the smallest level number.
     */
    // lc 1161

    public int maxLevelSum(node root) {
        int gh=Integer.MIN_VALUE;
        List<Integer> ll=new ArrayList<>();
        levelOrder(root,ll,0);
        int k=-1;
        for(int i=0;i<ll.size();i++)
        {
            if(ll.get(i) >gh)
            {
                gh=ll.get(i);k=i+1;
            }
        }
        return k;

    }

    public void levelOrder(node root,List<Integer> l, int level)
    {
        if(root==null)
            return;

        if(l.size()==level)
        {
            l.add(root.data);
        }
        else{
            l.set(level,l.get(level)+root.data);
        }
        levelOrder(root.left,l,level+1);
        levelOrder(root.right,l,level+1);
    }

    // PATTERN 2: Top-down DFS, path accumulation, and state passed to children

    // All paths of root to all leaf nodes , each list conatins path from the root to one leaf node
    /*
Intuition:
- Carry a list representing the current path.
- Add node before recursion.
- At a leaf, save a copy of the path.
- Remove the last node while backtracking.
*/
    List<List<Integer>> ans1=new ArrayList<>();

    public List<List<Integer>> allRootToLeaf(node root) {
        dfs(root ,new ArrayList<>());
        return ans1;
    }

    public void dfs(node root,List<Integer> path)
    {
        if(root==null)
            return;
        path.add(root.data);
        if(root.left==null && root.right==null)
        {
            ans1.add(new ArrayList<>(path));
        }
        else{
            dfs(root.left,path);
            dfs(root.right,path);
        }
        path.remove(path.size()-1); // similar to recursion probelms , backtracking step
// Remember:
//Choose → Explore → Undo similar to recursion
    }

    /**
     * You are given the root of a binary tree containing digits from 0 to 9 only.
     * Each root-to-leaf path represents a number formed by concatenating its node values.
     * Return the sum of all numbers represented by these paths.
     * A leaf is a node with no children.
     * Example is we have 
     *        1
     *     2    3
     *  4     5     6
     * Then paths are 1->2->4 1->3->5 and 1->3->6 so numbers are 124+135+136=395 which is the answer
     * NOT BE CONFUSED WITH ADDING ALL VALUES OF EACH NODE IN A TREE.
     */
    // lc 129 same pattern as above

    List<Integer> ans2=new ArrayList<>();

    public int sumNumbers(node root) {
        dfs(root,0);
        int sum=0;
        for(int i=0;i<ans2.size();i++)
        {
            sum+= ans2.get(i);
        }
        return sum;
    }

    public void dfs(node root,int path)
    {
        if(root==null)
            return;
        path= path*10+root.data;
        if(root.left==null && root.right==null)
        {
            ans2.add(path);
        }
        else{
            dfs(root.left,path);
            dfs(root.right,path);
        }
        path=path-root.data;
        path= path /10; // similar to recursion probelms , backtracking step

    }

    /**
     * Return every root-to-leaf path in the binary tree as a string.
     * Represent each path by joining its node values with "->".
     * A leaf is a node with no children.
     */
    // lc 257 Binary tree paths
    // same pattern as above
    /*
Intuition:
- Maintain the current root-to-node path.
- On reaching a leaf, save the current path.
- Backtrack after exploring each child.
- Choose -> Explore -> Undo.
*/
    List<String> ans3=new ArrayList<>();

    public List<String> binaryTreePaths(node root) {
        dfs(root, new StringBuilder());
        return ans3;
    }

    public void dfs(node root, StringBuilder sb)
    {
        if(root==null)
        {
            return;
        }
        int len = sb.length();// important step to use legth as to help enable backtracking and removal later
        if(root.left==null && root.right ==null){
            sb.append(root.data+"");
            ans3.add(sb.toString());
        }
        else{
            sb.append(root.data+""+"->");
            dfs(root.left,sb);
            dfs(root.right,sb);
        }
        sb.setLength(len);
    }

    /**
     * Find the longest path in the tree where each move alternates between left and right.
     * The path may start at any node and does not need to end at a leaf.
     * Return its length in edges.
     */
    // leetcode 1372. Longest ZigZag Path in a Binary Tree
    /*
 * Longest ZigZag Path - Intuition:
 * A ZigZag path must alternate between LEFT and RIGHT at every step.
 * Therefore, we need to remember the direction of the previous move.
 * If the previous move was LEFT, the next move must be RIGHT, and vice versa.
 * When we continue in the correct direction, increase the current ZigZag length.
 * Starting the same direction again breaks the ZigZag, so its length effectively resets.
 * Key idea: when the next decision depends on the previous direction, include direction in the state.
 */
    public int longestZigZag(node root) {
        return helperZigZag(root,0,0)-1;
    }

    public int helperZigZag(node root, int left, int right)
    {
        if(root==null)
            return Math.max(left,right);
        int leftLen=helperZigZag(root.left,right+1,0);
        int rightLen=helperZigZag(root.right,0,left+1);

        return Math.max(leftLen,rightLen);
    }

    // PATTERN 3: Bottom-up DFS and subtree information

    // Height of tree is number of nodes from root to deepest node count one at a level
    // Recursion based: height at node is= 1+ max( height of left , height of right )

    public static int CountNodes(node root){
        if(root==null){
            return 0;
        }
        if(root.left==null && root.right==null){
            return 1;
        }
        int left=CountNodes(root.left);
        int right=CountNodes(root.right);
        return left+right+1;
    }

    public static int SumOfNodes(node root){
        if(root==null){
            return 0;
        }
        if(root.left==null && root.right==null){
            return root.data;
        }
        int left= SumOfNodes(root.left);
        int right=SumOfNodes(root.right);
        return left+right+root.data;
    }

    public static int heightOfTree(node root){
        if(root==null){
            return 0;
        }
        if(root.left==null && root.right==null){
            return 1;
        }
        int left=heightOfTree(root.left);
        int right=heightOfTree(root.right);
        return Math.max(left,right)+1;
    }

/*
A few "golden templates" to remember

These patterns cover most tree interview questions:

/*
1. Top-Down DFS:
Parent passes information to children.
Examples:
- Validate BST (Range)
- Path Sum
- Root-to-Leaf problems
*/
/*
2. Bottom-Up DFS:
Children return information to parent.
Examples:
- Diameter
- Balanced Tree
- Maximum Path Sum
- House Robber III
*/
/*
Tree + BFS:
Process level by level.
Examples:
- Level Order
- Zigzag
- Max Level Sum
- Right View
*/
/*
3. Tree -> Graph:
Build parent pointers first.
Then perform BFS from any node.
Examples:
- Distance K
- Burning Tree
- Infection problems

These short comments are usually enough to reconstruct the full solution during revision without rereading the entire algorithm.

*/

    /**
     * Determine whether a binary tree is height-balanced.
     * For every node, the heights of its left and right subtrees may differ by at most one.
     * This condition must hold throughout the entire tree.
     */
    // leetcode 110 balanced binary tree
    /*
Intuition:
- Every node asks its children for their heights.
- If |leftHeight - rightHeight| > 1, tree is unbalanced.
- Return height upwards while checking balance.
- Bottom-up postorder traversal.
*/
    // similar approach to calculating height but if diiference is more than 1 directly return -1;
    public boolean isBalanced(node root) {
        if(root==null || (root.left ==null && root.right==null))
            return true;

        if(depthDiff(root)==-1)
            return false;

        return true;
    }

    private int depthDiff(node root)
    {
        if(root==null)
            return 0;

        int lh=depthDiff(root.left);
        int rh=depthDiff(root.right);
        if(lh ==-1 || rh ==-1)
            return -1;

        if(Math.abs(rh-lh)>1)
            return -1;

        return Math.max(lh,rh)+1;
    }

    // Diameter of root = max (height of left subtree + height of right subtree) , max(diameter of left subtree , diameter of right subtree))
    public static int diameterOfTree(node root){ // o(n^2) time complexity
        if(root==null)
            return 0;

        int leftDiameter=diameterOfTree(root.left);
        int leftHeight=heightOfTree(root.left);
        int rightDiameter=diameterOfTree(root.right);
        int rightHeight=heightOfTree(root.right);
        return Math.max(Math.max(leftDiameter,rightDiameter),leftHeight+rightHeight);
    }

    // alternate soln O(n)
    int diameter=0;

 // has to be global

    // Intuition: Calulate the height and diameter at the same time instead of looping again and again
    // same formula as above for height and diameter
    // lc 543 diameter of binary tree
    /**
     * Find the diameter of a binary tree: the length of the longest path between any two nodes.
     * The path may pass through the root or lie entirely within one of its subtrees.
     * Length is measured in edges, not nodes.
     */
    /*
Intuition:
- Diameter through a node = leftHeight + rightHeight.
- While calculating height, update the maximum diameter.
- Return height = 1 + max(leftHeight, rightHeight).
- One DFS computes both height and diameter.
*/
    public int diameterOfBinaryTree(node root) {
        height(root);
        return diameter;
    }

    private int height(node root)
    {
        if(root==null)
            return 0;
        int lh= height(root.left);
        int rh= height(root.right);

        diameter= Math.max(diameter , lh+rh);
        return Math.max(lh,rh)+1;
    }

    // similar to diameter lc 687 - longest univalue path
    /**
     * Find the longest path in which every node has the same value.
     * The path may pass through any node and can extend into both of its subtrees.
     * Return its length in edges; the path may also contain just one node.
     */
    int an=0;

    public int longestUnivaluePath(node root) {
        if(root==null)
            return 0;
        helper(root,root.data);
        return an;
    }

    public int helper(node root,int val)
    {
        if(root==null)
            return 0;

        int lh=helper(root.left,root.data);
        int rh=helper(root.right,root.data);

        an=Math.max(an,lh+rh);
        if(root.data==val)
            return Math.max(lh,rh)+1;
        return 0;
    }

    /**
     * Find the maximum sum of node values along any non-empty path in the tree.
     * A path follows parent-child connections and may start and end at any nodes.
     * It may pass through a node and continue into both its left and right subtrees.
     */
    // lc 124 binary tree maximum path sum
    /*
Intuition:
- Each node receives the maximum gain from left and right.
- Ignore negative gains by taking max(0, gain).
- Update answer using left + root + right.
- Return root + max(leftGain, rightGain) upwards.
*/
    int out=Integer.MIN_VALUE;

    public int maxPathSum(node root) {
        if(root==null)
            return 0;
        if(root.left==null && root.right==null)
            return root.data;
        maxSum(root);
        return out;
    }

    public int maxSum(node root)
    {
        if(root==null)
            return 0;

        int leftSum=maxSum(root.left);
        int rightSum=maxSum(root.right);

        leftSum=Math.max(0,leftSum); // change negative sums to zero so that they dont have a say in the final answer
        rightSum=Math.max(0,rightSum);

        int rootSum=leftSum+rightSum+root.data;
        out=Math.max(out,rootSum);

        return Math.max(leftSum,rightSum)+root.data; // either on of the max because it helps us find path we cannot consider both right and left for one path
    }

    static class Info{
        int ht,diameter;
        Info(int ht,int diameter){
            this.ht=ht;
            this.diameter=diameter;
        }
    }

    //
    public static Info diameterOfTree2(node root){ // o(n) time complexity
        if(root==null)
            return new Info(0,0);
        Info leftDiameter=diameterOfTree2(root.left);
        Info rightDiameter=diameterOfTree2(root.right);

        int diam=Math.max(Math.max(leftDiameter.diameter,rightDiameter.diameter),leftDiameter.ht+rightDiameter.ht+1);
        int ht=Math.max(leftDiameter.ht,rightDiameter.ht)+1;

        return new Info(ht,diam);
    }

     // Leetcode 114 Flatten Binary Tree to Linked List
    // Preorder traversal bit we start to build the llist from the rightmost side of the tree 
    /*
Intuition:
- Final tree should follow preorder (Root -> Left -> Right).
- Build the answer backwards using reverse preorder (Right -> Left -> Root).
- 'helper' always points to the already flattened list.
- Flatten right first, then left, so when processing root, its next node is already known.
- Connect root.right = helper, root.left = null, then move helper = root.
*/
    private node helper=null;
    public void flatten(node root) {
        if(root==null)
            return;
        
        flatten(root.right);
        flatten(root.left);
        root.right=helper;
        root.left=null;
        helper=root;
    }


    // PATTERN 4: Lowest common ancestor and node-to-node paths

    public static node lowestCommonAncestorWithPaths(node root, node p, node q) {
        ArrayList<node> path1=new ArrayList<>();
        ArrayList<node> path2=new ArrayList<>();
        getPath(root, p, path1);
        getPath(root, q, path2);
        int i=0,j=0;

        while(i<path1.size() && j<path2.size()){
            if(path1.get(i)!=path2.get(j))
            {
                break;
                /*
                * to check the last common node between both the list is where the lca is present
                * if unequal means previous node is lca
                */
            }
            i++;
            j++;
        }
        return path1.get(i-1);

    }

    public static boolean getPath(node root, node p, ArrayList<node> path){
        if(root==null){
            return false;
        }
        path.add(root);
        if(root==p){
            return true;
        }
        boolean a=getPath(root.left, p, path);
        boolean b=getPath(root.right, p, path);
        if(a || b){
            return true;
        }
        path.remove(path.size()-1);
        return false;
    }

    // Another approach
    public static node lowestCommonAncestor2(node root, node p, node q) {
        if( root==p || root==q|| root==null){
            return root;
        }
        node left=lowestCommonAncestor2(root.left, p, q);
        node right=lowestCommonAncestor2(root.right, p, q);
        if(left==null)
        {
            return right;
        }
        /*
        * if left is null then right tree has both p and q nodes and hence lca is in right tree
        * else if right is null then left tree has both p and q nodes and hence lca is in left tree
        */
        if(right==null)
        {
            return left;
        }
        return root;
        // if both left and right are not null then root is the lca
    }

    /**
     * Find the lowest common ancestor of two given nodes in a binary tree.
     * The LCA is the deepest node that has both nodes as descendants,
     * with a node considered a descendant of itself.
     */
    // lc 236 lowest common ancestor of a binary tree
    public node lowestCommonAncestor(node root, node p, node q) {
        if(root==null || root==p || root==q)
            return root;
        node left=lowestCommonAncestor(root.left, p, q);
        node right=lowestCommonAncestor(root.right, p, q);
        if(left==null)
            return right;
        if(right==null)
            return left;
        return root;
    }

    public static int MinDistanceBetweenNodes(node root, node p, node q){
        /*
        * Minimum distance between two nodes in a tree
        * similar logic when compared to lowest common ancestor
        */
        if(root==null)
            return -1;
        if( root==p || root==q){
            return 0;
        }
        int left=MinDistanceBetweenNodes(root.left, p, q);
        int right=MinDistanceBetweenNodes(root.right, p, q);
        if(left==-1 && right==-1)
            return -1;
        else if(left==-1)
            return right+1;
        else if(right==-1)
            return left+1;
        return Math.min(left,right)+1;
    }

    // PATTERN 5: BFS with positional coordinates or indices

    // Tough question: Leetcode 987. Vertical Order Traversal of a Binary Tree
    class VerticalPair{
        node node;
        int row,col;
        public VerticalPair(node node,int row,int col)
        {
            this.node=node;this.row=row;this.col=col;
        }
    }

    /**
     * Return the tree's values grouped by vertical columns, from the leftmost column to the rightmost.
     * Within each column, order nodes from top to bottom; when nodes share the same row and column,
     * list their values in ascending order.
     */
    /**
     * BFS visits each node while carrying its row and column, assigning children positions
     * (row + 1, col - 1) and (row + 1, col + 1). The outer TreeMap sorts columns left to right,
     * and each inner TreeMap sorts rows top to bottom. A PriorityQueue sorts values that land
     * at the exact same row and column, as required by the problem. Reading these maps in order
     * builds the result without needing a separate global sort.
     */
    public List<List<Integer>> verticalTraversal(node root) {
        List<List<Integer>> ans=new ArrayList<>();
        Queue<VerticalPair> q=new LinkedList<>();
        TreeMap<Integer, TreeMap<Integer, PriorityQueue<Integer>>> map = new TreeMap<>();
        q.add(new VerticalPair(root,0,0));
        int r=0,c=0;
        while(!q.isEmpty())
        {
            VerticalPair p=q.poll();
            node node=p.node;
            r=p.row;c=p.col;

            map.putIfAbsent(c, new TreeMap<>());
            map.get(c).putIfAbsent(r, new PriorityQueue<>());
            map.get(c).get(r).add(node.data);

            if (node.left != null) {
                q.add(new VerticalPair(node.left, r + 1, c - 1));
            }
            if (node.right != null) {
                q.add(new VerticalPair(node.right, r + 1, c + 1));
            }
        }
        for (TreeMap<Integer, PriorityQueue<Integer>> rows : map.values()) {
            List<Integer> colList = new ArrayList<>();
            for (PriorityQueue<Integer> pq : rows.values()) {
                while (!pq.isEmpty()) {
                    colList.add(pq.poll());
                }
            }
            ans.add(colList);
        }
        return ans;
    }

    /**
     * Find the maximum width among all levels of a binary tree.
     * Width includes the gaps between the leftmost and rightmost non-null nodes,
     * as if the tree were a complete binary tree.
     */
    // lc 662 maximum width of binary tree
    /*
Intuition:
- Assign indices as if the tree were complete.
- Left = 2*i+1, Right = 2*i+2.
- Width = lastIndex - firstIndex + 1.
- Normalize indices at each level to avoid overflow.
*/
    class WidthPair {
        node node;
        long index;
        WidthPair(node node, long index){
            this.node=node;
            this.index=index;
        }
    }

    public int widthOfBinaryTree(node root) {
        if(root==null)
            return 0;
        Queue<WidthPair> q=new LinkedList<>();
        q.offer(new WidthPair(root,0));
        int maxi=0;
        while(!q.isEmpty()) // BFS ALGO
        {
            long first=0,last=0;
            long minIdx=q.peek().index;
            int size=q.size();
            for(int i=0;i<size;i++)
            {
                WidthPair cur=q.poll(); //using quque means bfs
                long idx=cur.index- minIdx;
                if(i==0)
                    first=idx;

                if(i==size-1)
                    last=idx;
                if(cur.node.left!=null)
                    q.offer(new WidthPair(cur.node.left, 2*idx +1));

                if(cur.node.right!=null)
                    q.offer(new WidthPair(cur.node.right, 2*idx +2));

                maxi=Math.max(maxi, (int)(last-first+1));
            }
        }
        return maxi;

    }

    // PATTERN 6: Tree-to-graph conversion followed by BFS

    // NOTE : When you have to traverse back use a map to store the parent node
    // turned a Binary Tree into an Undirected Graph, this method is incredible and extremely useful.
    // this loigic is used here

    /**
     * Given a target node and an integer k, return the values of all nodes
     * whose shortest path from the target contains exactly k edges.
     * The path may travel through parents as well as children.
     */
    // leetcode 863 All nodes distance k in binary tree

    /*
Intuition:
- Convert the tree into an undirected graph using parent pointers.
- Start BFS from the target node.
- Explore left, right, and parent.
- Stop after reaching distance K.
*/

    public List<Integer> distanceK(node root, node target, int k) {
        Map<node,node> parent_track= new HashMap<>();
        markParents(root,target,parent_track);
        Map<node,Boolean> visited=new HashMap<>();
        Queue<node> vi=new LinkedList<>();
        vi.offer(target);
        visited.put(target,true);
        int cur=0;
        while(!vi.isEmpty())
        {
            if(k==cur) break;
            cur++;
            int size=vi.size();
            for(int i=0;i<size;i++)
            {
                node no=vi.poll();
                if(no.left!=null && visited.get(no.left)==null)
                {
                    visited.put(no.left,true);
                    vi.offer(no.left);
                }
                if(no.right!=null && visited.get(no.right)==null)
                {
                    visited.put(no.right,true);
                    vi.offer(no.right);
                }
                if(parent_track.get(no)!=null && visited.get(parent_track.get(no))==null)
                {
                    vi.offer(parent_track.get(no));
                    visited.put(parent_track.get(no),true);
                }
            }

        }

        List<Integer> ans=new ArrayList<>();
        while(!vi.isEmpty())
        {
            node no=vi.poll();
            ans.add(no.data);
        }
        return ans;
    }

    private void markParents(node root, node target, Map<node,node> parent_track)
    {
        Queue<node> qu=new LinkedList<>();
        qu.offer(root);
        while(!qu.isEmpty())
        {
            node no=qu.poll();
            if(no.left!=null)
            {
                parent_track.put(no.left,no);
                qu.offer(no.left);
            }
            if(no.right!=null)
            {
                parent_track.put(no.right,no);
                qu.offer(no.right);
            }
        }
    }

    /*
    Relationship between the problems
1. LeetCode 863 coded just above
Step 1:
Build parent pointers

Step 2:
Start BFS from target

Step 3:
Stop when distance == K

Return remaining nodes.
2. Burn Tree
Step 1:
Build parent pointers

Step 2:
Start BFS from target

Step 3:
DO NOT STOP
    */

// Minimum time taken to burn the BT from a given Node
// Minimum operations required to burn the BT from a given Node

/*
Intuition:
- Same approach as Distance K.
- Build parent pointers first.
- Start BFS from the target node.
- Every BFS level represents one second of burning.
- Continue until all nodes are visited.
*/
    public int timeToBurnTree(node root, int start) {
        //your code goes here
        Map<node,node> parent_track= new HashMap<>();
        node cur=markParents(root,parent_track,start);
        Map<node,Boolean> visited=new HashMap<>();
        Queue<node> vi=new LinkedList<>();
        vi.offer(cur);
        visited.put(cur, true);
        int count=0;
        while(!vi.isEmpty())
        {
            int s=vi.size();
            count++;
            for(int i=0;i<s;i++)
            {
                node no=vi.poll();
                if(no.left!=null && visited.get(no.left)==null)
                {
                    vi.offer(no.left);
                    visited.put(no.left,true);
                }
                if(no.right!=null && visited.get(no.right)==null)
                {
                    vi.offer(no.right);
                    visited.put(no.right,true);
                }
                if(parent_track.get(no)!=null && visited.get(parent_track.get(no))==null)
                {
                    vi.offer(parent_track.get(no));
                    visited.put(parent_track.get(no),true);
                }

            }
        }

        return count-1;

    }

    private node markParents(node root, Map<node,node> parent_track,int start)
    {
        Queue<node> qu=new LinkedList<>();
        qu.offer(root);
        node cur=null;
        while(!qu.isEmpty())
        {
            node no=qu.poll();
            if(no.data==start)
            {
                cur=no; // needed to get the start node from value
            }
            if(no.left!=null)
            {
                parent_track.put(no.left,no);
                qu.offer(no.left);
            }
            if(no.right!=null)
            {
                parent_track.put(no.right,no);
                qu.offer(no.right);
            }
        }
        return cur;
    }

    // PATTERN 7: Structural subtree matching

    // Subtree is present in another tree or not
    /*
     * SubTree must be in the same fomat as present in the original tree and must be in the same order
     * ex           1
     *             / \
     *           2     3            2
     *          / \   / \          / \
     *         4   5 6   7        4   5
     *           main tree      Sub tree
     * same format and value hence return true
     */

     // check if node and subnode are identical or not by comparing both roots and their left and right subtrees
    public static boolean isIdentical(node root, node subRoot){
        if(root==null && subRoot==null){// both are same at base case
            return true;
        }
        else if(root==null || subRoot==null || root.data!=subRoot.data){
            // If one of them is null or not same return false
            return false;
        }
        if(!isIdentical(root.left,subRoot.left) || !isIdentical(root.right,subRoot.right)){
            // check if left and right subtrees are identical or not. If not return false
            return false;
        }
        // above conditions not satisfied then is truly identical
        return true;
    }

    /*
     * Check if subroot is present in main tree
     * if root has same data as subroot check if they are identical by calling isIdentical
     * if both conditions not satisfied then check for left and right subtrees if they are equla to subroot
     * Or condition at the end cause either left or right subtree is same as subRoot
     */
    public static boolean isSubtree(node root, node subRoot){
        if(root==null)
            return false;
        if(root.data==subRoot.data){
            if(isIdentical(root, subRoot))
                return true;
        }
        return isSubtree(root.left,subRoot) || isSubtree(root.right, subRoot);
    }

    // PATTERN 8: Complete-tree counting shortcut
    // leetcode 222. Count Complete Tree Nodes
    public int countNodes(node root) { // to use O(log N) soln
    // for complete binary tree , number of nodes 2*height-1 remember property
    // binary tree is guranteed to be complete
        if(root==null)
            return 0;
        int l=heightLeft(root);
        int r=heightRight(root);
        if(l==r) // the subtree is complete binary tree
            return (2<<l)-1;
        else
            return countNodes(root.left)+countNodes(root.right)+1;

    }

    public int heightLeft(node root)
    { // this can only be applied in case of complete binary tree
        // where this will guranteed to be go to leaf node
        int sex=0;
        while(root.left!=null)
        {
            sex++;
            root=root.left;
        }
        return sex;
    }

    public int heightRight(node root)
    {
        int sex=0;
        while(root.right!=null)
        {
            sex++;
            root=root.right;
        }
        return sex;
    }

    // PATTERN 9: Divide-and-conquer tree construction

    /**
     * Convert an ascending sorted integer array into a height-balanced binary search tree.
     * The tree must preserve the array's order according to the BST property.
     * A height-balanced tree has subtree heights differing by at most one at every node.
     */
    // leetcode 108  Convert Sorted Array to Binary Search Tree

    public node sortedArrayToBST(int[] nums) {
     node root=arrToBst(nums,0,nums.length-1);
        return root;
    }

    private node arrToBst(int nums[], int start, int end)
    {
        if(start<=end)
        {
            int mid=(start+end)/2;
            node node=new node(nums[mid]);
            node.left=arrToBst(nums,start,mid-1);
            node.right=arrToBst(nums,mid+1,end);
            return node;
        }
        return null;
    }

    /**
     * Reconstruct a binary tree from its preorder and inorder traversal arrays.
     * Assume all values are unique, so each value identifies one node's position.
     * Return the root of the reconstructed tree.
     */
    // Leetcode 105 Construct Binary Tree from Preorder and Inorder Traversal
    /*
Intuition:
- Preorder always gives the root first.
- Find the root in inorder to split left and right subtrees.
- Number of nodes on the left = inRoot - inStart.
- Recursively build left subtree first, then right subtree.
*/
    public node buildTree(int[] preorder, int[] inorder) {
        Map<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<inorder.length;i++)
        {
            map.put(inorder[i],i);
        }

        node root=buildtree(preorder,inorder,map,0,preorder.length-1,0,inorder.length-1);
        return root;
    }

    public node buildtree(int[] preorder, int[] inorder,Map<Integer,Integer> map,int pre_start,int pre_end,int in_start,int in_end)
    {
        if(pre_start>pre_end || in_start>in_end)
            return null;
        node root=new node(preorder[pre_start]);
        int in_root=map.get(root.data);
        int nums_left=in_root- in_start;// how many nodes in left subtree

        root.left=buildtree(preorder,inorder,map,pre_start+1,pre_start+nums_left,in_start,in_root-1);
        root.right=buildtree(preorder,inorder,map,pre_start+nums_left+1,pre_end,in_root+1,in_end);

        return root;
    }

    /**
     * Reconstruct a binary tree from its inorder and postorder traversal arrays.
     * Assume all values are unique, so each value identifies one node's position.
     * Return the root of the reconstructed tree.
     */
    /* Leetcode 106 Construct Binary Tree from Inorder and Postorder Traversal
Intuition:
- Postorder always gives the root last.
- Find the root in inorder to split left and right subtrees.
- Number of left subtree nodes = inRoot - inStart.
- Build left and right using the corresponding postorder ranges.
*/
    public node buildTree2(int[] inorder, int[] postorder) {
        Map<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<inorder.length;i++)
        {
            map.put(inorder[i],i);
        }

        node root=buildtreefrompostorder(inorder,postorder,map,0,postorder.length-1,0,inorder.length-1);
        return root;
    }

    private node buildtreefrompostorder(int[] inorder, int[] postorder, Map<Integer,Integer> map,int post_start, int post_end, int in_start, int in_end)
    {
        if(post_start>post_end || in_start>in_end)
            return null;

        node node= new node(postorder[post_end]);
        int in_root=map.get(node.data);
        int nums_left= in_root-in_start;

        node.left= buildtreefrompostorder(inorder,postorder,map,post_start,post_start+nums_left-1,in_start,in_root-1);
        node.right= buildtreefrompostorder(inorder,postorder,map,post_start+nums_left,post_end-1,in_root+1,in_end);

        return node;
    }

    // PATTERN 10: BFS serialization and deserialization

    /**
     * Design operations to serialize a binary tree into a string and deserialize it back.
     * Serialization must preserve the tree structure, including missing children.
     * Deserializing the produced string should reconstruct the original tree.
     */
    // Leetcode 297 Serialize and Deserialize Binary Tree
    public class Codec {

        // Encodes a tree to a single string.
        public String serialize(node root) { // BFS approach to serialize a tree
            if(root==null) return "null";

            StringBuilder sb=new StringBuilder();
            Queue<node> q=new LinkedList<>();
            q.offer(root);
            while(!q.isEmpty())
            {
                node node=q.poll();
                if(node==null)
                {
                    sb.append("null,");
                    continue;
                }
                q.offer(node.left); // here we just need to append and not check for not null
                q.offer(node.right);
                sb.append(node.data).append(",");
            }
            return sb.toString();
        }

        // Decodes your encoded data to tree.
        public node deserialize(String data) { // BFS Approach to deserialize a tree
            if(data.equals("null"))
                return null;

            String nodes[]=data.split(","); // split bases on ,
            node root=new node(Integer.parseInt(nodes[0])); // make root with first node
            Queue<node> q=new LinkedList<>();
            q.offer(root);
            int i=1;
            while(i<nodes.length && !q.isEmpty())
            {
                node node=q.poll();
                if(!nodes[i].equals("null"))
                {
                    node.left=new node(Integer.parseInt(nodes[i]));
                    q.offer(node.left);
                }
                i++;
                if(i<nodes.length && !nodes[i].equals("null"))
                {
                    node.right=new node(Integer.parseInt(nodes[i]));
                    q.offer(node.right);
                }
                i++;
            }
            return root;
        }
    }

    // PATTERN 11: Two-pass subtree-sum evaluation

    /* leetocode 1339 Maximum Product of Splitted Binary Tree
 * Maximum Product of Splitted Binary Tree - Intuition:
 * Cutting an edge separates the tree into a subtree and the remaining tree.
 * If a subtree has sum S, the other part has sum (totalSum - S).
 * Therefore, the product for that cut is S * (totalSum - S).
 * First find the total sum of the entire tree.
 * Then calculate every subtree's sum using DFS and evaluate its split product.
 * The key idea is: every node represents a possible subtree where we can make the cut.
 */

    long MOD = 1000000007L;

    long totalSum = 0;

    long maxi = 0;

    // First DFS: calculate total sum of the tree
    public long dfsTotal(node root) {
        if (root == null)
            return 0;
        return root.data + dfsTotal(root.left) + dfsTotal(root.right);
    }

    // Second DFS: calculate every subtree sum
    public long dfsMaxProduct(node root) {
        if (root == null)
            return 0;

        long leftSum = dfsMaxProduct(root.left);
        long rightSum = dfsMaxProduct(root.right);

        long subtreeSum = root.data + leftSum + rightSum;
        long otherSum = totalSum - subtreeSum;
        long product = subtreeSum * otherSum;

        maxi = Math.max(maxi, product);
        return subtreeSum;
    }

    /**
     * Remove one edge from a binary tree, splitting it into two subtrees.
     * Compute the product of the sums of those subtrees and return the maximum possible product.
     * Return the result modulo 1,000,000,007.
     */
    // leetocode 1339 Maximum Product of Splitted Binary Tree
    public int maxProduct(node root) {
        totalSum = dfsTotal(root);
        dfsMaxProduct(root);
        return (int)(maxi % MOD);
    }

    // PATTERN 12: Matching a linked list along a downward tree path

    // leetcode 1367. Linked List in Binary Tree
    /*
    Traverse the tree find the node where root.data==head.data once found traverse the tree to find all the remaining elements of the list
    NOTE : Important that if head is found at root then all other elements must be found adjacent to root/ must be child then grandchild etc
    Otherwise the list is not found even if it is present in the tree
    ex : tree is 4,null,1,null,null,null,2 and list is 4,2 then list is not found.
            4
            \
             1
             \
              2
    */
   /*
 * Linked List in Binary Tree - Intuition:
 * There are two separate tasks: FIND a starting tree node and MATCH the list from there.
 * Try every tree node as a possible starting point for the linked list.
 * Once a match starts, we must move only downward to the left or right child.
 * We cannot restart the list search somewhere else while matching a path.
 * If the current values match, move to head.next and one of the two children.
 * Think: "Find a starting point" first, then "follow one continuous downward path."
 */
    public boolean isSubPath(ListNode head, node root) {
        if(root==null)
            return false;

        if(matchList(head,root)) // if head is found at root then start the matching
            return true;

        return isSubPath(head,root.left) || isSubPath(head,root.right); // check both left amnd right subtrees
    }

    public boolean matchList(ListNode head, node root)
    {
        if(head==null)
            return true;
        if(root==null)
            return false;
        if(head.data!=root.data)
            return false; // impo: Only go to the next node if the values are sameand if they are different then list is not found here

        head=head.next;
        return matchList(head,root.left) || matchList(head,root.right);
    }

    // PATTERN 13: Greedy postorder state propagation

        /**
     * Place the fewest cameras needed to monitor every node in a binary tree.
     * A camera at a node monitors that node, its parent, and its immediate children.
     * Return the minimum number of cameras required.
     */
        /**
     leetcode 968. Binary Tree Cameras
     Greedy Soln
     Make decison for parent based on children
     1. if either child is not monitored parent needs a camera
     2. If one or more of the child nodes have camera so parent is monitored
     3. if both children are monitored then parent needs a camera
     */
    private int ans4=0;

    public int minCameraCover(node root) {
         return dfsCamera(root)==-1?ans4+1:ans4;
    }

     public int dfsCamera(node root)
     {
         if(root==null)
             return 0;
         // -1: NOT MONITORED
         //  0: MONITORED
         //  1: HAS CAMERA
         int left=dfsCamera(root.left);
         int right=dfsCamera(root.right);

         if(left==-1 || right==-1) // if either child is not monitored parent needs a camera
         {
             ans4++;
             return 1;
         }
         if(left==1 || right==1) // if either child has camera so parent is monitored
             return 0;

         return -1;

     }

    // PATTERN 14: Validate and aggregate BST subtrees

    /**
     * Find the maximum sum of all nodes in any subtree that is also a valid BST.
     * The chosen subtree must satisfy the BST ordering property at every node.
     * If every non-empty subtree has a negative sum, the empty subtree may be chosen with sum zero.
     */
    // leetcode 1373 Maximum Sum BST in Binary Tree
    // Recusrisve soln gives error and TLE due to overlapping subproblems
    int ans5=0;

    public int maxSumBST(node root) {
        ans5=0;
        helper(root);
        return ans5;
    }

    public void helper(node root)
    {
        if(root==null)
            return;
        if(validBST(root,Integer.MIN_VALUE,Integer.MAX_VALUE))
        {
            ans5=Math.max(ans5,sumBST(root));
        }
        helper(root.left);
        helper(root.right);
    }

    public boolean validBST(node root, int low,int high)
    {
        if(root==null)
            return true;
        if(root.data<=low || root.data>=high)
            return false;
        return validBST(root.left,low,root.data) && validBST(root.right,root.data,high);
    }

    public int sumBST(node root)
    {
        if(root==null)
            return 0;
        if(root.left == null && root.right== null)
            return root.data;
        int left=sumBST(root.left);
        int right=sumBST(root.right);

        return root.data+left+right;
    }

    // PATTERN 15: Local tree-property checks

    // children sum property
    // check if the children of a given node sum to the value of the node , true foe all nodes in a tree except leaf nodes
    boolean checkChildrenSum(node root) {
        if (root == null) {
            return true;
        }
        if (root.left == null && root.right == null) {
            return true;
        }

        int left = (root.left != null) ? root.left.data : 0;
        int right = (root.right != null) ? root.right.data : 0;

        if (root.data != left + right) {
            return false;
        }
        return checkChildrenSum(root.left) && checkChildrenSum(root.right);
    }

    // RUNNABLE EXAMPLE

    public static void main(String[] args) {
        // int nodes[]= {1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};
        BinTree tree=new BinTree();
        //node root=tree.maketreePre(nodes);
        //tree.PreOrder(root);
        System.out.println();
        //tree.PostOrder(root);
        System.out.println();
        //tree.InOrder(root);
        //System.out.println();
        //tree.levelOrder(root);
        System.out.println();
        //System.out.println(tree.heightOfTree(root));
        System.out.println();
        //System.out.println(tree.CountNodes(root));
        //System.out.println(tree.SumOfNodes(root));
        node r=new node(1);
        r.left=new node(2);
        r.right=new node(3);
        r.left.left=new node(4);
        r.left.right=new node(5);
        r.right.left=new node(6);
        r.right.right=new node(7);
        System.out.println(tree.diameterOfTree2(r).diameter);

        node subRoot=new node(2);
        subRoot.left=new node(4);
        subRoot.right=new node(5);
        System.out.println(tree.diameterOfTree2(subRoot).diameter);

        System.out.println(tree.isSubtree(r,subRoot));
    }
}
