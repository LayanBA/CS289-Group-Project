
import java.util.ArrayList;

public class ClinicAppointmentSystem {

    String patientName;
    String doctorName;
    String date;
    String time;


    static ArrayList<ClinicAppointmentSystem> appointments = new ArrayList<>();

    // Constructor
    ClinicAppointmentSystem(String patientName, String doctorName, String date, String time) {
        this.patientName = patientName;
        this.doctorName = doctorName;
        this.date = date;
        this.time = time;
    }

    
    void display() {
        System.out.println("Patient: " + patientName +
                ", Doctor: " + doctorName +
                ", Date: " + date +
                ", Time: " + time);
    }

    
    static void bookAppointment(String patient, String doctor, String date, String time) {
        appointments.add(new ClinicAppointmentSystem(patient, doctor, date, time));
        System.out.println("Appointment booked successfully.");
    }

    
    static void viewAppointments() {
        if (appointments.isEmpty()) {
            System.out.println("No appointments found.");
            return;
        }
        for (ClinicAppointmentSystem a : appointments) {
            a.display();
        }
    }

    
    static void cancelAppointment(String patient) {
        for (int i = 0; i < appointments.size(); i++) {
            if (appointments.get(i).patientName.equals(patient)) {
                appointments.remove(i);
                System.out.println("Appointment canceled.");
                return;
            }
        }
        System.out.println("Appointment not found.");
    }

    // Main
    public static void main(String[] args) {
        bookAppointment("Norah", "Dr. Ahmed", "2026-02-10", "10:00 AM");
        bookAppointment("Layan", "Dr. Sara", "2026-02-11", "12:00 PM");

        System.out.println("\nAll Appointments:");
        viewAppointments();

        cancelAppointment("Norah");

        System.out.println("\nAppointments after cancellation:");
        viewAppointments();
    }
}
