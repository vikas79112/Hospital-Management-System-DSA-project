package hospitalManagementSystem;

public class Appointment implements Comparable<Appointment> {

    private final Patient patient;
    private final Doctor doctor;
    private final String date; // YYYY-MM-DD

    public Appointment(Patient p, Doctor d, String date) {
        this.patient = p;
        this.doctor = d;
        this.date = date;
    }

    public Patient getPatient() { return patient; }
    public Doctor getDoctor() { return doctor; }
    public String getDate() { return date; }

    @Override
    public int compareTo(Appointment o) {
        return this.date.compareTo(o.date); // earlier date = higher priority
    }

    @Override
    public String toString() {
        return "Appointment(Patient: " + patient.getName() +
                ", Doctor: " + doctor.getName() +
                ", Date: " + date + ")";
    }
}
