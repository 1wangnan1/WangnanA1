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


    public void printAppointmentDetails() {
        System.out.println("Appointment Details: " );
        System.out.println("Name: " + patientName);
        System.out.println("Phone number: " + mobilePhone);
        System.out.println("Appointment Time: " + preferredTimeSlot);
        System.out.println("Docotr: " + doctor.getName());
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public String getMobilePhone() {
        return mobilePhone;
    }

    public void setMobilePhone(String mobilePhone) {
        this.mobilePhone = mobilePhone;
    }

    public String getPreferredTimeSlot() {
        return preferredTimeSlot;
    }

    public void setPreferredTimeSlot(String preferredTimeSlot) {
        this.preferredTimeSlot = preferredTimeSlot;
    }

    public HealthProfessional getDoctor() {
        return doctor;
    }

    public void setDoctor(HealthProfessional doctor) {
        this.doctor = doctor;
    }
}
