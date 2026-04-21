abstract class LabTest {
    Patient patient;

    public LabTest(Patient patient) {
        this.patient = patient;
    }

    public abstract void inputResults(java.util.Scanner sc);
    public abstract void showResults();

    String checkRange(double value, double min, double max) {
        if (value < min) return "LOW";
        else if (value > max) return "HIGH";
        else return "NORMAL";
    }
}