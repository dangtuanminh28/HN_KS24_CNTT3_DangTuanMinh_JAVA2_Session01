import java.util.Scanner;

public class Bai3 {
    public static void setAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Tuổi ko thể âm");
        } else {
            System.out.println("Tuổi: " + age);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int age = 0;
        try {
            System.out.println("Nhập tuổi của bạn: ");
            age = Integer.parseInt(sc.nextLine());
            setAge(age);
        } catch (IllegalArgumentException e) {
            System.err.println("Lỗi: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}
