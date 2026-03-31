package business;

import dao.BookingDAO;
import dao.PCDAO;
import entity.Booking;
import entity.PC;
import entity.User;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class BookingService {
    BookingDAO bookingDAO = new BookingDAO();
    PCDAO pcDAO = new PCDAO();

    public int createBooking(User user, int pcId, String start, String end) {
        if (!validateTime(start, end)) {
            System.out.println("Sai thời gian");
            return -1;
        }

        if (!bookingDAO.isAvailable(pcId, start, end)) {
            System.out.println("Máy đã có người đặt");
            return -1;
        }

        Booking b = new Booking();
        b.setUserId(user.getId());
        b.setPcId(pcId);
        b.setStartTime(start);
        b.setEndTime(end);
        b.setStatus("PENDING");

        LocalDateTime s = LocalDateTime.parse(start.replace(" ", "T"));
        LocalDateTime e = LocalDateTime.parse(end.replace(" ", "T"));

        double hours = Duration.between(s, e).toMinutes() / 60.0;

        PC pc = pcDAO.findById(pcId);
        double pcCost = hours * pc.getPricePerHour();

        b.setTotalAmount(pcCost);

        int bookingId = bookingDAO.insert(b);

        return bookingId;
    }

    public void viewAll() {
        List<Booking> list = bookingDAO.findAll();

        System.out.println("\n===== BOOKINGS =====");
        System.out.printf("%-5s %-5s %-5s %-10s %-10s\n", "ID", "User", "PC", "Status", "Total");

        for (Booking b : list) {
            System.out.printf("%-5d %-5d %-5d %-10s %-10.0f\n", b.getId(), b.getUserId(), b.getPcId(), b.getStatus(), b.getTotalAmount());
        }
    }

    public void updateStatus(int id, String newStatus) {
        Booking b = bookingDAO.findById(id);

        if (b == null) {
            System.out.println("Không tìm thấy booking");
            return;
        }

        String current = b.getStatus();

        if (current.equals("PENDING") && newStatus.equals("CONFIRMED") || current.equals("CONFIRMED") && newStatus.equals("SERVING") || current.equals("SERVING") && newStatus.equals("COMPLETED")) {
            bookingDAO.updateStatus(id, newStatus);
            System.out.println("Cập nhật thành công");

        } else {
            System.out.println("Sai luồng trạng thái");
        }
    }

    public void viewByUser(int userId) {
        List<Booking> list = bookingDAO.findByUser(userId);

        System.out.println("\n===== ĐƠN CỦA BẠN =====");

        for (Booking b : list) {
            System.out.println("Booking ID: " + b.getId() + " | Status: " + b.getStatus() + " | Total: " + b.getTotalAmount());
        }
    }

    public void viewPending() {
        List<Booking> list = bookingDAO.findPending();

        System.out.println("\n===== BOOKING CHỜ XỬ LÝ =====");

        for (Booking b : list) {
            System.out.println("ID: " + b.getId() + " | User: " + b.getUserId() + " | PC: " + b.getPcId() + " | Status: " + b.getStatus());
        }
    }

    private boolean validateTime(String start, String end) {
        try {
            LocalDateTime s = LocalDateTime.parse(start.replace(" ", "T"));
            LocalDateTime e = LocalDateTime.parse(end.replace(" ", "T"));

            if (!s.isBefore(e)) {
                System.out.println("Thời gian bắt đầu phải trước thời gian kết thúc");
                return false;
            }

            LocalDate today = LocalDate.now();
            if (!s.toLocalDate().equals(today)) {
                System.out.println("Chỉ được đặt trong ngày hôm nay");
                return false;
            }

            long minutes = Duration.between(s, e).toMinutes();
            if (minutes < 30) {
                System.out.println("Thời gian đặt tối thiểu là 30 phút");
                return false;
            }

            return true;

        } catch (Exception ex) {
            System.out.println("Sai định dạng thời gian (yyyy-MM-dd HH:mm)");
            return false;
        }
    }
}