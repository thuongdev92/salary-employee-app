package main;

import model.Employee;
import model.OfficeStaff;
import model.PartTimeStaff;
import model.Technician;
import service.EmployeeService;
import util.EmployeeUtil;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        EmployeeService employeeService = new EmployeeService();
        Scanner scanner = new Scanner(System.in);
        int luaChon;
        do {
            System.out.println("1. Thêm nhân viên");
            System.out.println("2. Xóa nhân viên");
            System.out.println("3. sửa nhân viên");
            System.out.println("4. xem danh sách nhân viên");
            System.out.println("5. xem theo loại nhân viên");
            System.out.println("6. Tính lương nhân viên");
            System.out.println("7. xem tổng lương toàn công ty");
            System.out.println("0. Thoát chương trình");
            luaChon = EmployeeUtil.getIntInput(scanner, "select: ");

            switch (luaChon) {
                case 1:
                    System.out.println("1. Add Office Staff");
                    System.out.println("2. Add Technician");
                    System.out.println("3. Add Part Time Staff");
                    System.out.println("4. Exit");
                    int input = EmployeeUtil.getIntInput(scanner, "Select: ");
                    String name = EmployeeUtil.check_Input_Name(scanner, "Nhập tên: ");
                    String gender = EmployeeUtil.check_Input_Gender(scanner, "Giới tính: ");
                    switch (input) {
                        case 1:
                            Employee office_staff = new OfficeStaff(name,gender);
                            employeeService.addEmployee(office_staff);
                            break;
                        case 2:
                            Employee technician = new Technician(name,gender);
                            employeeService.addEmployee(technician);
                            break;
                        case 3:
                            Employee part_time_staff = new PartTimeStaff(name,gender);
                            employeeService.addEmployee(part_time_staff);
                            break;
                    }
                    break;
                case 2:
                    employeeService.read_All_Employee();
                    int delEmpByID = EmployeeUtil.getIntInput(scanner, "nhập vào id muốn xóa: ");
                    employeeService.del_Employee_By_ID(delEmpByID);
                    break;
                case 3:
                    employeeService.read_All_Employee();
                    int idInput = EmployeeUtil.getIntInput(scanner, "nhập id nhân viên muốn chỉnh sửa: ");
                    String input_Edit_Name = EmployeeUtil.check_Input_Name(scanner, "nhập tên mới: ");
                    String input_Edit_Gender = EmployeeUtil.check_Input_Gender(scanner, "Giới tính: ");
                    employeeService.edit_Employee_By_Id(idInput, input_Edit_Name, input_Edit_Gender);
                    break;
                case 4:
                    employeeService.read_All_Employee();
                    break;
                case 5:
                    int select;
                    do {
                        System.out.println("1. Office Staff");
                        System.out.println("2. Technician");
                        System.out.println("3. Part Time Staff");
                        System.out.println("0. Exit");
                        select = EmployeeUtil.getIntInput(scanner, "select: ");
                        switch (select) {
                            case 1:
                                employeeService.read_Employee_By_Type(OfficeStaff.class);
                                break;
                            case 2:
                                employeeService.read_Employee_By_Type(Technician.class);
                                break;
                            case 3:
                                employeeService.read_Employee_By_Type(PartTimeStaff.class);
                                break;
                            case 0:
                                break;
                            default:
                                System.out.println("does not exist !!!");
                                break;
                        }
                    } while (select != 0);
                    break;
                case 6:
                    employeeService.read_All_Employee();
                    int id_Employee_Salary = EmployeeUtil.getIntInput(scanner, "ID Eployee: ");
                    Employee employee = employeeService.find_Employee_By_Id(id_Employee_Salary);
                    if (employee == null) {
                        System.out.println("id không tồn tại !!!");
                        return;
                    }
                    if (employee instanceof OfficeStaff) {
                        int worked_day = EmployeeUtil.getIntInput(scanner, "nhập số ngày công: ");
                        ((OfficeStaff) employee).setWorkday(worked_day);
                    }
                    if (employee instanceof Technician) {
                        double heSo = EmployeeUtil.getDoubleInput(scanner, "nhập hệ số nhân: ");
                        int slDuAn = EmployeeUtil.getIntInput(scanner, "nhập số lượng dự án: ");
                        ((Technician) employee).setSalaryCoefficient(heSo);
                        ((Technician) employee).setProjectsDone(slDuAn);
                    }
                    if (employee instanceof PartTimeStaff) {
                        int hoursWorked = EmployeeUtil.getIntInput(scanner, "nhập số giờ đã làm việc: ");
                        ((PartTimeStaff) employee).setHoursWorked(hoursWorked);
                    }
                    System.out.println("Nhân viên: " + employee.getName() + " - Lương: " + employee.salaryCalculation());
                    break;
                case 7:
                    System.out.println("Total Salary: ");
                    employeeService.totalSalary();
                    break;
                case 0:
                    System.out.println("Exiting...");
                    break;
            }
        } while (luaChon != 0);

    }
}