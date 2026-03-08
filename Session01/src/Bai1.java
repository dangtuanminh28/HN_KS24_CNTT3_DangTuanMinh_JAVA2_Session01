import java.util.Scanner;

public class Bai1 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int number = 0;
        try {
            System.out.println("Nhập số bất kỳ: ");
            String input = sc.nextLine();
            number = Integer.parseInt(input);

        } catch (NumberFormatException e) {
            System.err.println("Lỗi số ko hợp lệ");
        } finally {
            System.out.println("Thực hiện dọn dẹp tài nguyên trong finally...");
            if (sc != null) {
               sc.close();
            }
        }
    }
}
