package service;

import model.Employee;

import java.util.ArrayList;
import java.util.Iterator;

public class EmployeeService {

    private final ArrayList<Employee> employeeList = new ArrayList<>();

    // add employee
    public void addEmployee(Employee employee) {
        employeeList.add(employee);
    }

    // delete employee by id
    public void del_Employee_By_ID(int iD) {
        boolean deleted = false;
        Iterator<Employee> iterator = employeeList.iterator();
        while (iterator.hasNext()) {
            Employee employee = iterator.next();
            if (employee.getID() == iD) {
                iterator.remove();
                deleted = true;
            }
        }
        if (deleted) {
            System.out.println("Success");
        } else {
            System.out.println(iD + "does not exist");
        }
    }

    // edit employee by id
    public void edit_Employee_By_Id(int iD, String name, String gender) {
        for (Employee employee : employeeList) {
            if (employee.getID() == iD) {
                employee.setName(name);
                employee.setGender(gender);
                System.out.println("Success !");
                return;
            }
        }
        System.out.println("ID : " + iD + " không tồn tại !!!");
    }


    // show info all
    public void read_All_Employee() {
        for (Employee employee : employeeList) {
            System.out.println(employee);
        }
    }

    // show info by type
    public void read_Employee_By_Type(Class<?> clazz) {
        boolean found = false;
        System.out.println(clazz.getSimpleName() + ":");
        for (Employee employee : employeeList) {
            if (clazz.isInstance(employee)) {
                System.out.println(employee);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Không có nhân viên thuộc loại " + clazz.getSimpleName());
        }
    }

    // Salary Calculation
    public Employee find_Employee_By_Id(int id) {
        for (Employee employee : employeeList) {
            if (employee.getID() == id) {
                return employee;
            }
        }
        return null;
    }

    // total Salary
    public void totalSalary() {
        int count = 0;
        int total_Salary = 0;
        for (Employee employee : employeeList) {
            if (employee.getSalary() != -1) {
                count++;
                total_Salary += employee.getSalary();
            }
        }
        System.out.printf("Đã thanh toán cho %d nhân viên với tổng lương là %d ", count, total_Salary);
        System.out.println();
    }
}
