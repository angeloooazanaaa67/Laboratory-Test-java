class UrineTest extends LabTest {
    private String color;
    private double ph;
    private String protein;

    public UrineTest(Patient patient) {
        super(patient);
    }

    @Override
    public void inputResults(java.util.Scanner sc) {
        sc.nextLine();

        System.out.print("Urine Color: ");
        color = sc.nextLine();

        System.out.print("pH Level: ");
        ph = sc.nextDouble();
        sc.nextLine();

        System.out.print("Protein (Positive/Negative): ");
        protein = sc.nextLine();
    }

    @Override
    public void showResults() {
        patient.showInfo();

        System.out.println("==== URINALYSIS TEST ====");
        System.out.println("Color: " + color);

        System.out.println("pH Level: " + ph +
                " (" + checkRange(ph, 4.5, 8.0) + ")");

        System.out.println("Protein: " + protein);
    }
}