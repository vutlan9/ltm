package UDP;

import java.io.*;
import java.net.*;

public class UDPBook {
    public static void main(String[] args) throws Exception {
        DatagramSocket socket = new DatagramSocket();
        InetAddress address = InetAddress.getByName("203.162.10.109");
        int port = 2209;

        // a. Gửi mã sinh viên + mã câu hỏi
        String msg = ";B21DCCN478;fJVX7lkH";
        DatagramPacket requestPacket = new DatagramPacket(msg.getBytes(), msg.length(), address, port);
        socket.send(requestPacket);

        // b. Nhận phản hồi: 08 byte requestId + đối tượng Book
        byte[] buffer = new byte[1024];
        DatagramPacket responsePacket = new DatagramPacket(buffer, buffer.length);
        socket.receive(responsePacket);

        byte[] data = responsePacket.getData();
        String requestId = new String(data, 0, 8, "UTF-8");

        ByteArrayInputStream bais = new ByteArrayInputStream(data, 8, responsePacket.getLength() - 8);
        ObjectInputStream ois = new ObjectInputStream(bais);
        Book book = (Book) ois.readObject();

        // c. Chuẩn hóa dữ liệu
        book.setTitle(capitalizeTitle(book.getTitle()));
        book.setAuthor(formatAuthor(book.getAuthor()));
        book.setIsbn(formatIsbn(book.getIsbn()));
        book.setPublishDate(convertDate(book.getPublishDate()));

        // d. Gửi lại requestId + Book đã sửa
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ObjectOutputStream oos = new ObjectOutputStream(baos);
        oos.writeObject(book);
        byte[] bookBytes = baos.toByteArray();

        byte[] result = new byte[8 + bookBytes.length];
        System.arraycopy(requestId.getBytes("UTF-8"), 0, result, 0, 8);
        System.arraycopy(bookBytes, 0, result, 8, bookBytes.length);

        DatagramPacket resultPacket = new DatagramPacket(result, result.length, address, port);
        socket.send(resultPacket);

        System.out.println("Book sent back to server:");
        System.out.println("Title: " + book.getTitle());
        System.out.println("Author: " + book.getAuthor());
        System.out.println("ISBN: " + book.getIsbn());
        System.out.println("Date: " + book.getPublishDate());

        ois.close();
        oos.close();
        socket.close();
    }

    // Viết hoa từng chữ trong tiêu đề
    static String capitalizeTitle(String title) {
        String[] words = title.trim().toLowerCase().split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (String word : words) {
            if (!word.isEmpty()) {
                sb.append(Character.toUpperCase(word.charAt(0)))
                        .append(word.substring(1))
                        .append(" ");
            }
        }
        return sb.toString().trim();
    }

    //  Đổi "tuan nguyen" thành "Nguyen, Tuan"
    static String formatAuthor(String author) {
        String[] parts = author.trim().split("\\s+");
        if (parts.length == 0) return author;
        String lastName = parts[parts.length - 1];
        StringBuilder firstNames = new StringBuilder();
        for (int i = 0; i < parts.length - 1; i++) {
            firstNames.append(capitalizeWord(parts[i])).append(" ");
        }
        return capitalizeWord(lastName) + ", " + firstNames.toString().trim();
    }

    //  Viết hoa 1 từ
    static String capitalizeWord(String word) {
        if (word == null || word.isEmpty()) return word;
        return Character.toUpperCase(word.charAt(0)) + word.substring(1).toLowerCase();
    }

    //  Chuẩn hóa ISBN theo định dạng 978-3-16-148410-0
    static String formatIsbn(String isbn) {
        isbn = isbn.replaceAll("[^0-9]", "");
        if (isbn.length() == 13) {
            return isbn.substring(0, 3) + "-" + isbn.charAt(3) + "-" + isbn.substring(4, 6) + "-"
                    + isbn.substring(6, 12) + "-" + isbn.charAt(12);
        }
        return isbn;
    }

    //  Chuyển yyyy-mm-dd → mm/yyyy
    static String convertDate(String date) {
        String[] parts = date.split("-");
        if (parts.length == 3) {
            return parts[1] + "/" + parts[0];
        }
        return date;
    }
}
