
public class Patient extends Person implements Billable {

    private String diagnosis;
    private double outstandingBalance;

    public Patient() {
        super();
        this.diagnosis = "Not assigned";
        this.outstandingBalance = 0;
    }

    public Patient(String name, int age, String diagnosis, double balance) {
        super(name, age);

        setDiagnosis(diagnosis);
        setOutstandingBalance(balance);
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public double getOutstandingBalance() {
        return outstandingBalance;
    }

    public void setDiagnosis(String diagnosis) {
        if (diagnosis != null && !diagnosis.isBlank()) {
            this.diagnosis = diagnosis;
        } else {
            this.diagnosis = "Not assigned";
        }
    }

    private void setOutstandingBalance(double balance) {
        if (Double.isFinite(balance) && balance >= 0) {
            this.outstandingBalance = balance;
        } else {
            this.outstandingBalance = 0;
        }
    }

    @Override
    public boolean addCharge(double amount) {

        if (!Double.isFinite(amount) || amount <= 0) {
            return false;
        }

        double newBalance = outstandingBalance + amount;

        if (!Double.isFinite(newBalance)) {
            return false;
        }

        outstandingBalance = newBalance;
        return true;
    }

    @Override
    public boolean payBill(double amount) {

        if (!Double.isFinite(amount) ||
                amount <= 0 ||
                amount > outstandingBalance) {
            return false;
        }

        outstandingBalance -= amount;
        return true;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Diagnosis: " + diagnosis);
        System.out.println("Outstanding Balance: " + outstandingBalance);
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Diagnosis: " + diagnosis +
                ", Balance: " + outstandingBalance;
    }
}

