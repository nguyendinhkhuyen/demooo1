package bt2hashset;

/**
 * File: Main.java
 * Mô tả: Chương trình chính - kiểm tra và demo các chức năng của TagManager
 *
 * Cấu trúc project:
 *   Tag.java        -> Lớp từ khóa (Model)
 *   TagManager.java -> Lớp quản lý (Logic)
 *   Main.java       -> Chương trình chính (Demo/Test)
 */
public class Main {
    public static void main(String[] args) {

        System.out.println("=== QUẢN LÝ TỪ KHÓA (TAGS) BẰNG HASHSET ===\n");

        // Tạo TagManager cho một bài viết
        TagManager manager = new TagManager("Hướng dẫn lập trình Java cơ bản");

        // --- 1. THÊM TỪ KHÓA ---
        System.out.println("--- 1. THÊM TỪ KHÓA ---");
        manager.addTag("java");
        manager.addTag("lập trình");
        manager.addTag("cơ bản");
        manager.addTag("hashset");
        manager.addTag("java");        // Thử thêm trùng -> bị từ chối
        manager.addTag("LẬP TRÌNH");  // Thử thêm với chữ hoa -> bị từ chối (đã chuẩn hóa)

        // Hiển thị sau khi thêm
        manager.displayAllTags();

        // --- 2. KIỂM TRA TỪ KHÓA ---
        System.out.println("--- 2. KIỂM TRA TỪ KHÓA ---");
        String[] tagsToCheck = {"java", "python", "hashset", "C++"};
        for (String tag : tagsToCheck) {
            boolean exists = manager.containsTag(tag);
            System.out.println("   Từ khóa '" + tag + "': " + (exists ? "✅ Tồn tại" : "❌ Không tồn tại"));
        }
        System.out.println();

        // --- 3. XÓA TỪ KHÓA ---
        System.out.println("--- 3. XÓA TỪ KHÓA ---");
        manager.removeTag("cơ bản");   // Xóa từ khóa tồn tại
        manager.removeTag("python");   // Xóa từ khóa không tồn tại

        // Hiển thị sau khi xóa
        manager.displayAllTags();

        // --- 4. HIỂN THỊ TẤT CẢ ---
        System.out.println("--- 4. TỔNG KẾT ---");
        System.out.println("   Tổng số từ khóa còn lại: " + manager.getTagCount());
        System.out.println("\n✔ Chương trình kết thúc!");
    }
}