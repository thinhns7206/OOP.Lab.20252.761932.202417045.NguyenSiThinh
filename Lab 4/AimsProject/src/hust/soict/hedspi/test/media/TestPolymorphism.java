package hust.soict.hedspi.test.media;

import java.util.ArrayList;
import java.util.List;

import hust.soict.hedspi.aims.media.Book;
import hust.soict.hedspi.aims.media.CompactDisc;
import hust.soict.hedspi.aims.media.DigitalVideoDisc;
import hust.soict.hedspi.aims.media.Media;

public class TestPolymorphism {
    public static void main(String[] args) {
        // Tạo một ArrayList chứa các đối tượng Media
        List<Media> mediae = new ArrayList<Media>();

        // Khởi tạo các đối tượng con (CD, DVD, Book)
        CompactDisc cd = new CompactDisc("Music Hits", "Music", 15.5f, "Various", "Various Artists");
        DigitalVideoDisc dvd = new DigitalVideoDisc("Star Wars", "Science Fiction", "George Lucas", 124, 24.95f);
        Book book = new Book();
        book.setTitle("Harry Potter");
        book.setCategory("Fantasy");
        book.setCost(19.99f);
        book.addAuthor("J.K. Rowling");

        // Thêm các đối tượng vào danh sách Media
        mediae.add(cd);
        mediae.add(dvd);
        mediae.add(book);

        // Duyệt qua danh sách và in thông tin bằng phương thức toString()
        for (Media m : mediae) {
            System.out.println(m.toString());
        }
    }
}