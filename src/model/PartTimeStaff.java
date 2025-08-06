package model;

public class PartTimeStaff extends Employee{
    private int basicSalary = 20000;
    private int hoursWorked;

    public PartTimeStaff(String name, String gender) {
        super(name, gender);
    }

    public int getBasicSalary() {
        return basicSalary;
    }

    public int getHoursWorked() {
        return hoursWorked;
    }

    public void setBasicSalary(int basicSalary) {
        this.basicSalary = basicSalary;
    }

    public void setHoursWorked(int hoursWorked) {
        this.hoursWorked = hoursWorked;
    }

    @Override
    public int salaryCalculation() {
        return salary = basicSalary * hoursWorked;
    }
    @Override
    public String toString() {
        return super.toString() + "\t PartTimeStaff";
    }
}
