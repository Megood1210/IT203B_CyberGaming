package business;

import dao.PCDAO;
import entity.PC;
import entity.User;

import java.util.List;

public class PCService {
    private PCDAO pcDAO = new PCDAO();

    private boolean isAdmin(User user) {
        return user.getRole().equals("ADMIN");
    }

    public void viewAll(User user) {
        if (!isAdmin(user)) {
            System.out.println("Không có quyền!");
            return;
        }

        var list = pcDAO.findAll();

        System.out.println("\n===== DANH SÁCH PC =====");
        System.out.printf("%-5s %-10s %-10s %-20s %-10s\n", "ID", "Tên", "Khu vực", "Cấu hình", "Trạng thái");

        for (PC pc : list) {
            System.out.printf("%-5d %-10s %-10s %-20s %-10s\n", pc.getId(),pc.getName(),pc.getArea(),pc.getConfig(),pc.getStatus());
        }
    }

    public void addPC(User user, PC pc) {
        if (!isAdmin(user)) {
            System.out.println("Không có quyền");
            return;
        }

        if (!pc.getArea().equals("STANDARD") &&
                !pc.getArea().equals("VIP") &&
                !pc.getArea().equals("STREAM")) {
            System.out.println("Khu vực không hợp lệ");
            return;
        }

        if (pc.getName().isEmpty() || pc.getArea().isEmpty()) {
            System.out.println("Không được để trống thông tin");
            return;
        }

        if (pcDAO.findById(pc.getId()) != null) {
            System.out.println("ID đã tồn tại");
            return;
        }

        if (pcDAO.insert(pc)) {
            System.out.println("Thêm PC thành công");
        } else {
            System.out.println("Thêm thất bại");
        }
    }

    public void updatePC(User user, PC pc) {
        if (!isAdmin(user)) {
            System.out.println("Không có quyền");
            return;
        }

        PC old = pcDAO.findById(pc.getId());

        if (old == null) {
            System.out.println("Không tìm thấy PC");
            return;
        }

        System.out.println("Thông tin cũ:");
        System.out.println(old.getName() + " | " + old.getArea());

        if (pcDAO.update(pc)) {
            System.out.println("Cập nhật thành công");
        } else {
            System.out.println("Cập nhật thất bại");
        }
    }

    public void deletePC(User user, int id, String confirm) {
        if (!isAdmin(user)) {
            System.out.println("Không có quyền");
            return;
        }

        if (!confirm.equalsIgnoreCase("Y")) {
            System.out.println("Đã hủy xóa");
            return;
        }

        if (pcDAO.delete(id)) {
            System.out.println("Xóa thành công");
        } else {
            System.out.println("Xóa thất bại");
        }
    }

    public void showAvailableByArea(String area) {
        List<PC> list = pcDAO.findAvailableByArea(area);

        if (list.isEmpty()) {
            System.out.println("Không có máy trống");
            return;
        }

        System.out.println("\n===== MÁY TRỐNG =====");
        System.out.printf("%-5s %-10s %-10s %-15s\n", "ID", "Tên", "Khu vực", "Cấu hình");

        for (PC pc : list) {
            System.out.printf("%-5d %-10s %-10s %-15s\n", pc.getId(), pc.getName(), pc.getArea(), pc.getConfig());
        }
    }
}