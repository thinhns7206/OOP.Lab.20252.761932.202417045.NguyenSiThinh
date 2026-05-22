package hust.soict.hedspi.aims;
import hust.soict.hedspi.aims.cart.Cart;
import hust.soict.hedspi.aims.media.*;
import hust.soict.hedspi.aims.store.Store;
import java.util.Collections;
import java.util.Scanner;

public class Aims {
    private static Store store = new Store();
    private static Cart cart = new Cart();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Dữ liệu mẫu khởi tạo cửa hàng
        store.addMedia(new DigitalVideoDisc("The Lion King", "Animation", "Roger Allers", 87, 19.95f));
        store.addMedia(new DigitalVideoDisc("Star Wars", "Science Fiction", "George Lucas", 124, 24.95f));
        store.addMedia(new CompactDisc("Music Hits", "Music", 15.5f, "Various", "Artist"));
        store.addMedia(new Book("Harry Potter", "Fantasy", 20.0f));

        int choice = -1;
        while (choice != 0) {
            showMenu();
            choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice) {
                case 1: viewStore(); break;
                case 2: updateStore(); break;
                case 3: seeCurrentCart(); break;
                case 0: System.out.println("Cảm ơn bạn đã sử dụng AIMS!"); break;
                default: System.out.println("Lựa chọn không hợp lệ! Vui lòng chọn lại.");
            }
        }
    }

    public static void showMenu() {
        System.out.println("\nAIMS: ");
        System.out.println("--------------------------------");
        System.out.println("1. View store");
        System.out.println("2. Update store");
        System.out.println("3. See current cart");
        System.out.println("0. Exit");
        System.out.println("--------------------------------");
        System.out.print("Please choose a number: 0-1-2-3: ");
    }

    public static void viewStore() {
        int choice = -1;
        while (choice != 0) {
            store.printStore();
            storeMenu();
            choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice) {
                case 1:
                    System.out.print("Nhập tiêu đề Media muốn xem: ");
                    Media m = findMediaInStore(scanner.nextLine());
                    if (m != null) {
                        System.out.println(m.toString());
                        mediaDetailsMenu(m);
                    } else System.out.println("Không tìm thấy sản phẩm!");
                    break;
                case 2:
                    System.out.print("Nhập tiêu đề Media muốn thêm vào giỏ: ");
                    Media addMedia = findMediaInStore(scanner.nextLine());
                    if (addMedia != null) {
                        cart.addMedia(addMedia);
                        System.out.println("Số lượng sản phẩm trong giỏ: " + cart.getItemsOrdered().size());
                    } else System.out.println("Không tìm thấy sản phẩm!");
                    break;
                case 3:
                    System.out.print("Nhập tiêu đề Media muốn phát: ");
                    Media playMedia = findMediaInStore(scanner.nextLine());
                    if (playMedia != null && playMedia instanceof Playable) {
                        ((Playable) playMedia).play();
                    } else System.out.println("Không tìm thấy hoặc sản phẩm không hỗ trợ phát!");
                    break;
                case 4: seeCurrentCart(); break;
                case 0: break;
                default: System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }

    public static void storeMenu() {
        System.out.println("\nOptions: ");
        System.out.println("--------------------------------");
        System.out.println("1. See a media's details");
        System.out.println("2. Add a media to cart");
        System.out.println("3. Play a media");
        System.out.println("4. See current cart");
        System.out.println("0. Back");
        System.out.println("--------------------------------");
        System.out.print("Please choose a number: 0-1-2-3-4: ");
    }

    public static void mediaDetailsMenu(Media m) {
        int choice = -1;
        while (choice != 0) {
            System.out.println("\nOptions: ");
            System.out.println("--------------------------------");
            System.out.println("1. Add to cart");
            System.out.println("2. Play");
            System.out.println("0. Back");
            System.out.println("--------------------------------");
            System.out.print("Please choose a number: 0-1-2: ");
            choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice) {
                case 1:
                    cart.addMedia(m);
                    break;
                case 2:
                    if (m instanceof Playable) ((Playable) m).play();
                    else System.out.println("Sản phẩm không hỗ trợ phát!");
                    break;
                case 0: break;
                default: System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }

    public static void updateStore() {
        System.out.println("\n--- CẬP NHẬT CỬA HÀNG ---");
        System.out.println("1. Thêm DVD mới\n2. Xóa Media\n0. Quay lại");
        System.out.print("Lựa chọn của bạn: ");
        int choice = scanner.nextInt();
        scanner.nextLine();
        if (choice == 1) {
            System.out.print("Nhập tiêu đề DVD mới: ");
            store.addMedia(new DigitalVideoDisc(scanner.nextLine()));
        } else if (choice == 2) {
            System.out.print("Nhập tiêu đề Media muốn xóa: ");
            Media m = findMediaInStore(scanner.nextLine());
            if (m != null) store.removeMedia(m);
            else System.out.println("Không tìm thấy sản phẩm!");
        }
    }

    public static void seeCurrentCart() {
        int choice = -1;
        while (choice != 0) {
            cart.print();
            cartMenu();
            choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice) {
                case 1:
                    System.out.println("1. Lọc theo ID\n2. Lọc theo Tiêu đề");
                    if (scanner.nextInt() == 1) {
                        System.out.print("Nhập ID: ");
                        cart.searchById(scanner.nextInt());
                    } else {
                        scanner.nextLine();
                        System.out.print("Nhập tiêu đề: ");
                        cart.searchByTitle(scanner.nextLine());
                    }
                    break;
                case 2:
                    System.out.println("1. Xếp theo Tiêu đề\n2. Xếp theo Giá");
                    if (scanner.nextInt() == 1) {
                        Collections.sort(cart.getItemsOrdered(), Media.COMPARE_BY_TITLE_COST);
                    } else {
                        Collections.sort(cart.getItemsOrdered(), Media.COMPARE_BY_COST_TITLE);
                    }
                    System.out.println("Đã sắp xếp!");
                    break;
                case 3:
                    System.out.print("Nhập tiêu đề Media muốn xóa: ");
                    Media m = findMediaInCart(scanner.nextLine());
                    if (m != null) cart.removeMedia(m);
                    else System.out.println("Không tìm thấy!");
                    break;
                case 4:
                    System.out.print("Nhập tiêu đề để phát: ");
                    Media playMedia = findMediaInCart(scanner.nextLine());
                    if (playMedia != null && playMedia instanceof Playable) {
                        ((Playable) playMedia).play();
                    } else System.out.println("Không tìm thấy hoặc không hỗ trợ phát!");
                    break;
                case 5:
                    System.out.println("Đơn hàng của bạn đã được tạo thành công!");
                    cart.empty(); // Xóa giỏ hàng sau khi đặt thành công
                    choice = 0;
                    break;
                case 0: break;
                default: System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }

    public static void cartMenu() {
        System.out.println("\nOptions: ");
        System.out.println("--------------------------------");
        System.out.println("1. Filter medias in cart");
        System.out.println("2. Sort medias in cart");
        System.out.println("3. Remove media from cart");
        System.out.println("4. Play a media");
        System.out.println("5. Place order");
        System.out.println("0. Back");
        System.out.println("--------------------------------");
        System.out.print("Please choose a number: 0-1-2-3-4-5: ");
    }

    public static Media findMediaInStore(String title) {
        for (Media m : store.getItemsInStore()) {
            if (m.getTitle().equalsIgnoreCase(title)) return m;
        }
        return null;
    }

    public static Media findMediaInCart(String title) {
        for (Media m : cart.getItemsOrdered()) {
            if (m.getTitle().equalsIgnoreCase(title)) return m;
        }
        return null;
    }
}