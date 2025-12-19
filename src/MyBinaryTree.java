public class MyBinaryTree {
    private MyBinaryNode root;
    public void add(int key) {
        root = insertRecursively(root, key);
    }
    private MyBinaryNode insertRecursively(MyBinaryNode current, int key) {
        if (current == null) {
            return new MyBinaryNode(key);
        }
        if (key < current.key) {
            current.left = insertRecursively(current.left, key);
        } else if (key > current.key) {
            current.right = insertRecursively(current.right, key);
        }
        return current;
    }
    public int size() {
        return countNodes(root);
    }
    private int countNodes(MyBinaryNode node) {
        if (node == null)
            return 0;

        return 1 + countNodes(node.left) + countNodes(node.right);
    }
    public void printInOrder() {
        inorder(root);
        System.out.println();
    }
    private void inorder(MyBinaryNode node) {
        if (node != null) {
            inorder(node.left);
            System.out.print(node.key + " ");
            inorder(node.right);
        }
    }
}
