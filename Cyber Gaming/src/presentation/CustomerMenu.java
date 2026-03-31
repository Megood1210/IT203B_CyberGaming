package presentation;

import business.BookingService;
import business.FoodService;
import business.OrderService;
import business.PCService;
import entity.User;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class CustomerMenu {
    private static Scanner sc = new Scanner(System.in);
    private static PCService pcService = new PCService();
    private static BookingService bookingService = new BookingService();
    private static FoodService foodService = new FoodService();
    private static OrderService orderService = new OrderService();

    public static void show(User user) {
        while (true) {
            System.out.println("\n===== CUSTOMER MENU =====");
            System.out.println("1. Đặt máy + gọi món");
            System.out.println("2. Xem trạng thái đơn hàng");
            System.out.println("0. Đăng xuất");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    System.out.print("Chọn khu vực (STANDARD/VIP/STREAM): ");
                    String area = sc.nextLine();

                    int bookingId;

                    while (true) {
                        pcService.showAvailableByArea(area);

                        System.out.print("Chọn PC ID: ");
                        int pcId = Integer.parseInt(sc.nextLine());

                        System.out.print("Start (yyyy-MM-dd HH:mm): ");
                        String start = sc.nextLine();

                        System.out.print("End: ");
                        String end = sc.nextLine();

                        bookingId = bookingService.createBooking(user, pcId, start, end);

                        if (bookingId != -1) {
                            break;
                        }
                    }

                    foodService.showMenu();

                    Map<Integer, Integer> items = new HashMap<>();

                    while (true) {
                        System.out.print("Nhập Food ID (0 để dừng): ");
                        int foodId = Integer.parseInt(sc.nextLine());
                        if (foodId == 0) break;

                        System.out.print("Số lượng: ");
                        int qty = Integer.parseInt(sc.nextLine());

                        items.put(foodId, qty);
                    }

                    orderService.createOrder(bookingId, items);
                    break;
                case 2:
                    bookingService.viewByUser(user.getId());
                    break;
                case 0:
                    return;
            }
        }
    }
}