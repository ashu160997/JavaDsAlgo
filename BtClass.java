import java.util.*;

public class BtClass {

    public static class Node {
        int data;
        Node left;
        Node right;

        Node(int d) {
            this.data = d;
            left = null;
            right = null;
        }

    }

    public static class treeInfo {
        int d;
        int h;

        treeInfo(int d, int h) {
            this.d = d;
            this.h = h;
        }
    }

    public static class BinaryTree {
        static int index = -1;

        public static Node buildTree(int arr[]) {
            index++;
            if (arr[index] == -1) {
                return null;
            }
            Node newNode = new Node(arr[index]);
            newNode.left = buildTree(arr);
            newNode.right = buildTree(arr);

            return newNode;

        }

        // preorder traversal of tree

        public static void preOrder(Node root) {
            if (root == null)
                return;

            System.out.println(root.data + " ");
            preOrder(root.left);
            preOrder(root.right);
        }

        // Inorder traversal of tree

        public static void inOrder(Node root) {
            if (root == null)
                return;
            inOrder(root.left);
            System.out.println(root.data + " ");
            inOrder(root.right);
        }

        // post order traversal of tree

        public static void postOrder(Node root) {
            if (root == null)
                return;
            postOrder(root.left);
            postOrder(root.right);
            System.out.println(root.data + " ");
        }

        // level order traversal using queue

        public static void levelOrder(Node node) {
            if (node == null) {
                return;
            }
            Queue<Node> q = new LinkedList<>();
            q.add(node);

            while (q.isEmpty() == false) {
                Node curr = q.remove();
                System.out.println(curr.data + " ");
                if (curr.left != null) {
                    q.add(curr.left);
                }
                if (curr.right != null) {
                    q.add(curr.right);
                }
            }
        }

        // Total number of nodes in a tree

        public static int countNode(Node root) {
            if (root == null) {
                return 0;
            }
            int left = countNode(root.left);
            int right = countNode(root.right);

            return left + right + 1;
        }

        // calculating the sum of all nodes of a tree

        public static int sumOfNodes(Node node) {
            if (node == null) {
                return 0;
            }
            int left = sumOfNodes(node.left);
            int right = sumOfNodes(node.right);

            return left + right + node.data;
        }

        // calculating the height of tree.

        public static int height(Node node) {
            if (node == null) {
                return 0;
            }

            int left = height(node.left);
            int right = height(node.right);

            return Math.max(left, right) + 1;
        }

        // diamter of tree O(n**2)

        public static int diam1(Node node) {
            // base case
            if (node == null) {
                return 0;
            }

            // calculating the diamter of left subtree
            int left = diam1(node.left);
            // calculating the diameter of right subtree
            int right = diam1(node.right);

            int h = height(node.left) + height(node.right) + 1;

            return Math.max(left, Math.max(right, h));

        }

        // diameter of tree O(n)

        public static treeInfo diam2(Node node) {
            if (node == null) {
                treeInfo t = new treeInfo(0, 0);
                return t;
            }

            treeInfo left = diam2(node.left);
            treeInfo right = diam2(node.right);

            int myheight = Math.max(left.h, right.h) + 1;

            int l = left.d;
            int r = right.d;
            int dia = left.h + right.h + 1;

            return new treeInfo(Math.max(l, Math.max(r, dia)), myheight);
        }

        public static boolean isSameTree(Node root, Node subroot) {
            if (root == null && subroot == null) {
                return true;
            }
            if (root == null || subroot == null) {
                return false;
            }

            if (root.data == subroot.data) {
                return isSameTree(root.left, subroot.left) && isSameTree(root.right, subroot.right);
            }

            return false;

        }

        // isSubtree

        public static boolean isSubTree(Node root, Node subroot) {
            if (subroot == null) {
                return true;
            }
            if (root == null) {
                return false;
            }

            if (root.data == subroot.data) {
                return isSameTree(root, subroot);
            }

            return isSubTree(root.left, subroot) || isSubTree(root.right, subroot);

        }

    }

    public static class Bst {
        static Node head = null;

