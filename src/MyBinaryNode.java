public class MyBinaryNode implements INode {
    int key;
    MyBinaryNode left;
    MyBinaryNode right;
    public MyBinaryNode(int key) {
        this.key = key;
        this.left = null;
        this.right = null;
    }
    public int getKey() {
        return key;
    }
    public void setKey(int key) {
        this.key = key;
    }
}
