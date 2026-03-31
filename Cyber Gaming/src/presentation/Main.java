package presentation;

import business.UserService;
import entity.User;

import java.util.Scanner;

public class Main {
    private static Scanner sc = new Scanner(System.in);
    private static UserService userService = new UserService();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== CYBER GAME SYSTEM =====");
            System.out.println("1. Đăng ký");
            System.out.println("2. Đăng nhập");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    handleRegister();
                    break;
                case 2:
                    handleLogin();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ");
            }
        }
    }

    private static void handleRegister() {
        User user = new User();

        System.out.print("Username: ");
        user.setUsername(sc.nextLine());

        String password;
        while (true) {
            System.out.print("Password: ");
            password = sc.nextLine();

            if (password.length() < 6) {
                System.out.println("Mật khẩu phải >= 6 ký tự");
            } else {
                break;
            }
        }

        user.setPassword(password);

        System.out.print("Full name: ");
        user.setFullName(sc.nextLine());

        System.out.print("Phone: ");
        user.setPhone(sc.nextLine());

        user.setRole("CUSTOMER");

        if (userService.register(user)) {
            System.out.println("Đăng ký thành công");
        } else {
            System.out.println("Đăng ký thất bại");
        }
    }

    private static void handleLogin() {
        while (true) {
            System.out.print("Username: ");
            String username = sc.nextLine();

            System.out.print("Password: ");
            String password = sc.nextLine();

            if (password.length() < 6) {
                System.out.println("Mật khẩu phải >= 6 ký tự");
                continue;
            }

            User user = userService.login(username, password);

            if (user != null) {
                System.out.println("Đăng nhập thành công");

                switch (user.getRole()) {
                    case "ADMIN":
                        AdminMenu.show(user);
                        break;
                    case "STAFF":
                        StaffMenu.show();
                        break;
                    case "CUSTOMER":
                        CustomerMenu.show(user);
                        break;
                }
                break;
            } else {
                System.out.println("Sai tài khoản hoặc mật khẩu\n");
            }
        }
    }
}