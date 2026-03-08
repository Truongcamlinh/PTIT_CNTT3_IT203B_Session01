package Bai06;

import java.io.IOException;

public class UserService {
    public static void saveToFile(User user) throws IOException {
        System.out.println("Đang lưu dữ liệu vào file...");
        throw new IOException("Không thể ghi dữ liệu xuống file!");
    }

    public static void processUser(User user) throws IOException {
        if (user != null && user.getName() != null) {
            System.out.println("Xử lý người dùng: " + user.getName());
        } else {
            System.out.println("Thông tin người dùng không hợp lệ.");
            return;
        }

        saveToFile(user);
    }
}
