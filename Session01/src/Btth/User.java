package Btth;

import java.io.FileNotFoundException;
import java.util.Scanner;

// Lỗi tuổi không hợp lệ
class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}

// Lỗi định dạng email
class InvalidEmailException extends Exception {
    public InvalidEmailException(String message) {
        super(message);
    }
}

public class User {

    // Phương thức kiểm tra nghiệp vụ và ném lỗi
    public static void registerUser(String name, String ageInput, String email)
            throws InvalidAgeException, InvalidEmailException {

        int age;

        // 1. Kiểm tra định dạng số (Unchecked Exception)
        try {
            age = Integer.parseInt(ageInput);
        } catch (NumberFormatException e) {
            // Ném lại một thông báo rõ ràng hơn
            throw new NumberFormatException("Tuổi phải là một con số!");
        }

        // 2. Kiểm tra quy tắc tuổi (Custom Exception)
        if (age < 18) {
            throw new InvalidAgeException("Lỗi nghiệp vụ: Tuổi không đủ để đăng ký hệ thống.");
        }

        // 3. Kiểm tra định dạng email (Custom Exception)
        if (!email.matches("^[\\\\w.-]+@[\\\\w.-]+\\\\.[a-z]{2,6}$")) {
            throw new InvalidEmailException("Lỗi nghiệp vụ: Email không hợp lệ (thiếu ký tự @).");
        }

        System.out.println(">>> Kiểm tra thông tin cho " + name + " thành công!");
    }

    // Phương thức giả lập lỗi hệ thống (Checked Exception)
    public static void saveUserToFile(String userData) throws FileNotFoundException {
        // Giả lập tình huống không tìm thấy file lưu trữ
        boolean fileExists = false;
        if (!fileExists) {
            throw new FileNotFoundException("Lỗi hệ thống: Không tìm thấy file lưu trữ 'database.txt'.");
        }
        System.out.println("Dữ liệu đã được lưu vào file.");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("--- HỆ THỐNG ĐĂNG KÝ NGƯỜI DÙNG ---");

            System.out.print("Nhập tên: ");
            String name = sc.nextLine();

            System.out.print("Nhập tuổi: ");
            String ageStr = sc.nextLine();

            System.out.print("Nhập email: ");
            String email = sc.nextLine();

            // Gọi các phương thức "nguy hiểm"
            registerUser(name, ageStr, email);
            saveUserToFile(name + "|" + ageStr + "|" + email);

            System.out.println("Chúc mừng! Đăng ký hoàn tất thành công.");

        } catch (NumberFormatException e) {
            System.err.println("Thông báo: " + e.getMessage());
        } catch (InvalidAgeException e) {
            System.err.println(e.getMessage());
        } catch (InvalidEmailException e) {
            System.err.println(e.getMessage());
        } catch (FileNotFoundException e) {
            System.err.println(e.getMessage());
        } finally {
            // Luôn luôn chạy dù có lỗi hay không
            System.out.println("------------------------------------");
            System.out.println("Hoàn tất luồng xử lý đăng ký.");
            if (sc != null) {
                sc.close();
                System.out.println("(Đã đóng Scanner an toàn)");
            }
        }
    }
}