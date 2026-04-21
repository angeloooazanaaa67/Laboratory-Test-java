class Patient {
    String name;
    int age;
    String birthday;
    String gender;
    String sampleID;

    public Patient(String name, int age, String birthday, String gender, String sampleID) {
        this.name = name;
        this.age = age;
        this.birthday = birthday;
        this.gender = gender;
        this.sampleID = sampleID;
    }

    public void showInfo() {
        System.out.println("\n=== PATIENT INFO ===");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Birthday: " + birthday);
        System.out.println("Gender: " + gender);
        System.out.println("Sample ID: " + sampleID);
    }
}