package business;

import dao.UserDAO;
import entity.User;

public class UserService {
    private UserDAO userDAO = new UserDAO();

    private String hashPassword(String password) {
        int hash = 7;
        for (int i = 0; i < password.length(); i++) {
            hash = hash * 31 + password.charAt(i);
        }
        return String.valueOf(hash);
    }

    public boolean register(User user) {
        if (user.getUsername() == null || user.getUsername().isEmpty()) {
            System.out.println("Username không được rỗng");
            return false;
        }

        if (user.getPassword() == null || user.getPassword().length() < 6) {
            System.out.println("Mật khẩu phải >= 6 ký tự");
            return false;
        }

        if (userDAO.findByUsername(user.getUsername()) != null) {
            System.out.println("Username đã tồn tại");
            return false;
        }

        user.setPassword(hashPassword(user.getPassword()));

        return userDAO.register(user);
    }

    public User login(String username, String password) {
        if (username == null || password == null) {
            return null;
        }

        String hashed = hashPassword(password);

        return userDAO.login(username, hashed);
    }

    public boolean createStaff(User currentUser, User staff) {
        if (!currentUser.getRole().equals("ADMIN")) {
            System.out.println("Không có quyền");
            return false;
        }

        if (staff.getPassword().length() < 6) {
            System.out.println("Mật khẩu phải >= 6 ký tự");
            return false;
        }

        staff.setRole("STAFF");

        staff.setPassword(hashPassword(staff.getPassword()));

        return userDAO.register(staff);
    }
}