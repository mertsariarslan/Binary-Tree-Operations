package tree;

public class BinaryTreeMain {
    public static void main(String[] args) {
        LinkedBinaryTree tree = new LinkedBinaryTree();
        tree.insert(1);
        tree.insert(2);
        tree.insert(3);
        tree.insert(4);
        tree.insert(5);
        tree.insert(6);
        tree.insert(7);

        System.out.print("Preorder: ");
        tree.printPreorder();
        System.out.println("Search 5: " + tree.searchPostorder(5));
        System.out.println("Left leaves: " + tree.countLeftLeaves());
        System.out.println("Tree size: " + tree.subtreeSize(tree.getRoot()));
        System.out.println("Ancestors of 5: " + tree.getAncestors(5));
        System.out.println("Proper tree: " + tree.isProperTree());
        System.out.println("Directions from 4 to 7: " + tree.directions(4, 7));

        Node ancestor = tree.lowestCommonAncestor(4, 5);
        System.out.println("Lowest common ancestor of 4 and 5: "
                + (ancestor == null ? "Not found" : ancestor.getData()));

        LinkedBinaryTree sameShape = new LinkedBinaryTree();
        sameShape.insert(10);
        sameShape.insert(20);
        sameShape.insert(30);
        sameShape.insert(40);
        sameShape.insert(50);
        sameShape.insert(60);
        sameShape.insert(70);
        System.out.println("Same structure: " + tree.isSameStructure(sameShape));

        tree.mirror();
        System.out.print("Mirrored preorder: ");
        tree.printPreorder();
        tree.prune(3);
        System.out.print("After pruning node 3: ");
        tree.printPreorder();
        tree.removeLeaves();
        System.out.print("After removing leaves: ");
        tree.printPreorder();
    }
}

