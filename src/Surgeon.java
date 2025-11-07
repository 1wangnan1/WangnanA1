public class Surgeon extends HealthProfessional {
    private String surgeryType;

    public Surgeon() {
        super();
    }

    public Surgeon(int ID, String name, int age, String surgeryType) {
        super(ID, name, age);
        this.surgeryType = surgeryType;
    }

    public void printDetails() {
        System.out.println("Surgeon Details");
        System.out.println("ID: " + this.getID());
        System.out.println("Name: " + this.getName());
        System.out.println("Professional Age: " + this.getAge());
        System.out.println("Specialization: " + this.getSurgeryType());
        System.out.println();
    }

    public String getSurgeryType() {
        return surgeryType;
    }

    public void setSurgeryType(String surgeryType) {
        this.surgeryType = surgeryType;
    }
}
