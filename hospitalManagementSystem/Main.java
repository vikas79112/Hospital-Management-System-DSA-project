package hospitalManagementSystem;

import java.util.Scanner;

public class Main {

    private static PatientList patients = new PatientList();
    private static DoctorBST doctors = new DoctorBST();
    private static AppointmentMinHeap appointments = new AppointmentMinHeap();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n==== HOSPITAL DSA MANAGEMENT SYSTEM ====");
            System.out.println("1. Add Patient");
            System.out.println("2. Add Doctor");
            System.out.println("3. Schedule Appointment");
            System.out.println("4. View Patients (LinkedList)");
            System.out.println("5. View Doctors (BST Inorder Sorted)");
            System.out.println("6. View Appointments (Min-Heap)");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1 : addPatient(sc);
                case 2 : addDoctor(sc);
                case 3 : schedule(sc);
                case 4 : patients.print();
                case 5 : doctors.printInorder();
                case 6 : appointments.printAll();
                case 0 : System.out.println("Exiting...");
                default : System.out.println("Invalid choice!");
            }

        } while (choice != 0);
    }

    private static void addPatient(Scanner sc) {
        System.out.print("Name: ");
        String name = sc.next();
        System.out.print("Gender: ");
        String gender = sc.next();
        System.out.print("Age: ");
        int age = sc.nextInt();

        patients.add(new Patient(name, gender, age));
        System.out.println("Patient added!");
    }

    private static void addDoctor(Scanner sc) {
        System.out.print("Name: ");
        String name = sc.next();
        System.out.print("Speciality: ");
        String sp = sc.next();

        Doctor d = new Doctor(name, sp);
        doctors.insert(d);

        System.out.println("Doctor added (stored in BST)!");
    }

    private static void schedule(Scanner sc) {
        System.out.print("Patient ID: ");
        int pid = sc.nextInt();

        System.out.print("Doctor ID: ");
        int did = sc.nextInt();

        System.out.print("Date (YYYY-MM-DD): ");
        String date = sc.next();

        Patient p = patients.find(pid);
        Doctor d = doctors.search(did);

        if (p == null || d == null) {
            System.out.println("Invalid patient or doctor ID.");
            return;
        }

        appointments.add(new Appointment(p, d, date));
        System.out.println("Appointment scheduled!");
    }
}
