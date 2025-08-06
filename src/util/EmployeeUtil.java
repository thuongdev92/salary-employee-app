package util;

import java.util.Scanner;

public class EmployeeUtil {

    // check điều kiện nhập số nguyên
    public static int getIntInput(Scanner sc, String msg) {
        while (true) {
            System.out.print(msg);
            String input = sc.nextLine();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("NumberFormatException, pls try again...\t" + e.getMessage());
            }
        }
    }

    // check double
    public static double getDoubleInput(Scanner sc, String msg) {
        while (true) {
            System.out.print(msg);
            String input = sc.nextLine();
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("NumberFormatException, pls try again...\t" + e.getMessage());
            }
        }
    }

    // check gender
    public static String check_Input_Gender(Scanner sc, String msg) {
        while (true) {
            System.out.print(msg);
            String gender = sc.nextLine();
            if (gender.equalsIgnoreCase("nam") || gender.equalsIgnoreCase("nữ")) {
                return gender;
            } else {
                System.out.println("giới tính phải là nam hoặc nữ");
            }
        }
    }


    // check name
    public static String check_Input_Name(Scanner sc, String msg) {
        while (true) {
            System.out.print(msg);
            String name = sc.nextLine();
            if (isValidName(name)) {
                return name;
            } else {
                System.out.println("Tên không hợp lệ. Vui lòng nhập lại (chỉ chữ cái, 4–16 ký tự, không ký tự đặc biệt).");
            }
        }
    }

    // xử lý tên nhân viên
    public static boolean isValidName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return false;
        }
        if (name.length() < 4 || name.length() > 16) {
            return false;
        }
        return name.matches("^[a-zA-ZÀ-ỹ\\s]+$");
    }
}
