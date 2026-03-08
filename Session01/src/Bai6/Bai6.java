package Bai6;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

// Custom Exception cho nghiệp vụ
class InvalidAgeException extends Exception {
    public InvalidAgeException(String msg) {
        super(msg);
    }
}

public class Bai6 {
    // Cơ chế ghi Log giả lập
    private static void logError(String message) {
        String timestamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
        System.err.println("[ERROR] " + timestamp + " - " + message);
    }

    // Lập trình phòng ngừa
    public static void printUpperCaseName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            System.out.println("Tên người dùng: " + name.toUpperCase());
        } else {
            System.out.println("Tên người dùng: (Chưa xác định)");
        }
    }

    // Xử lý nghiệp vụ với Custom Exception
    public static void validateAge(int age) throws InvalidAgeException {
        if (age < 0) {
            throw new InvalidAgeException("Tuổi ko đc âm");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = null;
        int age = 0;
        int totalUsers = 100;

        try {
            // Nhập liệu và phòng ngừa lỗi định dạng
            System.out.print("Nhập tên của bạn: ");
            name = sc.nextLine();

            printUpperCaseName(name);

            System.out.print("Nhập tuổi: ");
            String ageInput = sc.nextLine();

            // Kiểm tra format trước khi parse
            if (ageInput.matches("\\d+")) {
                age = Integer.parseInt(ageInput);
            } else {
                throw new NumberFormatException("Định dạng tuổi không phải là số.");
            }

            // Kiểm tra nghiệp vụ
            validateAge(age);

            // Phép chia nhóm
            System.out.print("Nhập số nhóm muốn chia: ");
            int groups = Integer.parseInt(sc.nextLine());

            if (groups != 0) {
                System.out.println("Trung bình mỗi nhóm: " + (totalUsers / groups) + " người.");
            } else {
                logError("Người dùng cố tình chia cho 0.");
                System.out.println("Không thể chia nhóm thành 0.");
            }

        } catch (NumberFormatException e) {
            logError("Lỗi nhập liệu: " + e.getMessage());
        } catch (InvalidAgeException e) {
            logError("Lỗi nghiệp vụ: " + e.getMessage());
        } catch (Exception e) {
            // Chốt chặn cuối cùng cho các lỗi không lường trước được
            logError("Lỗi hệ thống không xác định: " + e.toString());
        } finally {
            if (sc != null) {
                sc.close();
                System.out.println("[INFO] Tài nguyên Scanner đã được giải phóng.");
            }
        }
    }
}