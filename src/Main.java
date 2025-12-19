public class Main {
    public static void main(String[] args) {
        MyBinaryTree bst = new MyBinaryTree();
        int[] nodes = {56, 30, 70, 22, 40, 60, 95, 11, 65, 3, 16, 63, 67};
        System.out.println("Inserting nodes...");
        for (int value : nodes) {
            bst.add(value);
        }
        System.out.print("\nInorder Traversal of BST: ");
        bst.printInOrder();
        int totalNodes = bst.size();
        System.out.println("\nTotal nodes in BST = " + totalNodes);
        if (totalNodes == nodes.length) {
            System.out.println("All nodes added successfully!");
        } else {
            System.out.println("Some nodes were NOT added!");
        }
    }
}
