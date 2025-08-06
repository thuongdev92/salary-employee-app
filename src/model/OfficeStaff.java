package model;

public class OfficeStaff extends Employee{

    private int workday = 0;
    private int basicSalary = 500000;

    public OfficeStaff(String name, String gender) {
        super(name,gender);
    }

    public int getWorkday() {
        return workday;
    }

    public int getBasicSalary() {
        return basicSalary;
    }

    public void setWorkday(int workday) {
        this.workday = workday;
    }

    public void setBasicSalary(int basicSalary) {
        this.basicSalary = basicSalary;
    }

    @Override
    public int salaryCalculation() {
        return salary = basicSalary * workday;
    }

    @Override
    public String toString() {
        return super.toString() + "\t OfficeStaff";
    }
}
