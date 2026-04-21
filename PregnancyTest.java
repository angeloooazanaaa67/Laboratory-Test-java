class PregnancyTest extends LabTest {
    String result;

    public PregnancyTest(Patient patient) {
        super(patient);
    }

    @Override
    public void inputResults(java.util.Scanner sc) {
        sc.nextLine();
        System.out.print("Result (Positive/Negative): ");
        result = sc.nextLine();
    }

    @Override
    public void showResults() {
        patient.showInfo();

        System.out.println("==== PREGNANCY TEST ====");
        System.out.println("Result: " + result);
    }
}