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
    public void printTree() {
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
