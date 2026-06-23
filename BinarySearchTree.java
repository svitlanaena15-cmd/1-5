import java.util.Random;

public class BinarySearchTree {
    private TreeNode root;
    private Random rand = new Random();

    public void insert(Student student) {
        root = insertRec(root, student);
    }

    private TreeNode insertRec(TreeNode node, Student student) {
        if (node == null) return new TreeNode(student);

        if (student.getLastName().compareTo(node.student.getLastName()) < 0) {
            node.left = insertRec(node.left, student);
        } else if (student.getLastName().compareTo(node.student.getLastName()) > 0) {
            node.right = insertRec(node.right, student);
        }
        return node;
    }

    public void inorder() {
        System.out.println("\nВміст BST-дерева (Inorder):");
        inorderRec(root);
    }

    private void inorderRec(TreeNode node) {
        if (node != null) {
            inorderRec(node.left);
            System.out.println(node.student);
            inorderRec(node.right);
        }
    }

    //3авдання 1 рівня -послідовний пошук 
    public void countContractThirdYear() {
        System.out.println("\n=== Підрахунок студентів контрактної форми на 3 курсі ===");
        int count = countRec(root);
        System.out.println("Знайдено студентів: " + count);
    }

    private int countRec(TreeNode node) {
        if (node == null) return 0;
        int count = 0;
        if (node.student.getCourse() == 3 && node.student.getStudyForm().equalsIgnoreCase("контракт")) {
            System.out.println("   " + node.student);
            count = 1;
        }
        return count + countRec(node.left) + countRec(node.right);
    }
}