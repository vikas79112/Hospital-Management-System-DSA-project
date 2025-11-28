package hospitalManagementSystem;

import java.util.PriorityQueue;

public class AppointmentMinHeap {

    private PriorityQueue<Appointment> heap = new PriorityQueue<>();

    public void add(Appointment appointment) {
        heap.add(appointment);
    }

    public void printAll() {
        if (heap.isEmpty()) {
            System.out.println("No appointments.");
            return;
        }

        for (Appointment a : heap) {
            System.out.println(a);
        }
    }

    public Appointment getNextAppointment() {
        return heap.peek();
    }
}
