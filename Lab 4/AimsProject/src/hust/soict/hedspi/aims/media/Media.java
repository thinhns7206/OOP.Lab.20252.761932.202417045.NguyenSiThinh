package hust.soict.hedspi.aims.media;

import java.util.Comparator;

public abstract class Media {
    // 1. Các thuộc tính thông thường (Instance fields)
    private int id;
    private String title;
    private String category;
    private float cost;

    // 2. THÊM HAI THUỘC TÍNH SẮP XẾP TẠI ĐÂY (Static final attributes)
    public static final Comparator<Media> COMPARE_BY_TITLE_COST = new MediaComparatorByTitleCost();
    public static final Comparator<Media> COMPARE_BY_COST_TITLE = new MediaComparatorByCostTitle();

    // --- Các phương thức Getter và Setter ---
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public float getCost() { return cost; }
    public void setCost(float cost) { this.cost = cost; }

    // --- Phương thức equals để so sánh trùng lặp ---
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || !(obj instanceof Media)) return false;
        
        Media media = (Media) obj;
        
        if (this.title != null && media.getTitle() != null) {
            return this.title.equalsIgnoreCase(media.getTitle());
        }
        return false;
    }
}