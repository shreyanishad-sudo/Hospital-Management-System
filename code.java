import java.util.Scanner;
class Doctor {
    int id;
    String name;
    String specialization;

    Doctor(int id, String name, String specialization) {
        this.id = id;
        this.name = name;
        this.specialization = specialization;
    }
}
class Patient {
    int id;
    String name;
    int age;

    Patient(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }
}
class Appointment {
    Doctor doctor;
    Patient patient;
    String timeSlot;
    String status;

    Appointment(Doctor doctor, Patient patient, String timeSlot) {
        this.doctor = doctor;
        this.patient = patient;
        this.timeSlot = timeSlot;
        this.status = "Booked";
    }
}

class AppointmentManager {
    Appointment[] appointments = new Appointment[10]; // Array of objects 
    int count = 0;
    public void bookAppointment(Doctor d, Patient p, String slot) {
        for (int i = 0; i < count; i++) {
            if (appointments[i].doctor.id == d.id && appointments[i].timeSlot.equals(slot) && appointments[i].status.equals("Booked")) {
                System.out.println("Error: Slot already booked for Dr. " + d.name); 
                return;
            }
        }

        if (count < appointments.length) {
            appointments[count] = new Appointment(d, p, slot);
            count++;
            System.out.println("Appointment booked successfully!"); 
        }
    }
    public void cancelAppointment(int patientId, String slot) {
        for (int i = 0; i < count; i++) {
            if (appointments[i].patient.id == patientId && appointments[i].timeSlot.equals(slot)) {
                appointments[i].status = "Cancelled"; 
                System.out.println("Appointment cancelled successfully."); 
                return;
            }
        }
        System.out.println("Error: Appointment not found!");
    }
    public void displayAppointments() {
        System.out.println("\n--- Scheduled Appointments ---");
        for (int i = 0; i < count; i++) {
            System.out.println("Doctor: " + appointments[i].doctor.name + 
                               " | Patient: " + appointments[i].patient.name + 
                               " | Time: " + appointments[i].timeSlot + 
                               " | Status: " + appointments[i].status); 
        }
    }
}

public class code {
    public static void main(String[] args) {
        AppointmentManager manager = new AppointmentManager();
        Doctor drSharma = new Doctor(1, "Dr. Sharma", "Cardiologist");
        Patient rahul = new Patient(101, "Rahul", 25);
        System.out.println("Available slot: 10:00 AM"); 
        manager.bookAppointment(drSharma, rahul, "10:00 AM");
        manager.bookAppointment(drSharma, rahul, "10:00 AM");
        manager.displayAppointments();
        System.out.println("\nCancelling appointment..."); 
        manager.cancelAppointment(101, "10:00 AM");

        manager.displayAppointments();
    }
}