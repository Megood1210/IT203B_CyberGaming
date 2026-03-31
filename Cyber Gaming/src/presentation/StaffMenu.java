package presentation;

import business.BookingService;
import business.OrderService;

import java.util.Scanner;

public class StaffMenu {
    static Scanner sc = new Scanner(System.in);
    static BookingService bookingService = new BookingService();
    static OrderService orderService = new OrderService();

    public static void show() {
        while (true) {
            System.out.println("\n===== STAFF MENU =====");
            System.out.println("1. Xem booking chờ");
            System.out.println("2. Cập nhật booking");
            System.out.println("3. Xem order chờ");
            System.out.println("4. Cập nhật order");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    bookingService.viewPending();
                    break;

                case 2:
                    System.out.print("Booking ID: ");
                    int bId = Integer.parseInt(sc.nextLine());

                    System.out.print("Status (CONFIRMED/SERVING/COMPLETED): ");
                    String bStatus = sc.nextLine();

                    bookingService.updateStatus(bId, bStatus);
                    break;

                case 3:
                    orderService.viewPending();
                    break;

                case 4:
                    System.out.print("Order ID: ");
                    int oId = Integer.parseInt(sc.nextLine());

                    System.out.print("Status: ");
                    String oStatus = sc.nextLine();

                    orderService.updateStatus(oId, oStatus);
                    break;

                case 0:
                    return;
            }
        }
    }
}