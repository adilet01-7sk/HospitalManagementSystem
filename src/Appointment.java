
public class Appointment {

    private Patient patient;
    private Doctor doctor;
    private final AppointmentDetails details;

    public Appointment(Patient patient, Doctor doctor,
                       String date, String time, String room) {

        this.patient = patient;
        this.doctor = doctor;

        this.details = new AppointmentDetails(date, time, room);
    }

    public Patient getPatient() {
        return patient;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public AppointmentDetails getDetails() {
        return details;
    }

    public void displayInfo() {

        System.out.println("Appointment Information");

        System.out.println("Patient: " +
                (patient != null ? patient.getName() : "Not assigned"));

        System.out.println("Doctor: " +
                (doctor != null ? doctor.getName() : "Not assigned"));

        System.out.println("Specialization: " +
                (doctor != null ? doctor.getSpecialization() : "Not assigned"));

        System.out.println(details);
    }
}