        public static void add_element(int n) {

            System.out.println("adding new element in tree----> " + n);

            if (head == null) {
                System.out.println("head is null and adding ---> " + n + " as head");
                head = new Node(n);
                return;
            }
            Node node = head;

            System.out.println("data of head ----> " + node.data);

            while (node != null) {
                if (node.data > n) {
                    System.out.println("going in left node");
                    if (node.left == null) {
                        System.out.println("adding---> " + n + " Binary search tree");
                        node.left = new Node(n);
                        return;
                    }
                    node = node.left;
                } else {
                    System.out.println("going in right node");
                    if (node.right == null) {
                        System.out.println("adding---> " + n + " Binary search tree");
                        node.right = new Node(n);
                        return;
                    }
                    node = node.right;
                }
            }
        }

        // inOrder traversal of binary search tree

        public static void levelOrder() {
            System.out.println("..........level order traversal of tree.............");
            Node node = head;
            if (node == null) {
                System.out.println("tree is empty");
                return;
            }
            Queue<Node> q = new LinkedList<>();
            q.add(node);
            while (q.isEmpty() == false) {
                Node newNode = q.remove();
                System.out.println(newNode.data);
                if (newNode.left != null) {
                    q.add(newNode.left);
                }
                if (newNode.right != null) {
                    q.add(newNode.right);
                }

            }

        }

        // seraching in binary search tree

        public static boolean search(Node node, int n) {
            if (node == null) {
                return false;
            }

            if (node.data > n) {
                return search(node.left, n);
            } else if (node.data < n) {
                return search(node.right, n);
            } else {
                return true;
            }

        }

        // deleting a node from binary search tree
        public static Node delete(Node node, int n) {
            if (node == null) {
                return null;
            }
            if (node.data > n) {
                node.left = delete(node.left, n);
            } else if (node.data < n) {
                node.right = delete(node.right, n);
            } else {
                // node.data==n
                // case 1:No child present
                if (node.left == null && node.right == null) {
                    return null;
                }
                if (node.left == null) {
                    return node.right;
                }
                if (node.right == null) {
                    return node.left;
                }
                Node IS = InOrderSuccessor(node.right);
                node.data = IS.data;
                node.right = delete(node.right, IS.data);
            }
            return node;
        }

        public static Node InOrderSuccessor(Node node) {
            if (node == null) {
                return null;
            }
            while (node.left != null) {
                node = node.left;
            }
            return node;

        }

        // print in range function

        public static void print_range(Node node, int x, int y) {
            if (node == null) {
                return;
            }

            if (node.data >= x && node.data <= y) {
                print_range(node.left, x, y);
                System.out.println(node.data + " ");
                print_range(node.right, x, y);
            }

            if (node.data > y) {
                print_range(node.left, x, y);
            } else {
                print_range(node.right, x, y);
            }

        }

    }

    public static void main(String args[]) {

        // binary tree

        int arr[] = { 1, 2, 4, -1, -1, 5, -1, -1, 3, -1, 6, -1, -1 };

        BinaryTree b = new BinaryTree();

        Node x = b.buildTree(arr);

        b.levelOrder(x);

        System.out.println("total number of nodes in tree are --> " + b.countNode(x));

        System.out.println("total sum of nodes in tree are --> " + b.sumOfNodes(x));

        System.out.println("height tree are --> " + b.height(x));

        System.out.println("diameter of tree is --> " + b.diam2(x).d);

        // binary search tree

        System.out.println("///////////////////////////////////////////");
        System.out.println("........Binary search tree code............");

        Bst b1 = new Bst();
        b1.add_element(5);
        b1.add_element(1);
        b1.add_element(3);
        b1.add_element(4);
        b1.add_element(2);
        b1.add_element(7);
        b1.levelOrder();

        System.out.println("......searching in BST");
        boolean l = b1.search(b1.head, 2);
        if (l == true) {
            System.out.println("element is found in bst");
        } else {
            System.out.println("element is not found in bst");
        }

        System.out.println("......deleting element in BST");
        b1.delete(b1.head, 5);

        b1.levelOrder();

        System.out.println("......printing in range in BST");

        b1.print_range(b1.head, 2, 5);

    }

}
