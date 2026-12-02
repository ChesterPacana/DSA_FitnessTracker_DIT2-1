public class BinarySearchTree<T> {

    private class Node {
        int key;
        T value;
        Node left;
        Node right;

        Node(int key, T value) {
            this.key = key;
            this.value = value;
        }
    }

    private Node root;
    private int size = 0;
    private int steps = 0;

    public void insert(int key, T value) {
        Node newNode = new Node(key, value);

        if (root == null) {
            root = newNode;
            size++;
            return;
        }

        Node current = root;
        while (true) {
            if (key == current.key) {
                current.value = value;
                return;
            } else if (key < current.key) {
                if (current.left == null) {
                    current.left = newNode;
                    size++;
                    return;
                }
                current = current.left;
            } else {
                if (current.right == null) {
                    current.right = newNode;
                    size++;
                    return;
                }
                current = current.right;
            }
        }
    }

    public T search(int key) {
        steps = 0;
        Node current = root;

        while (current != null) {
            steps++;
            if (key == current.key) {
                return current.value;
            } else if (key < current.key) {
                current = current.left;
            } else {
                current = current.right;
            }
        }
        return null;
    }

    public int getSteps() { return steps; }
    public int size()     { return size; }
}
