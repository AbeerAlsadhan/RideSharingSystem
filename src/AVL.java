
// AVL node: same as a BST node + the height of its subtree (a leaf has height 1).
class AVLNode<K extends Comparable<K>, T> {
    public K key;
    public T data;
    public int height;
    public AVLNode<K, T> left, right;

    public AVLNode(K key, T data) {
        this.key = key;
        this.data = data;
        height = 1;
        left = right = null;
    }
}

// Self-balancing BST. For every node, the heights of the left and right subtrees
// differ by at most 1, so the height stays O(log n) even if keys are inserted in order.
// It implements IBST, so it can replace BST in any index.
public class AVL<K extends Comparable<K>, T> implements IBST<K, T> {
    private AVLNode<K, T> root, current;
    private int size;

    public AVL() {
        root = current = null;
        size = 0;
    }

    // O(1)
    @Override
    public boolean empty() {
        return root == null;
    }

    // O(1)
    @Override
    public int size() {
        return size;
    }

    // O(1)
    @Override
    public T retrieve() {
        return current.data;
    }

    // O(log n): normal BST search, left if smaller, right if larger.
    @Override
    public boolean findKey(K key) {
        AVLNode<K, T> p = root;
        while (p != null) {
            int res = key.compareTo(p.key);
            if (res == 0) {
                current = p;
                return true;
            }
            p = (res < 0) ? p.left : p.right;
        }
        return false;
    }

    // O(log n): same path as findKey, one comparison per node.
    @Override
    public int nbKeyComp(K key) {
        int nb = 0;
        AVLNode<K, T> p = root;
        while (p != null) {
            nb++;
            int res = key.compareTo(p.key);
            if (res == 0)
                break;
            p = (res < 0) ? p.left : p.right;
        }
        return nb;
    }

    // ================= INSERT  O(log n) =================
    // Insert like a BST, then rebalance the nodes on the way back up.
    @Override
    public boolean insert(K key, T data) {
        if (findKey(key))
            return false; // key exists
        root = insertAVL(root, key, data);
        size++;
        findKey(key); // current becomes the new node
        return true;
    }

    // Returns the new root of the subtree, since a rotation may change it.
    private AVLNode<K, T> insertAVL(AVLNode<K, T> node, K key, T data) {
        if (node == null)
            return new AVLNode<K, T>(key, data);
        if (key.compareTo(node.key) < 0)
            node.left = insertAVL(node.left, key, data);
        else
            node.right = insertAVL(node.right, key, data);
        return rebalance(node);
    }

    // ================= REMOVE  O(log n) =================
    // Remove like a BST, then rebalance the nodes on the way back up.
    @Override
    public boolean removeKey(K key) {
        if (!findKey(key))
            return false;
        root = removeAVL(root, key);
        current = root;
        size--;
        return true;
    }

    private AVLNode<K, T> removeAVL(AVLNode<K, T> node, K key) {
        int res = key.compareTo(node.key);
        if (res < 0) {
            node.left = removeAVL(node.left, key);
        } else if (res > 0) {
            node.right = removeAVL(node.right, key);
        } else {
            // zero or one child: replace the node by its child
            if (node.left == null)
                return node.right;
            if (node.right == null)
                return node.left;
            // two children: copy the min of the right subtree, then remove it
            AVLNode<K, T> min = node.right;
            while (min.left != null)
                min = min.left;
            node.key = min.key;
            node.data = min.data;
            node.right = removeAVL(node.right, min.key);
        }
        return rebalance(node);
    }

    // ================= ROTATIONS =================
    // A rotation is O(1) and keeps the BST order.

    // LL case: right rotation
    //        y            x
    //       / \          / \
    //      x   C  -->   A   y
    //     / \              / \
    //    A   B            B   C
    private AVLNode<K, T> rotateRight(AVLNode<K, T> y) {
        AVLNode<K, T> x = y.left;
        y.left = x.right;
        x.right = y;
        updateHeight(y);
        updateHeight(x);
        return x;
    }

    // RR case: left rotation (mirror of rotateRight)
    private AVLNode<K, T> rotateLeft(AVLNode<K, T> y) {
        AVLNode<K, T> x = y.right;
        y.right = x.left;
        x.left = y;
        updateHeight(y);
        updateHeight(x);
        return x;
    }

    // LR case: left rotation on the left child (makes it LL), then right rotation
    private AVLNode<K, T> rotateLeftRight(AVLNode<K, T> node) {
        node.left = rotateLeft(node.left);
        return rotateRight(node);
    }

    // RL case: right rotation on the right child (makes it RR), then left rotation
    private AVLNode<K, T> rotateRightLeft(AVLNode<K, T> node) {
        node.right = rotateRight(node.right);
        return rotateLeft(node);
    }

    // ================= HEIGHT + BALANCE FACTOR =================
    private int height(AVLNode<K, T> node) {
        return node == null ? 0 : node.height;
    }

    private void updateHeight(AVLNode<K, T> node) {
        int l = height(node.left);
        int r = height(node.right);
        node.height = 1 + (l > r ? l : r);
    }

    // height(right) - height(left): -1, 0 or 1 means balanced
    private int balanceFactor(AVLNode<K, T> node) {
        return height(node.right) - height(node.left);
    }

    // Updates the height and fixes the node if it is unbalanced (bf = 2 or -2).
    private AVLNode<K, T> rebalance(AVLNode<K, T> node) {
        updateHeight(node);
        int bf = balanceFactor(node);
        if (bf > 1) { // right heavy
            if (balanceFactor(node.right) >= 0)
                return rotateLeft(node);      // RR
            return rotateRightLeft(node);     // RL
        }
        if (bf < -1) { // left heavy
            if (balanceFactor(node.left) <= 0)
                return rotateRight(node);     // LL
            return rotateLeftRight(node);     // LR
        }
        return node;
    }

    // O(1): the height is stored in the root
    @Override
    public int height() {
        return height(root);
    }

    // ================= IN ORDER  O(n) =================
    @Override
    public LinkedList<T> inOrder() {
        LinkedList<T> result = new LinkedList<T>();
        inOrder(root, result);
        return result;
    }

    private void inOrder(AVLNode<K, T> p, LinkedList<T> result) {
        if (p == null)
            return;
        inOrder(p.left, result);
        result.insert(p.data);
        inOrder(p.right, result);
    }

    // ================= RANGE SEARCH  O(log n + k) =================
    // Skips subtrees that are fully outside [low, high].
    @Override
    public LinkedList<T> rangeSearch(K low, K high) {
        LinkedList<T> result = new LinkedList<T>();
        rangeSearch(root, low, high, result);
        return result;
    }

    private void rangeSearch(AVLNode<K, T> p, K low, K high, LinkedList<T> result) {
        if (p == null)
            return;
        if (p.key.compareTo(low) < 0) {
            rangeSearch(p.right, low, high, result);
        } else if (p.key.compareTo(high) > 0) {
            rangeSearch(p.left, low, high, result);
        } else {
            rangeSearch(p.left, low, high, result);
            result.insert(p.data);
            rangeSearch(p.right, low, high, result);
        }
    }
}