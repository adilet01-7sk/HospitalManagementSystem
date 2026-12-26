
public class Department {

    private String departmentName;
    private Doctor[] doctors;

    public Department(String departmentName, Doctor[] doctors) {

        if (departmentName != null && !departmentName.isBlank()) {
            this.departmentName = departmentName;
        } else {
            this.departmentName = "Unknown";
        }

        if (doctors != null) {
            this.doctors = doctors;
        } else {
            this.doctors = new Doctor[0];
        }
    }
    public String getDepartmentName() {
        return departmentName;
    }

    public Doctor[] getDoctors() {
        return doctors;
    }
    boolean containsDoctor(Doctor doctor) {
        for (Doctor d : doctors) {
            if (d == doctor) {
                return true;
            }
        }
        return false;
    }

    public void displayInfo() {
        System.out.println("Department: " + departmentName);

        for (Doctor doctor : doctors) {
            doctor.displayInfo();
            System.out.println("----------------");
        }
    }
}

