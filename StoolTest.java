class StoolTest extends LabTest {
    String color, parasite;

    public StoolTest(Patient patient) {
        super(patient);
    }

    @Override
    public void inputResults(java.util.Scanner sc) {
        sc.nextLine();

        System.out.print("Stool Color: ");
        color = sc.nextLine();

        System.out.print("Parasite (Yes/No): ");
        parasite = sc.nextLine();
    }

    @Override
    public void showResults() {
        patient.showInfo();

        System.out.println("==== STOOL EXAM ====");
        System.out.println("Color: " + color);
        System.out.println("Parasite: " + parasite);
    }
}