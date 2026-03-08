package Bai06;

import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.print("Nhập tên người dùng: ");
            String name = scanner.nextLine();
            User user = new User(name);
            System.out.print("Nhập năm sinh: ");
            String input = scanner.nextLine();
            int year = Integer.parseInt(input);
            int currentYear = 2026;
            int age = currentYear - year;
            user.setAge(age);
            System.out.println("Tuổi: " + user.getAge());
            System.out.print("Nhập tổng số người: ");
            int total = scanner.nextInt();
            System.out.print("Nhập số nhóm: ");
            int groups = scanner.nextInt();
            if (groups == 0) {
                System.out.println("Không thể chia cho 0!");
            } else {
                System.out.println("Mỗi nhóm có: " + (total / groups));
            }
            UserService.processUser(user);
        }
        catch (NumberFormatException e) {
            Logger.logError("Dữ liệu nhập không phải số.");
        }
        catch (InvalidAgeException e) {
            Logger.logError(e.getMessage());
        }
        catch (IOException e) {
            Logger.logError("Lỗi ghi file: " + e.getMessage());
        }
        finally {
            scanner.close();
            System.out.println("Thực hiện dọn dẹp tài nguyên...");
        }
        System.out.println("Chương trình kết thúc an toàn.");
    }
}