public class HashTable<K, V> {
    static class Node<K, V> {
        K key;
        V value;
        Node<K, V> next;
        Node(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }
    static class LinkedList<K, V> {
        Node<K, V> head;
        public Node<K, V> find(K key) {
            Node<K, V> temp = head;
            while (temp != null) {
                if (temp.key.equals(key))
                    return temp;
                temp = temp.next;
            }
            return null;
        }
        public void add(K key, V value) {
            Node<K, V> newNode = new Node<>(key, value);
            if (head == null) {
                head = newNode;
            } else {
                Node<K, V> temp = head;
                while (temp.next != null) {
                    temp = temp.next;
                }
                temp.next = newNode;
            }
        }
    }
    private final LinkedList<K, V>[] buckets;
    @SuppressWarnings("unchecked")
    public HashTable(int size) {
        buckets = new LinkedList[size];
    }
    private int getBucketIndex(K key) {
        return Math.abs(key.hashCode() % buckets.length);
    }
    public void put(K key, V value) {
        int index = getBucketIndex(key);

        if (buckets[index] == null) {
            buckets[index] = new LinkedList<>();
        }
        Node<K, V> existingNode = buckets[index].find(key);
        if (existingNode == null) {
            buckets[index].add(key, value);
        } else {
            existingNode.value = value;   // update frequency
        }
    }
    public V get(K key) {
        int index = getBucketIndex(key);
        if (buckets[index] == null)
            return null;
        Node<K, V> node = buckets[index].find(key);
        return node == null ? null : node.value;
    }
}
