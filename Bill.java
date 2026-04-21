class Bill {
    private double totalBill = 0;

    public void addCharge(LabTest test) {
        if (test instanceof BloodTest) {
            totalBill += 500;
        } 
        else if (test instanceof ChemistryTest) {
            totalBill += 800;
        } 
        else if (test instanceof PregnancyTest) {
            totalBill += 300;
        } 
        else if (test instanceof StoolTest) {
            totalBill += 400;
        }
        else if (test instanceof UrineTest) {
            totalBill += 350;
}
    }

    public void showBill(Patient patient) {
        System.out.println("=== BILLING SUMMARY ===");
        System.out.println("Patient: " + patient.name);
        System.out.println("Total Amount Due: " + totalBill);
    }
}