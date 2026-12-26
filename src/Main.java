
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Patient p1 = new Patient("Ali", 25, "Flu", 5000);
        Patient p2 = new Patient("Ayan", 30, "Cold", 3000);
        Patient p3 = new Patient();

        Doctor d1 = new Doctor("Daniyar", 40, "Cardiology", 500000);
        Doctor d2 = new Doctor("Miras", 35, "Neurology", 450000);
        Doctor d3 = new Doctor();

        Department dep1 = new Department(
                "Cardiology",
                new Doctor[]{d1}
        );

        Department dep2 = new Department(
                "Neurology",
                new Doctor[]{d2, d3}
        );

        Appointment a1 = new Appointment(
                p1, d1, "2026-12-25", "10:00", "Room 101"
        );

        Appointment a2 = new Appointment(
                p2, d2, "2026-12-26", "11:00", "Room 202"
        );

        Appointment a3 = new Appointment(
                p3, d1, "2026-12-27", "12:00", "Room 103"
        );

        Patient[] patients = {p1, p2, p3};
        Doctor[] doctors = {d1, d2, d3};
        Department[] departments = {dep1, dep2};
        Appointment[] appointments = {a1, a2, a3};

        Person[] people = {
                p1, p2, p3, d1, d2, d3
        };

        int choice = 0;

        do {
            System.out.println("\n===== HOSPITAL MANAGEMENT SYSTEM =====");
            System.out.println("1. Display Patients");
            System.out.println("2. Display Doctors");
            System.out.println("3. Display Departments");
            System.out.println("4. Display Appointments");
            System.out.println("5. Find Person by ID");
            System.out.println("6. Add Patient Charge");
            System.out.println("7. Pay Patient Bill");
            System.out.println("8. Update Doctor Specialization");
            System.out.println("0. Exit");
            System.out.print("Choose: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input!");
                scanner.nextLine();
                continue;
            }

            choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    for (Patient p : patients) {
                        p.displayInfo();
                        System.out.println("----------------");
                    }
                    break;

                case 2:
                    for (Doctor d : doctors) {
                        d.displayInfo();
                        System.out.println("----------------");
                    }
                    break;

                case 3:
                    for (Department dep : departments) {
                        dep.displayInfo();
                        System.out.println("----------------");
                    }
                    break;

                case 4:
                    for (Appointment a : appointments) {
                        a.displayInfo();
                        System.out.println("----------------");
                    }
                    break;

                case 5:
                    System.out.print("Enter ID: ");
                    if (!scanner.hasNextInt()) {
                        System.out.println("Invalid ID!");
                        scanner.nextLine();
                        break;
                    }

                    int searchId = scanner.nextInt();
                    boolean found = false;

                    for (Person person : people) {
                        if (person.getId() == searchId) {
                            person.displayInfo();
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Person not found!");
                    }
                    break;

                case 6:
                    System.out.print("Enter Patient ID: ");
                    if (!scanner.hasNextInt()) {
                        System.out.println("Invalid ID!");
                        scanner.nextLine();
                        break;
                    }

                    int chargeId = scanner.nextInt();

                    Patient chargePatient = findPatient(patients, chargeId);

                    if (chargePatient == null) {
                        System.out.println("Patient not found!");
                        break;
                    }

                    System.out.print("Enter amount: ");
                    if (!scanner.hasNextDouble()) {
                        System.out.println("Invalid amount!");
                        scanner.nextLine();
                        break;
                    }

                    double charge = scanner.nextDouble();

                    if (chargePatient.addCharge(charge)) {
                        System.out.println("Charge added successfully!");
                    } else {
                        System.out.println("Invalid charge!");
                    }
                    break;

                case 7:
                    System.out.print("Enter Patient ID: ");
                    if (!scanner.hasNextInt()) {
                        System.out.println("Invalid ID!");
                        scanner.nextLine();
                        break;
                    }

                    int payId = scanner.nextInt();

                    Patient payPatient = findPatient(patients, payId);

                    if (payPatient == null) {
                        System.out.println("Patient not found!");
                        break;
                    }

                    System.out.print("Enter amount: ");
                    if (!scanner.hasNextDouble()) {
                        System.out.println("Invalid amount!");
                        scanner.nextLine();
                        break;
                    }

                    double payment = scanner.nextDouble();

                    if (payPatient.payBill(payment)) {
                        System.out.println("Payment successful!");
                    } else {
                        System.out.println("Invalid payment!");
                    }
                    break;

                case 8:
                    System.out.print("Enter Doctor ID: ");
                    if (!scanner.hasNextInt()) {
                        System.out.println("Invalid ID!");
                        scanner.nextLine();
                        break;
                    }

                    int doctorId = scanner.nextInt();

                    Doctor selectedDoctor = findDoctor(doctors, doctorId);

                    if (selectedDoctor == null) {
                        System.out.println("Doctor not found!");
                        break;
                    }

                    scanner.nextLine();

                    System.out.print("Enter new specialization: ");
                    String specialization = scanner.nextLine();

                    if (!specialization.isBlank()) {
                        selectedDoctor.setSpecialization(specialization);
                        System.out.println("Specialization updated!");
                    } else {
                        System.out.println("Invalid specialization!");
                    }
                    break;

                case 0:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid menu option!");
            }

        } while (choice != 0);

        scanner.close();
    }
    public static Patient findPatient(Patient[] patients, int id) {

        for (Patient p : patients) {
            if (p.getId() == id) {
                return p;
            }
        }

        return null;
    }
    public static Doctor findDoctor(Doctor[] doctors, int id) {

        for (Doctor d : doctors) {
            if (d.getId() == id) {
                return d;
            }
        }
        return null;
    }
}
