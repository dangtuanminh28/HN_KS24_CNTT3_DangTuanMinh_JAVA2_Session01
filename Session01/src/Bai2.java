import java.util.Scanner;

public class Bai2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numberHuman = 0;
        int numberClan = 0;
        int avg = 0;

        try {
            System.out.print("Nhập tổng số người dùng: ");
            numberHuman = Integer.parseInt(sc.nextLine());

            System.out.print("Nhập số lượng nhóm: ");
            numberClan = Integer.parseInt(sc.nextLine());

            avg = numberHuman / numberClan;
            System.out.println("Mỗi nhóm có: " + avg + " người.");

        } catch (NumberFormatException e) {
            System.err.println("Lỗi số ko hợp lệ");
        } catch (ArithmeticException e) {
            System.err.println("Không thể chia cho 0!");
        } finally {
            System.out.println("Thực hiện dọn dẹp tài nguyên trong finally...");
            if (sc != null) {
                sc.close();
            }
        }
    }
}