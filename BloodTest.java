class BloodTest extends LabTest {
    double hemoglobin, wbc, cbc;

    public BloodTest(Patient patient) {
        super(patient);
    }

    @Override
    public void inputResults(java.util.Scanner sc) {
        System.out.print("Hemoglobin: ");
        hemoglobin = sc.nextDouble();

        System.out.print("WBC: ");
        wbc = sc.nextDouble();
    }

    @Override
    public void showResults() {
        patient.showInfo();

        System.out.println("==== CBC TEST ====");
        System.out.println("Hemoglobin: " + hemoglobin +
                " (" + checkRange(hemoglobin, 14, 18) + ")");
        System.out.println("WBC: " + wbc +
                " (" + checkRange(wbc, 4000, 11000) + ")");
    }
}


