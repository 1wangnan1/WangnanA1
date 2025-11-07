public class AssignmentOne {
    public static void main(String[] args) {
        HealthProfessional hp = new HealthProfessional();
        hp.printVariables();

        HealthProfessional hp2 = new HealthProfessional(123,"456",78);
        hp2.printVariables();

        GeneralPractitioner gp = new GeneralPractitioner(124,"456",78,"test");
        gp.printDetails();

        Surgeon s = new Surgeon(125,"Surgeon Li",78,"type");
        s.printDetails();

    }
}
