package presentation;

import business.FoodService;
import business.PCService;
import business.UserService;
import entity.Food;
import entity.PC;
import entity.User;

import java.util.Scanner;

import java.util.Scanner;

public class AdminMenu {
    private static Scanner sc = new Scanner(System.in);
    private static PCService pcService = new PCService();
    private static UserService userService = new UserService();
    private static FoodService foodService = new FoodService();

    public static void show(User currentUser) {

        while (true) {
            System.out.println("\n===== ADMIN MENU =====");
            System.out.println("1. Quản lý máy");
            System.out.println("2. Quản lý dịch vụ");
            System.out.println("3. Tạo nhân viên");
            System.out.println("0. Đăng xuất");
            System.out.print("Chọn: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    PCMenu.show(currentUser);
                    break;

                case 2:
                    FoodMenu.show(currentUser);
                    break;
                case 3:
                    User staff = new User();

                    System.out.print("Username: ");
                    staff.setUsername(sc.nextLine());

                    System.out.print("Password: ");
                    staff.setPassword(sc.nextLine());

                    System.out.print("Full name: ");
                    staff.setFullName(sc.nextLine());

                    System.out.print("Phone: ");
                    staff.setPhone(sc.nextLine());

                    if (userService.createStaff(currentUser, staff)) {
                        System.out.println("Tạo nhân viên thành công");
                    } else {
                        System.out.println("Thất bại");
                    }
                    break;
                case 0:
                    return;
            }
        }
    }
}