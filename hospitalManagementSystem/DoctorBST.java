package hospitalManagementSystem;

public class DoctorBST {

    private static class Node {
        Doctor doctor;
        Node left, right;

        Node(Doctor d) { this.doctor = d; }
    }

    private Node root;

    // Insert doctor by ID
    public void insert(Doctor d) {
        root = insertRec(root, d);
    }

    private Node insertRec(Node root, Doctor d) {
        if (root == null) return new Node(d);

        if (d.getId() < root.doctor.getId())
            root.left = insertRec(root.left, d);
        else
            root.right = insertRec(root.right, d);

        return root;
    }

    // Search doctor by ID → O(log n)
    public Doctor search(int id) {
        return searchRec(root, id);
    }

    private Doctor searchRec(Node root, int id) {
        if (root == null) return null;
        if (root.doctor.getId() == id) return root.doctor;

        if (id < root.doctor.getId())
            return searchRec(root.left, id);

        return searchRec(root.right, id);
    }

    // Inorder traversal -sorted
    public void printInorder() {
        inorder(root);
    }

    private void inorder(Node root) {
        if (root != null) {
            inorder(root.left);
            System.out.println(root.doctor);
            inorder(root.right);
        }
    }
}
