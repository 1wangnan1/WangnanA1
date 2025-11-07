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


        // Part 3 – Using classes and objects
        System.out.println("============= Part 3 ================");

        GeneralPractitioner gp1 = new GeneralPractitioner(111,"Doctor Wang", 35, "Internal Medicine");
        GeneralPractitioner gp2 = new GeneralPractitioner(112,"Doctor Liu", 38, "Pediatrics");
        GeneralPractitioner gp3 = new GeneralPractitioner(113,"Doctor Zhang", 48, "Fever");


        Surgeon surgeon1 = new Surgeon(123,"Doctor Xi", 45, "Orthopedic surgery");
        Surgeon surgeon2 = new Surgeon(124,"Doctor Li", 54, "Medical surgery");

        //print
        gp1.printDetails();
        gp2.printDetails();
        gp3.printDetails();
        surgeon1.printDetails();
        surgeon2.printDetails();

        System.out.println("------------------------------");

    }
}
