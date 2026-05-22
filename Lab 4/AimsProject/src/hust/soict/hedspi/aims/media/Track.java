package hust.soict.hedspi.aims.media;

public class Track implements Playable {
    private String title;
    private int length;

    public Track(String title, int length) {
        this.title = title;
        this.length = length;
    }

    public String getTitle() { return title; }
    public int getLength() { return length; }

    // --- Phương thức play ---
    @Override
    public void play() {
        if (this.getLength() > 0) {
            System.out.println("Playing track: " + this.getTitle());
            System.out.println("Track length: " + this.getLength());
        } else {
            System.out.println("Cannot play track: " + this.getTitle() + " (Length is 0 or less)");
        }
    }

    // --- Phương thức equals ---
    @Override
    public boolean equals(Object obj) {
        // Kiểm tra nếu trỏ cùng vào một vùng nhớ
        if (this == obj) return true;
        
        // Kiểm tra null và kiểu đối tượng
        if (obj == null || !(obj instanceof Track)) return false;
        
        // Ép kiểu an toàn
        Track track = (Track) obj;
        
        // So sánh cả tiêu đề và độ dài
        if (this.title != null && track.getTitle() != null) {
            return this.title.equalsIgnoreCase(track.getTitle()) && this.length == track.getLength();
        }
        return false;
    }
}