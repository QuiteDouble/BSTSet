import java.util.ArrayList;
import java.util.Iterator;

public class BSTSet<Element extends Comparable<Element>> implements Set<Element> {

    private class Node {
        Element key;
        Node left = null;
        Node right = null;

        Node(Element e) {
            this.key = e;
        }

    }

    private Node root = null;
    private int numItems = 0;

    //add item to subtree rooted at Node n.
    private Node add(Node n, Element item) {
        if (n == null) {
            this.numItems += 1;
            return new Node(item);
        }

        int c = item.compareTo(n.key);
        if (c < 0) {
            n.left = add(n.left, item);
        } else if (c > 0) {
            n.right = add(n.right, item);
        } 
        return n;
    }
    @Override
    public void add(Element item) {
        root = add(this.root, item);
    }

    @Override
    public boolean contains(Element item) {
        Node n = root;
        while(n != null) {
            int c = item.compareTo(n.key);
            if (c < 0) {
                n = n.left;
            } else if (c > 0) {
                n = n.right;
            } else {
                return true;
            }
        }
        return false;
    }

    @Override
    public int size() {
        return this.numItems;
    }

    @Override
    public boolean isEmpty() {
        return this.numItems == 0;
    }

    private void inOrder (Node n, ArrayList<Element> a) {
        if (n == null) {
            return;
        }

        inOrder(n.left, a);
        a.add(n.key);
        inOrder(n.right, a);
    }
    @Override
    public Iterator<Element> iterator() {
       ArrayList<Element> a = new ArrayList<Element>(this.numItems);
        inOrder(this.root, a);
        return a.iterator();
    }
    
}
