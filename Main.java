import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        LabTest[] tests = new LabTest[10];
        int count = 0;

        System.out.println("=== PATIENT INFORMATION ===");
        System.out.print("Patient Name: ");
        String name = sc.nextLine();

        System.out.print("Patient Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Patient Birthday: ");
        String birthday = sc.nextLine();

        System.out.print("Patient Gender: ");
        String gender = sc.nextLine();

        System.out.print("Pstient Sample ID: ");
        String sampleID = sc.nextLine();

        Patient patient = new Patient(name, age, birthday, gender, sampleID);
        Bill bill = new Bill();

        int choice;

        do {
            System.out.println("===== LAB MENU =====");
            System.out.println("1. Blood Test");
            System.out.println("2. Chemistry");
            System.out.println("3. Pregnancy Test");
            System.out.println("4. Stool Exam");
            System.out.println("5. Urine Test");
            System.out.println("6. Show All Results");
            System.out.println("7. Show Billing");
            System.out.println("8. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            LabTest test = null;

            switch (choice) {

                case 1:
                    test = new BloodTest(patient);
                    break;

                case 2:
                    test = new ChemistryTest(patient);
                    break;

                case 3:
                    test = new PregnancyTest(patient);
                    break;

                case 4:
                    test = new StoolTest(patient);
                    break;

                case 5:
                    test = new UrineTest(patient);
                    break;

                case 6:
                    System.out.println("=== ALL RESULTS ===");
                    for (int i = 0; i < count; i++) {
                        tests[i].showResults(); 
                    }
                    continue;

                case 7:
                    bill.showBill(patient);
                    continue;

                case 8:
                    System.out.println("Exiting Program...");
                    break;

                default:
                    System.out.println("Invalid Input.");
                    continue;
            }

            if (test != null) {
                test.inputResults(sc);
                tests[count] = test; 
                bill.addCharge(test);
                count++;
            }

        } while (choice != 7);

        sc.close();
    }
}