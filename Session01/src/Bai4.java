import java.io.IOException;

public class Bai4 {
    // Method C
    // Báo trước có thể làm lỗi
    public static void saveToFile() throws IOException {
        throw new IOException("Lỗi C"); // Lỗi thật rồi
    }

    // Method B
    // C làm lỗi phải nói với A
    public static void processUserData() throws IOException {
        saveToFile();
    }

    // Main A
    public static void main(String[] args) {
        try {
            processUserData(); // B báo với A
        } catch (IOException e) {
            System.out.println("Đã xử lý lỗi: " + e.getMessage()); // A xử lý lỗi xong
        } finally {
            System.out.println("Kết thúc A");
        }
    }
}
