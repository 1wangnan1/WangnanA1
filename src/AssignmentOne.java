public class AssignmentOne {
    public static void main(String[] args) {
        HealthProfessional hp = new HealthProfessional();
        hp.printVariables();

        HealthProfessional hp2 = new HealthProfessional(123,"456",78);
        hp2.printVariables();

        GeneralPractitioner gp = new GeneralPractitioner();
        gp.printDetails();
    }
}
