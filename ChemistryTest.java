class ChemistryTest extends LabTest {
     double glucose, cholesterol;

    public ChemistryTest(Patient patient) {
        super(patient);
    }

    @Override
    public void inputResults(java.util.Scanner sc) {
        System.out.print("Glucose: ");
        glucose = sc.nextDouble();

        System.out.print("Cholesterol: ");
        cholesterol = sc.nextDouble();
    }

    @Override
    public void showResults() {
        patient.showInfo();

        System.out.println("==== CHEMISTRY TEST ====");
        System.out.println("Glucose: " + glucose +
                " (" + checkRange(glucose, 70, 100) + ")");
        System.out.println("Cholesterol: " + cholesterol +
                " (" + checkRange(cholesterol, 125, 200) + ")");
    }
}

