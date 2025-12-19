public class MyBinaryTree {
    private MyBinaryNode root;
    public void add(int key) {
        root = insertRecursively(root, key);
    }
    private MyBinaryNode insertRecursively(MyBinaryNode current, int key) {
        if (current == null)
            return new MyBinaryNode(key);
        if (key < current.key)
            current.left = insertRecursively(current.left, key);
        else if (key > current.key)
            current.right = insertRecursively(current.right, key);
        return current;
    }
    public boolean search(int key) {
        return searchRecursively(root, key);
    }
    private boolean searchRecursively(MyBinaryNode current, int key) {
        if (current == null)
            return false;
        if (current.key == key)
            return true;
        if (key < current.key)
            return searchRecursively(current.left, key);
        else
            return searchRecursively(current.right, key);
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
