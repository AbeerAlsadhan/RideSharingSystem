/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

public class BST<K extends Comparable<K>, T> implements IBST<K,T> {

    private BSTNode<K,T> root, current;
    private int size;

    public BST() {
        root = current = null;
        size = 0;
    }

    public boolean empty() {
        return root == null;
    }

    public int size() {
        return size;
    }

    public T retrieve() {
        return current.data;
    }

    public boolean findKey(K key) {
        BSTNode<K,T> p = root;

        while (p != null) {
            int res = key.compareTo(p.key);

            if (res == 0) {
                current = p;
                return true;
            }
            else if (res < 0) {
                p = p.left;
            }
            else {
                p = p.right;
            }
        }
        return false;
    }


    public boolean insert(K key, T val) {

        if (root == null) {
            current = root = new BSTNode<K,T>(key, val);
            size++;
            return true;
        }

        BSTNode<K,T> p = root;
        BSTNode<K,T> q = null;

        while (p != null) {
            int res = key.compareTo(p.key);

            if (res == 0) {
                break;
            }
            else {
                q = p;
                if (res < 0) {
                    p = p.left;
                }
                else {
                    p = p.right;
                }
            }
        }

        if (p != null) {
            return false;
        }

        BSTNode<K,T> temp = new BSTNode<K,T>(key, val);

        if (key.compareTo(q.key) < 0) {
            q.left = temp;
        }
        else {
            q.right = temp;
        }

        current = temp;
        size++;
        return true;
    }


    public boolean removeKey(K key) {

        K k1 = key;
        BSTNode<K,T> p = root;
        BSTNode<K,T> q = null; // Parent of p

        while (p != null) {
            int res = k1.compareTo(p.key);

            if (res < 0) {
                q = p;
                p = p.left;
            }
            else if (res > 0) {
                q = p;
                p = p.right;
            }
            else { // Found the key

                // Check the three cases
                if (p.left != null && p.right != null) {

                    // Search for the min in the right subtree
                    BSTNode<K,T> min = p.right;
                    q = p;

                    while (min.left != null) {
                        q = min;
                        min = min.left;
                    }

                    p.key = min.key;
                    p.data = min.data;
                    k1 = min.key;
                    p = min;

                    // Now fall back to either case 1 or 2
                }

                // The subtree rooted at p will change here
                if (p.left != null) { // One child
                    p = p.left;
                }
                else { // One or no children
                    p = p.right;
                }

                if (q == null) { // No parent for p
                    root = p;
                }
                else {
                    if (k1.compareTo(q.key) < 0) {
                        q.left = p;
                    }
                    else {
                        q.right = p;
                    }
                }

                current = root;
                size--;
                return true;
            }
        }

        return false; // Not found
    }


    public LinkedList<T> inOrder() {
        LinkedList<T> result = new LinkedList<T>();
        inOrder(root, result);
        return result;
    }

    private void inOrder(BSTNode<K,T> p, LinkedList<T> result) {
        if (p == null) {
            return;
        }

        inOrder(p.left, result);
        result.insert(p.data);
        inOrder(p.right, result);
    }


    public LinkedList<T> rangeSearch(K low, K high) {
        LinkedList<T> result = new LinkedList<T>();
        rangeSearch(low, high, root, result);
        return result;
    }

    private void rangeSearch(K k1, K k2, BSTNode<K,T> t, LinkedList<T> result) {
        if (t == null) {
            return;
        }

        if (t.key.compareTo(k1) < 0) {
            rangeSearch(k1, k2, t.right, result);
        }
        else if (t.key.compareTo(k2) > 0) {
            rangeSearch(k1, k2, t.left, result);
        }
        else {
            rangeSearch(k1, k2, t.left, result);
            result.insert(t.data);
            rangeSearch(k1, k2, t.right, result);
        }
    }


    public int height() {
        return height(root);
    }

    private int height(BSTNode<K,T> node) {
        if (node == null) {
            return 0;
        }

        int l = height(node.left);
        int r = height(node.right);

        if (l > r) {
            return 1 + l;
        }
        else {
            return 1 + r;
        }
    }


    public int nbKeyComp(K key) {
        int nb = 0;
        BSTNode<K,T> p = root;

        while (p != null) {
            nb++;

            if (key.compareTo(p.key) == 0)
                return nb;

            if (key.compareTo(p.key) < 0)
                p = p.left;
            else
                p = p.right;
        }
        return nb;
    }
}
