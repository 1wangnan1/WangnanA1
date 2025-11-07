public class Appointment {

    private String patientName;
    private String mobilePhone;
    private String preferredTimeSlot;

    private HealthProfessional doctor;

    public Appointment() {

    }

    public Appointment(String patientName, String mobilePhone, String preferredTimeSlot, HealthProfessional doctor) {
        this.patientName = patientName;
        this.mobilePhone = mobilePhone;
        this.preferredTimeSlot = preferredTimeSlot;
        this.doctor = doctor;
    }


    
}
