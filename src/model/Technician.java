package model;

public class Technician extends Employee{
    private double salaryCoefficient;
    private int projectsDone;
    private int bonusPerProject = 500000;
    private int basicSalary = 1000000;

    public Technician(String name, String gender) {
        super(name,gender);
    }

    public double getSalaryCoefficient() {
        return salaryCoefficient;
    }

    public int getProjectsDone() {
        return projectsDone;
    }

    public int getBonusPerProject() {
        return bonusPerProject;
    }

    public int getBasicSalary() {
        return basicSalary;
    }

    public void setSalaryCoefficient(double salaryCoefficient) {
        this.salaryCoefficient = salaryCoefficient;
    }

    public void setProjectsDone(int projectsDone) {
        this.projectsDone = projectsDone;
    }

    public void setBonusPerProject(int bonusPerProject) {
        this.bonusPerProject = bonusPerProject;
    }

    public void setBasicSalary(int basicSalary) {
        this.basicSalary = basicSalary;
    }

    @Override
    public int salaryCalculation() {
        return salary = (int) (basicSalary * salaryCoefficient + projectsDone * bonusPerProject);
    }

    @Override
    public String toString() {
        return super.toString() + "\t Technician";
    }
}
