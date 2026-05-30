package bt2hashset;

/**
 * File: Tag.java
 * Mô tả: Lớp đại diện cho một từ khóa (tag)
 */
public class Tag {
    private String name;

    public Tag(String name) {
        this.name = name.toLowerCase().trim(); // chuẩn hóa tên tag
    }

    public String getName() {
        return name;
    }

    // Ghi đè equals và hashCode để HashSet so sánh đúng
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Tag)) return false;
        Tag other = (Tag) obj;
        return this.name.equals(other.name);
    }

    @Override
    public int hashCode() {
        return name.hashCode();
    }

    @Override
    public String toString() {
        return "#" + name;
    }
}