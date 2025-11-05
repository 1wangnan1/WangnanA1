public class HealthProfessional {
    private int ID;
    private String Name;
    private int Age;

    //default constructor
    public HealthProfessional() {
    }

    //initialises all the instance variables
    public HealthProfessional(int ID, String name, int age) {
        this.ID = ID;
        Name = name;
        Age = age;
    }

    public void printVariables(){
        System.out.println("ID: " + ID);
        System.out.println("Name: " + Name);
        System.out.println("Age: " + Age);
    }

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public int getAge() {
        return Age;
    }

    public void setAge(int age) {
        Age = age;
    }
}
