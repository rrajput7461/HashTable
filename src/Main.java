public class Main {
    public static void main(String[] args) {
        MyBinaryTree bst = new MyBinaryTree();
        bst.add(56);
        bst.add(30);
        bst.add(70);
        System.out.print("Inorder Traversal: ");
        bst.printTree();
    }
}
