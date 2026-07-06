public class PatientTree {

    private class Node {
        Patient patient;
        Node left, right;
        Node(Patient p) { this.patient = p; }
    }

    private Node root;

    public void insert(Patient p) {
        root = insertRec(root, p);
    }

    private Node insertRec(Node node, Patient p) {
        if (node == null) return new Node(p);
        if (p.getId() < node.patient.getId())
            node.left  = insertRec(node.left,  p);
        else if (p.getId() > node.patient.getId())
            node.right = insertRec(node.right, p);
        else
            System.out.println("Patient ID already exists in tree.");
        return node;
    }

    public Patient search(int id) {
        return searchRec(root, id);
    }

    private Patient searchRec(Node node, int id) {
        if (node == null) return null;
        if (id == node.patient.getId()) return node.patient;
        if (id < node.patient.getId())  return searchRec(node.left,  id);
        return searchRec(node.right, id);
    }

    public void inorder() {
        if (root == null) { System.out.println("Tree is empty."); return; }
        inorderRec(root);
    }

    private void inorderRec(Node node) {
        if (node == null) return;
        inorderRec(node.left);
        System.out.println("  " + node.patient);
        inorderRec(node.right);
    }

    public void preorder() {
        if (root == null) { System.out.println("Tree is empty."); return; }
        preorderRec(root);
    }

    private void preorderRec(Node node) {
        if (node == null) return;
        System.out.println("  " + node.patient);
        preorderRec(node.left);
        preorderRec(node.right);
    }

    public int count() {
        return countRec(root);
    }

    private int countRec(Node node) {
        if (node == null) return 0;
        return 1 + countRec(node.left) + countRec(node.right);
    }
}