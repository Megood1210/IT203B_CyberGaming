package presentation;

import business.PCService;
import entity.PC;
import entity.User;

import java.util.Scanner;

public class PCMenu {

    private static Scanner sc = new Scanner(System.in);
    private static PCService pcService = new PCService();

    public static void show(User user) {

        while (true) {
            System.out.println("\n===== QUẢN LÝ MÁY =====");
            System.out.println("1. Thêm PC");
            System.out.println("2. Xem danh sách");
            System.out.println("3. Cập nhật PC");
            System.out.println("4. Xóa PC");
            System.out.println("0. Quay lại");
            System.out.print("Chọn: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    PC pc = new PC();

                    System.out.print("Tên: ");
                    pc.setName(sc.nextLine());

                    System.out.print("Khu vực (STANDARD/VIP/STREAM): ");
                    pc.setArea(sc.nextLine());

                    System.out.print("Cấu hình: ");
                    pc.setConfig(sc.nextLine());

                    System.out.print("Giá: ");
                    pc.setPricePerHour(Double.parseDouble(sc.nextLine()));

                    pc.setStatus("AVAILABLE");

                    pcService.addPC(user, pc);
                    break;

                case 2:
                    pcService.viewAll(user);
                    break;

                case 3:
                    PC up = new PC();

                    System.out.print("ID: ");
                    up.setId(Integer.parseInt(sc.nextLine()));

                    System.out.print("Tên mới: ");
                    up.setName(sc.nextLine());

                    System.out.print("Khu vực: ");
                    up.setArea(sc.nextLine());

                    System.out.print("Cấu hình: ");
                    up.setConfig(sc.nextLine());

                    System.out.print("Giá: ");
                    up.setPricePerHour(Double.parseDouble(sc.nextLine()));

                    up.setStatus("AVAILABLE");

                    pcService.updatePC(user, up);
                    break;

                case 4:
                    System.out.print("ID: ");
                    int id = Integer.parseInt(sc.nextLine());

                    System.out.print("Xác nhận xóa (Y/N): ");
                    String confirm = sc.nextLine();

                    pcService.deletePC(user, id, confirm);
                    break;

                case 0:
                    return;
            }
        }
    }
}
