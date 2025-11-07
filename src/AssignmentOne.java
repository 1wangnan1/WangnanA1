import java.util.ArrayList;

public class AssignmentOne {

    //Declare an ArrayList that can store instances (objects) of Appointment class
    private static ArrayList<Appointment> appointments = new ArrayList<>();

    public static void main(String[] args) {
        //test
//        HealthProfessional hp = new HealthProfessional();
//        hp.printVariables();

//        HealthProfessional hp2 = new HealthProfessional(123,"456",78);
//        hp2.printVariables();

//        GeneralPractitioner gp = new GeneralPractitioner(124,"456",78,"test");
//        gp.printDetails();

//        Surgeon s = new Surgeon(125,"Surgeon Li",78,"type");
//        s.printDetails();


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

        // Part 5 – Collection of appointments
        System.out.println("=== Part 5 – Collection of appointments ===");

        //Doctors has been defined by part3

        // Add appointments
        //Make 2 appointments with general practitioners.
        createAppointment("Patient A", "13800138000", "10:00", gp1);
        createAppointment("Patient B", "13900139000", "14:30", gp2);

        //Make another 2 appointments with the other type of health professional
        createAppointment("Patient C", "13700137000", "09:15", surgeon1);
        createAppointment("Patient D", "13600136000", "16:45", surgeon2);

        // Print the appointment list
        System.out.println();   //split
        System.out.println("=== Print Appointment List ===");
        printExistingAppointments();

        System.out.println();   //split
        System.out.println("=== Cancel booking ===");
        cancelBooking("13900139000");

        // Print the new appointment list
        System.out.println();    //split
        System.out.println("=== Appointment List After Cancel ===");
        printExistingAppointments();

        System.out.println("--------------------------------------------------");

    }

    // createAppointment to create a new booking and add it to the ArrayList.
    public static void createAppointment(String name, String phone,String time, HealthProfessional doctor) {
        // make sure all required information is supplied
        if (name == null || phone == null ||time == null || doctor == null) {
            System.out.println("The appointment can not be created cause of null information.");
            return;
        }
        // create a new booking and add it to the ArrayList.
        Appointment newAppointment = new Appointment(name, phone, time, doctor);
        appointments.add(newAppointment);
        System.out.println("Appointment creation successful: Patient" + name + ", Time: " + time);
    }

    //Print the existing appointment list
    public static void printExistingAppointments() {
        if (appointments.isEmpty()) {
            System.out.println("There are no appointments at present.");
        } else {
            for (Appointment appt : appointments) {
                appt.printAppointmentDetails();
                System.out.println();   //split
            }
        }
    }

    // cancel a booking using a patient’s mobile phone
    public static void cancelBooking(String mobilePhone) {
        if (mobilePhone == null) {
            System.out.println("Invalid mobile phone number.");
            return;
        }
        boolean found = false;

        // find appointment that match the mobile phone number
        for (int i = 0; i < appointments.size(); i++) {
            Appointment appt = appointments.get(i);

            //match the mobile phone number
            if (mobilePhone.equals(appt.getMobilePhone())) {
                appointments.remove(i);
                System.out.println("Appointment cancelled: Phone number：" + mobilePhone );
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("The mobile phone number was not found ");
        }
    }



}
