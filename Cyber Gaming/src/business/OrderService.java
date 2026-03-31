package business;

import dao.BookingDAO;
import dao.FoodDAO;
import dao.OrderDAO;
import dao.OrderItemDAO;
import entity.Booking;
import entity.Food;
import entity.Order;
import entity.OrderItem;

import java.util.List;
import java.util.Map;

public class OrderService {
    private OrderDAO orderDAO = new OrderDAO();
    private OrderItemDAO orderItemDAO = new OrderItemDAO();
    private FoodDAO foodDAO = new FoodDAO();
    private BookingDAO bookingDAO = new BookingDAO();

    public void createOrder(int bookingId, Map<Integer, Integer> items) {
        Order order = new Order();
        order.setBookingId(bookingId);
        order.setStatus("PENDING");

        int orderId = orderDAO.insert(order);

        double total = 0;

        for (Map.Entry<Integer, Integer> entry : items.entrySet()) {
            int foodId = entry.getKey();
            int qty = entry.getValue();

            Food f = foodDAO.findById(foodId);

            if (f == null || f.getStock() < qty) {
                System.out.println("Món lỗi hoặc không đủ hàng");
                continue;
            }

            OrderItem item = new OrderItem();
            item.setOrderId(orderId);
            item.setFoodId(foodId);
            item.setQuantity(qty);
            item.setPrice(f.getPrice());

            orderItemDAO.insert(item);

            total += f.getPrice() * qty;

            f.setStock(f.getStock() - qty);
            foodDAO.update(f);
        }

        orderDAO.updateTotal(orderId, total);

        Booking b = bookingDAO.findById(bookingId);

        double pcCost = 0;
        if (b != null) {
            pcCost = b.getTotalAmount();
        }

        double finalTotal = pcCost + total;

        System.out.println("Gọi món thành công (Chờ xác nhận)");
        System.out.println("iền máy: " + pcCost);
        System.out.println("Tiền đồ ăn: " + total);
        System.out.println("Tổng tiền dự kiến: " + finalTotal);
    }

    public void viewAll() {
        List<Order> list = orderDAO.findAll();

        System.out.println("\n===== ORDERS =====");
        for (Order o : list) {
            System.out.println("ID: " + o.getId() + " | Booking: " + o.getBookingId() + " | Status: " + o.getStatus());
        }
    }

    public void updateStatus(int id, String newStatus) {
        Order o = orderDAO.findById(id);

        if (o == null) {
            System.out.println("Không tìm thấy order");
            return;
        }

        String current = o.getStatus();

        if (current.equals("PENDING") && newStatus.equals("PREPARING") || current.equals("PREPARING") && newStatus.equals("DONE")) {
            orderDAO.updateStatus(id, newStatus);
            System.out.println("Update order thành công");
        } else {
            System.out.println("Sai luồng trạng thái");
        }
    }

    public void viewPending() {
        List<Order> list = orderDAO.findPending();

        System.out.println("\n===== ORDER CHỜ XỬ LÝ =====");

        for (Order o : list) {
            System.out.println("ID: " + o.getId() + " | Booking: " + o.getBookingId() + " | Status: " + o.getStatus());
        }
    }
}