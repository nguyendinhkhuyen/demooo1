/**
 * File: TagManager.java
 * Mô tả: Lớp quản lý danh sách từ khóa của một bài viết
 *        Sử dụng HashSet để đảm bảo không có từ khóa trùng lặp
 */
import java.util.HashSet;
import java.util.Set;

public class TagManager {
    // HashSet lưu trữ các từ khóa - không cho phép trùng lặp
    private Set<Tag> tags;
    private String postTitle; // Tên bài viết

    public TagManager(String postTitle) {
        this.postTitle = postTitle;
        this.tags = new HashSet<>();
    }

    /**
     * Thêm một từ khóa vào danh sách (nếu chưa tồn tại)
     * @param tagName tên từ khóa cần thêm
     */
    public void addTag(String tagName) {
        Tag newTag = new Tag(tagName);
        boolean added = tags.add(newTag); // HashSet.add() trả về false nếu đã tồn tại
        if (added) {
            System.out.println("✅ Đã thêm từ khóa: " + newTag);
        } else {
            System.out.println("⚠️  Từ khóa '" + tagName + "' đã tồn tại, không thêm lại.");
        }
    }

    /**
     * Xóa một từ khóa khỏi danh sách (nếu tồn tại)
     * @param tagName tên từ khóa cần xóa
     */
    public void removeTag(String tagName) {
        Tag tagToRemove = new Tag(tagName);
        boolean removed = tags.remove(tagToRemove);
        if (removed) {
            System.out.println("🗑️  Đã xóa từ khóa: #" + tagName);
        } else {
            System.out.println("❌ Từ khóa '" + tagName + "' không tồn tại trong danh sách.");
        }
    }

    /**
     * Kiểm tra xem từ khóa có tồn tại không
     * @param tagName tên từ khóa cần kiểm tra
     * @return true nếu tồn tại, false nếu không
     */
    public boolean containsTag(String tagName) {
        Tag tagToCheck = new Tag(tagName);
        return tags.contains(tagToCheck);
    }

    /**
     * Hiển thị tất cả các từ khóa hiện tại
     */
    public void displayAllTags() {
        System.out.println("\n📋 Danh sách từ khóa của bài viết: \"" + postTitle + "\"");
        if (tags.isEmpty()) {
            System.out.println("   (Chưa có từ khóa nào)");
        } else {
            System.out.println("   Số lượng: " + tags.size() + " từ khóa");
            System.out.print("   ");
            for (Tag tag : tags) {
                System.out.print(tag + "  ");
            }
            System.out.println();
        }
        System.out.println();
    }

    // Getter
    public int getTagCount() {
        return tags.size();
    }
}