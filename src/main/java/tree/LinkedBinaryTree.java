package tree;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class LinkedBinaryTree {
    private Node root;

    public Node getRoot() {
        return root;
    }

    public void insert(int data) {
        Node node = new Node(data);
        if (root == null) {
            root = node;
            return;
        }
        Queue<Node> queue = new ArrayDeque<>();
        queue.add(root);
        while (!queue.isEmpty()) {
            Node current = queue.remove();
            if (current.getLeft() == null) {
                current.setLeft(node);
                return;
            }
            queue.add(current.getLeft());
            if (current.getRight() == null) {
                current.setRight(node);
                return;
            }
            queue.add(current.getRight());
        }
    }

    public void printPreorder() {
        printPreorder(root);
        System.out.println();
    }

    private void printPreorder(Node current) {
        if (current == null) {
            return;
        }
        System.out.print(current.getData() + " ");
        printPreorder(current.getLeft());
        printPreorder(current.getRight());
    }

    public boolean searchPostorder(int data) {
        return searchPostorder(root, data);
    }

    private boolean searchPostorder(Node current, int data) {
        if (current == null) {
            return false;
        }
        boolean foundLeft = searchPostorder(current.getLeft(), data);
        boolean foundRight = searchPostorder(current.getRight(), data);
        return foundLeft || foundRight || current.getData() == data;
    }

    public int countLeftLeaves() {
        return countLeftLeaves(root);
    }

    private int countLeftLeaves(Node current) {
        if (current == null) {
            return 0;
        }
        int count = 0;
        if (current.getLeft() != null && isLeaf(current.getLeft())) {
            count++;
        }
        return count + countLeftLeaves(current.getLeft()) + countLeftLeaves(current.getRight());
    }

    public int subtreeSize(Node node) {
        if (node == null) {
            return 0;
        }
        return 1 + subtreeSize(node.getLeft()) + subtreeSize(node.getRight());
    }

    public List<Integer> getAncestors(int data) {
        List<Integer> path = new ArrayList<>();
        if (!findPath(root, data, path)) {
            return new ArrayList<>();
        }
        if (!path.isEmpty()) {
            path.remove(path.size() - 1);
        }
        return path;
    }

    public boolean isProperTree() {
        return isProperTree(root);
    }

    private boolean isProperTree(Node current) {
        if (current == null || isLeaf(current)) {
            return true;
        }
        if (current.getLeft() == null || current.getRight() == null) {
            return false;
        }
        return isProperTree(current.getLeft()) && isProperTree(current.getRight());
    }

    public boolean isSameStructure(LinkedBinaryTree other) {
        return other != null && isSameStructure(root, other.root);
    }

    private boolean isSameStructure(Node first, Node second) {
        if (first == null || second == null) {
            return first == second;
        }
        return isSameStructure(first.getLeft(), second.getLeft())
                && isSameStructure(first.getRight(), second.getRight());
    }

    public boolean prune(int data) {
        if (root == null) {
            return false;
        }
        if (root.getData() == data) {
            root = null;
            return true;
        }
        return prune(root, data);
    }

    private boolean prune(Node current, int data) {
        if (current.getLeft() != null) {
            if (current.getLeft().getData() == data) {
                current.setLeft(null);
                return true;
            }
            if (prune(current.getLeft(), data)) {
                return true;
            }
        }
        if (current.getRight() != null) {
            if (current.getRight().getData() == data) {
                current.setRight(null);
                return true;
            }
            return prune(current.getRight(), data);
        }
        return false;
    }

    public Node lowestCommonAncestor(int first, int second) {
        List<Node> firstPath = new ArrayList<>();
        List<Node> secondPath = new ArrayList<>();
        if (!findNodePath(root, first, firstPath) || !findNodePath(root, second, secondPath)) {
            return null;
        }
        Node ancestor = null;
        int i = 0;
        while (i < firstPath.size() && i < secondPath.size()
                && firstPath.get(i) == secondPath.get(i)) {
            ancestor = firstPath.get(i);
            i++;
        }
        return ancestor;
    }

    public void removeLeaves() {
        if (root != null) {
            if (isLeaf(root)) {
                root = null;
            } else {
                removeLeaves(root);
            }
        }
    }

    private void removeLeaves(Node current) {
        if (current.getLeft() != null) {
            if (isLeaf(current.getLeft())) {
                current.setLeft(null);
            } else {
                removeLeaves(current.getLeft());
            }
        }
        if (current.getRight() != null) {
            if (isLeaf(current.getRight())) {
                current.setRight(null);
            } else {
                removeLeaves(current.getRight());
            }
        }
    }

    public void mirror() {
        mirror(root);
    }

    private void mirror(Node current) {
        if (current == null) {
            return;
        }
        Node temp = current.getLeft();
        current.setLeft(current.getRight());
        current.setRight(temp);
        mirror(current.getLeft());
        mirror(current.getRight());
    }

    public String directions(int from, int to) {
        List<String> firstPath = new ArrayList<>();
        List<String> secondPath = new ArrayList<>();
        if (!findDirections(root, from, firstPath) || !findDirections(root, to, secondPath)) {
            return "";
        }
        int common = 0;
        while (common < firstPath.size() && common < secondPath.size()
                && firstPath.get(common).equals(secondPath.get(common))) {
            common++;
        }
        StringBuilder result = new StringBuilder();
        for (int i = common; i < firstPath.size(); i++) {
            result.append("U");
        }
        for (int i = common; i < secondPath.size(); i++) {
            result.append(secondPath.get(i));
        }
        return result.toString();
    }

    private boolean findDirections(Node current, int data, List<String> path) {
        if (current == null) {
            return false;
        }
        if (current.getData() == data) {
            return true;
        }
        path.add("L");
        if (findDirections(current.getLeft(), data, path)) {
            return true;
        }
        path.remove(path.size() - 1);
        path.add("R");
        if (findDirections(current.getRight(), data, path)) {
            return true;
        }
        path.remove(path.size() - 1);
        return false;
    }

    private boolean findPath(Node current, int data, List<Integer> path) {
        if (current == null) {
            return false;
        }
        path.add(current.getData());
        if (current.getData() == data
                || findPath(current.getLeft(), data, path)
                || findPath(current.getRight(), data, path)) {
            return true;
        }
        path.remove(path.size() - 1);
        return false;
    }

    private boolean findNodePath(Node current, int data, List<Node> path) {
        if (current == null) {
            return false;
        }
        path.add(current);
        if (current.getData() == data
                || findNodePath(current.getLeft(), data, path)
                || findNodePath(current.getRight(), data, path)) {
            return true;
        }
        path.remove(path.size() - 1);
        return false;
    }

    private boolean isLeaf(Node node) {
        return node.getLeft() == null && node.getRight() == null;
    }
}

