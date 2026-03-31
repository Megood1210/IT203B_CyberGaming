package presentation;

import business.FoodService;
import entity.Food;
import entity.User;

import java.util.Scanner;

public class FoodMenu {

    private static Scanner sc = new Scanner(System.in);
    private static FoodService foodService = new FoodService();

    public static void show(User user) {

        while (true) {
            System.out.println("\n===== QUẢN LÝ DỊCH VỤ =====");
            System.out.println("1. Thêm món");
            System.out.println("2. Xem menu");
            System.out.println("3. Sửa món");
            System.out.println("4. Xóa món");
            System.out.println("0. Quay lại");
            System.out.print("Chọn: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    Food f = new Food();

                    System.out.print("Tên: ");
                    f.setName(sc.nextLine());

                    System.out.print("Mô tả: ");
                    f.setDescription(sc.nextLine());

                    System.out.print("Giá: ");
                    f.setPrice(Double.parseDouble(sc.nextLine()));

                    System.out.print("Tồn: ");
                    f.setStock(Integer.parseInt(sc.nextLine()));

                    foodService.add(user, f);
                    break;

                case 2:
                    foodService.viewAll(user);
                    break;

                case 3:
                    Food up = new Food();

                    System.out.print("ID: ");
                    up.setId(Integer.parseInt(sc.nextLine()));

                    System.out.print("Giá mới: ");
                    up.setPrice(Double.parseDouble(sc.nextLine()));

                    System.out.print("Tồn mới: ");
                    up.setStock(Integer.parseInt(sc.nextLine()));

                    foodService.update(user, up);
                    break;

                case 4:
                    System.out.print("ID: ");
                    int id = Integer.parseInt(sc.nextLine());

                    System.out.print("Xác nhận xóa (Y/N): ");
                    String confirm = sc.nextLine();

                    foodService.delete(user, id, confirm);
                    break;

                case 0:
                    return;
            }
        }
    }
}
