package model;


public abstract class Employee {

    private static int countID = 1;
    private final int iD;
    private String name;
    private String gender;
    protected int salary = -1;

    public Employee (String name, String gender) {
        this.iD = countID++;
        this.name = name;
        this.gender = gender;
    }

    public int getSalary() {
        return salary;
    }

    public int getID() {
        return iD;
    }
    public String getName() {
        return name;
    }
    public String getGender() {
        return gender;
    }

    public void setName(String name) {
        this.name = name;
    }
    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public abstract int salaryCalculation ();

    @Override
    public String toString() {
        return "ID: " + iD + " - Name: " + name + " - Gender: " + gender;
    }
}
