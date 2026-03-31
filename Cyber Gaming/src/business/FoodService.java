package business;

import Utils.DBConnection;
import dao.FoodDAO;
import entity.Food;
import entity.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;

public class FoodService {
    private FoodDAO foodDAO = new FoodDAO();

    private boolean isAdmin(User user) {
        return user.getRole().equals("ADMIN");
    }


    public void viewAll(User user) {
        if (!isAdmin(user)) {
            System.out.println("Không có quyền");
            return;
        }

        var list = foodDAO.findAll();

        System.out.println("\n===== DANH MỤC DỊCH VỤ =====");
        System.out.printf("%-5s %-15s %-25s %-10s %-8s\n",
                "ID", "Tên", "Mô tả", "Giá", "Tồn");

        for (Food f : list) {
            System.out.printf("%-5d %-15s %-25s %-10.0f %-8d\n", f.getId(), f.getName(), f.getDescription(), f.getPrice(), f.getStock());
        }
    }


    public void add(User user, Food f) {
        if (!isAdmin(user)) {
            System.out.println("Không có quyền");
            return;
        }

        if (f.getName().isEmpty() || f.getPrice() <= 0) {
            System.out.println("Dữ liệu không hợp lệ");
            return;
        }

        if (foodDAO.existsById(f.getId())) {
            System.out.println("ID đã tồn tại");
            return;
        }

        if (foodDAO.insert(f)) {
            System.out.println("Thêm dịch vụ thành công");
        } else {
            System.out.println("Thêm thất bại");
        }
    }

    public void update(User user, Food f) {
        if (!isAdmin(user)) {
            System.out.println("Không có quyền");
            return;
        }

        Food old = foodDAO.findById(f.getId());

        if (old == null) {
            System.out.println("ID không tồn tại");
            return;
        }

        System.out.println("Thông tin cũ:");
        System.out.println(old.getName() + " | Giá: " + old.getPrice() + " | Tồn: " + old.getStock());

        old.setPrice(f.getPrice());
        old.setStock(f.getStock());

        if (foodDAO.update(old)) {
            System.out.println("Cập nhật thành công");
        } else {
            System.out.println("Cập nhật thất bại");
        }
    }

    public void delete(User user, int id, String confirm) {
        if (!isAdmin(user)) {
            System.out.println("Không có quyền");
            return;
        }

        if (!foodDAO.existsById(id)) {
            System.out.println("ID không tồn tại");
            return;
        }

        if (!confirm.equalsIgnoreCase("Y")) {
            System.out.println("Đã hủy xóa");
            return;
        }

        if (foodDAO.delete(id)) {
            System.out.println("Xóa thành công");
        } else {
            System.out.println("Xóa thất bại");
        }
    }

    public List<Food> getAll() {
        return foodDAO.findAll();
    }

    public void showMenu() {
        List<Food> list = foodDAO.findAll();

        System.out.println("\n===== MENU =====");
        System.out.printf("%-5s %-15s %-20s %-10s\n", "ID", "Tên", "Mô tả", "Giá");

        for (Food f : list) {
            System.out.printf("%-5d %-15s %-20s %-10.0f\n", f.getId(), f.getName(), f.getDescription(), f.getPrice());
        }
    }
}