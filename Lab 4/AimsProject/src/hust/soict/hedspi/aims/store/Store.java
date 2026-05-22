package hust.soict.hedspi.aims.store;
import java.util.ArrayList;
import hust.soict.hedspi.aims.media.Media;

public class Store {
    private ArrayList<Media> itemsInStore = new ArrayList<Media>();

    // Hàm hỗ trợ cho Aims (Phần 13)
    public ArrayList<Media> getItemsInStore() { 
        return itemsInStore; 
    }

    public void addMedia(Media media) {
        if (!itemsInStore.contains(media)) {
            itemsInStore.add(media);
            System.out.println("Đã thêm '" + media.getTitle() + "' vào cửa hàng.");
        } else {
            System.out.println("Sản phẩm '" + media.getTitle() + "' đã có sẵn trong cửa hàng!");
        }
    }

    public void removeMedia(Media media) {
        if (itemsInStore.contains(media)) {
            itemsInStore.remove(media);
            System.out.println("Đã xóa '" + media.getTitle() + "' khỏi cửa hàng.");
        } else {
            System.out.println("Không tìm thấy sản phẩm '" + media.getTitle() + "' trong cửa hàng.");
        }
    }

    public void printStore() {
        System.out.println("***********************STORE***********************");
        if (itemsInStore.size() == 0) {
            System.out.println("Cửa hàng hiện đang trống.");
        } else {
            for (int i = 0; i < itemsInStore.size(); i++) {
                System.out.println((i + 1) + ". " + itemsInStore.get(i).toString());
            }
        }
        System.out.println("***************************************************");
    }
}