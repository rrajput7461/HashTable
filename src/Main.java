public class Main {
    public static void main(String[] args) {
        MyBinaryTree bst = new MyBinaryTree();
        int[] nodes = {56, 30, 70, 22, 40, 60, 95, 11, 65, 3, 16, 63, 67};
        for (int n : nodes) {
            bst.add(n);
        }
        System.out.print("Inorder Traversal: ");
        bst.printInOrder();
        System.out.println("\nSearching for 63...");
        boolean found = bst.search(63);
        if (found)
            System.out.println("63 FOUND in the Binary Tree!");
        else
            System.out.println("63 NOT FOUND in the Binary Tree!");
    }
}
