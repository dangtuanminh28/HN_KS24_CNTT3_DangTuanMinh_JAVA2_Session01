import java.util.Scanner;

class InvalidAgeException extends Exception {
    public InvalidAgeException(String msg) {
        super(msg);
    }
}

public class Bai5 {
    public static void setAge(int age) throws InvalidAgeException {
        if (age < 0) {
            throw new InvalidAgeException("Tuổi ko thể âm");
        }
        System.out.println("Tuổi: " + age);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.println("Nhập tuổi của bạn: ");
            int inputAge = Integer.parseInt(sc.nextLine());
            setAge(inputAge);
        } catch (InvalidAgeException e) {
            System.err.println("Lỗi: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.err.println("Lỗi: vui lòng nhập số");
        } finally {
            sc.close();
        }
    }
}
