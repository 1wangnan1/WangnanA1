public class GeneralPractitioner extends HealthProfessional {
    private String specialization;

    public GeneralPractitioner() {
        super();
    }


    public GeneralPractitioner(int ID, String name, int age, String specialization) {
        super(ID, name, age);
        this.specialization = specialization;
    }


    public void printDetails() {
        System.out.println("General Practitioner Details");
        System.out.println("Name: " + this.getName());
        System.out.println("Professional ID: " + this.getID());
        System.out.println("Specialization: " + specialization);
        System.out.println();
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }
}
