import java.util.*;

class Node {
    int id, height;
    Node left, right;

    Node(int id) {
        this.id = id;
        height = 1;
    }
}

public class ParkSmartAVL {

    Node root;

    int height(Node n) {
        return (n == null) ? 0 : n.height;
    }

    int getBalance(Node n) {
        return (n == null) ? 0 : height(n.left) - height(n.right);
    }

    Node rightRotate(Node y) {

        Node x = y.left;
        Node t2 = x.right;

        x.right = y;
        y.left = t2;

        y.height = Math.max(height(y.left), height(y.right)) + 1;
        x.height = Math.max(height(x.left), height(x.right)) + 1;

        return x;
    }

    Node leftRotate(Node x) {

        Node y = x.right;
        Node t2 = y.left;

        y.left = x;
        x.right = t2;

        x.height = Math.max(height(x.left), height(x.right)) + 1;
        y.height = Math.max(height(y.left), height(y.right)) + 1;

        return y;
    }

    Node insert(Node node, int id) {

        if (node == null) {
            System.out.println("Inserted Vehicle V" + id);
            return new Node(id);
        }

        if (id < node.id)
            node.left = insert(node.left, id);

        else if (id > node.id)
            node.right = insert(node.right, id);

        else
            return node;

        node.height =
                1 + Math.max(height(node.left),
                        height(node.right));

        int balance = getBalance(node);

        // LL
        if (balance > 1 && id < node.left.id) {

            System.out.println(
                    "LL Rotation Triggered at V"
                            + node.id);

            return rightRotate(node);
        }

        // RR
        if (balance < -1 && id > node.right.id) {

            System.out.println(
                    "RR Rotation Triggered at V"
                            + node.id);

            return leftRotate(node);
        }

        // LR
        if (balance > 1 && id > node.left.id) {

            System.out.println(
                    "LR Rotation Triggered at V"
                            + node.id);

            node.left = leftRotate(node.left);

            return rightRotate(node);
        }

        // RL
        if (balance < -1 && id < node.right.id) {

            System.out.println(
                    "RL Rotation Triggered at V"
                            + node.id);

            node.right = rightRotate(node.right);

            return leftRotate(node);
        }

        return node;
    }

    boolean search(Node root, int key) {

        if (root == null)
            return false;

        if (root.id == key)
            return true;

        if (key < root.id)
            return search(root.left, key);

        return search(root.right, key);
    }

    void inorder(Node root) {

        if (root != null) {

            inorder(root.left);

            System.out.print(root.id + " ");

            inorder(root.right);
        }
    }

    void preorder(Node root) {

        if (root != null) {

            System.out.print(root.id + " ");

            preorder(root.left);

            preorder(root.right);
        }
    }

    void postorder(Node root) {

        if (root != null) {

            postorder(root.left);

            postorder(root.right);

            System.out.print(root.id + " ");
        }
    }

    void printTree(Node root, String indent,
                   boolean last) {

        if (root != null) {

            System.out.print(indent);

            if (last) {

                System.out.print("R----");
                indent += "     ";

            } else {

                System.out.print("L----");
                indent += "|    ";
            }

            System.out.println(
                    "V" + root.id
                            + "(BF="
                            + getBalance(root)
                            + ")");

            printTree(root.left,
                    indent,
                    false);

            printTree(root.right,
                    indent,
                    true);
        }
    }

    public static void main(String[] args) {

        ParkSmartAVL avl =
                new ParkSmartAVL();

        int vehicles[] =
                {105,120,110,130,140,115,100,125};

        System.out.println(
                "====================================");

        System.out.println(
                "PARKSMART AVL VEHICLE MANAGEMENT");

        System.out.println(
                "====================================");

        System.out.println(
                "\nVehicle Arrival Sequence:");

        for (int v : vehicles) {

            System.out.println(
                    "\nInserting Vehicle V" + v);

            avl.root =
                    avl.insert(avl.root, v);
        }

        System.out.println(
                "\n====================================");

        System.out.println(
                "FINAL AVL TREE");

        System.out.println(
                "====================================");

        avl.printTree(avl.root,
                "",
                true);

        System.out.println(
                "\n====================================");

        System.out.println(
                "SEARCH OPERATION");

        System.out.println(
                "====================================");

        int searchId = 115;

        System.out.println(
                "\nSearching Vehicle V"
                        + searchId);

        if (avl.search(
                avl.root,
                searchId))

            System.out.println(
                    "Vehicle Found");

        else

            System.out.println(
                    "Vehicle Not Found");

        System.out.println(
                "\n====================================");

        System.out.println(
                "INORDER REPORT");

        System.out.println(
                "====================================");

        avl.inorder(avl.root);

        System.out.println();

        System.out.println(
                "\nPREORDER REPORT");

        avl.preorder(avl.root);

        System.out.println();

        System.out.println(
                "\nPOSTORDER REPORT");

        avl.postorder(avl.root);

        System.out.println();

        System.out.println(
                "\n====================================");

        System.out.println(
                "TIME COMPLEXITY");

        System.out.println(
                "====================================");

        System.out.println(
                "Insert : O(log n)");

        System.out.println(
                "Search : O(log n)");

        System.out.println(
                "Delete : O(log n)");
    }
}