package hospitalManagementSystem;

public class PatientList {

    private static class Node {
        Patient patient;
        Node next;

        Node(Patient p) { this.patient = p; }
    }

    private Node head;

    // Insert at END → O(n)
    public void add(Patient p) {
        Node newNode = new Node(p);
        if (head == null) {
            head = newNode;
            return;
        }
        Node temp = head;
        while (temp.next != null) temp = temp.next;
        temp.next = newNode;
    }

    // Search by ID → O(n)
    public Patient find(int id) {
        Node temp = head;
        while (temp != null) {
            if (temp.patient.getId() == id) return temp.patient;
            temp = temp.next;
        }
        return null;
    }

    // Delete node → O(n)
    public boolean delete(int id) {
        if (head == null) return false;

        if (head.patient.getId() == id) {
            head = head.next;
            return true;
        }

        Node temp = head;
        while (temp.next != null) {
            if (temp.next.patient.getId() == id) {
                temp.next = temp.next.next;
                return true;
            }
            temp = temp.next;
        }
        return false;
    }

    // Print all → O(n)
    public void print() {
        if (head == null) {
            System.out.println("No patients available.");
            return;
        }
        Node temp = head;
        while (temp != null) {
            System.out.println(temp.patient);
            temp = temp.next;
        }
    }
}
