/*
[Mã câu hỏi (qCode): KdoXXSbz].  Một chương trình server cho phép giao tiếp qua giao thức UDP tại cổng 2209. 
Yêu cầu là xây dựng một chương trình client trao đổi thông tin với server theo kịch bản sau:

Đối tượng trao đổi là thể hiện của lớp UDP.Book được mô tả:

    Tên đầy đủ lớp: UDP.Book
    Các thuộc tính: id (String), title (String), author (String), isbn (String), publishDate (String)
    Hàm khởi tạo:
        public Book(String id, String title, String author, String isbn, String publishDate)
    Trường dữ liệu: private static final long serialVersionUID = 20251107L

Thực hiện:

a. Gửi thông điệp là một chuỗi chứa mã sinh viên và mã câu hỏi theo định dạng ";studentCode;qCode". Ví dụ: ";B23DCCN005;eQkvAeId"

b. Nhận thông điệp chứa: 08 byte đầu chứa chuỗi requestId, các byte còn lại chứa một đối tượng là thể hiện của lớp Book từ server. 
Trong đó, các thuộc tính id, title, author, isbn, và publishDate đã được thiết lập sẵn.

c. Thực hiện:
        Chuẩn hóa title: viết hoa chữ cái đầu của mỗi từ.
        Chuẩn hóa author theo định dạng "HỌ, Tên".
        Chuẩn hóa mã ISBN theo định dạng "978-3-16-148410-0"
        Chuyển đổi publishDate từ yyyy-mm-dd sang mm/yyyy.
d. Gửi lại đối tượng đã được chuẩn hóa về server với cấu trúc: 08 byte đầu chứa chuỗi requestId và các byte còn lại chứa đối tượng Book đã được sửa đổi.

Đóng socket và kết thúc chương trình.
 */

/**
 * KdoXXSbz_UDP_Object
 * @author vietd
 */
import UDP.Book;

import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;

public class KdoXXSbz_UDP_Object {
    public static void main(String[] args) {
        String serverIP = "203.162.10.109"; // đổi nếu đề cho IP
        int serverPort = 2209;

        String studentCode = "B22DCCN124";
        String qCode = "KdoXXSbz";

        try {
            DatagramSocket socket = new DatagramSocket();

            // a. Gửi ;studentCode;qCode
            String msg = ";" + studentCode + ";" + qCode;
            byte[] sendData = msg.getBytes(StandardCharsets.UTF_8);
            DatagramPacket sendPacket =
                    new DatagramPacket(sendData, sendData.length,
                            InetAddress.getByName(serverIP), serverPort);
            socket.send(sendPacket);

            // b. Nhận dữ liệu
            byte[] receiveBuffer = new byte[65535];
            DatagramPacket receivePacket =
                    new DatagramPacket(receiveBuffer, receiveBuffer.length);
            socket.receive(receivePacket);

            byte[] data = receivePacket.getData();

            // cắt 8 byte requestId
            byte[] requestIdBytes = new byte[8];
            System.arraycopy(data, 0, requestIdBytes, 0, 8);
            String requestId = new String(requestIdBytes, StandardCharsets.UTF_8);

            // phần còn lại là object Book
            ByteArrayInputStream bis =
                    new ByteArrayInputStream(data, 8, receivePacket.getLength() - 8);
            ObjectInputStream ois = new ObjectInputStream(bis);
            Book book = (Book) ois.readObject();

            // c. Chuẩn hóa dữ liệu
            book.setTitle(toTitleCase(book.getTitle()));
            book.setAuthor(formatAuthor(book.getAuthor()));
            book.setIsbn(formatISBN(book.getIsbn()));
            book.setPublishDate(formatDate(book.getPublishDate()));

            // d. Gửi lại object
            ByteArrayOutputStream bos = new ByteArrayOutputStream();
            ObjectOutputStream oos = new ObjectOutputStream(bos);
            oos.writeObject(book);
            oos.flush();

            byte[] bookBytes = bos.toByteArray();
            byte[] response = new byte[8 + bookBytes.length];

            System.arraycopy(requestIdBytes, 0, response, 0, 8);
            System.arraycopy(bookBytes, 0, response, 8, bookBytes.length);

            DatagramPacket responsePacket =
                    new DatagramPacket(response, response.length,
                            receivePacket.getAddress(), receivePacket.getPort());
            socket.send(responsePacket);

            socket.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ====== HÀM XỬ LÝ ======

    static String toTitleCase(String s) {
        String[] words = s.toLowerCase().split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (String w : words) {
            sb.append(Character.toUpperCase(w.charAt(0)))
              .append(w.substring(1))
              .append(" ");
        }
        return sb.toString().trim();
    }

    static String formatAuthor(String s) {
    String[] parts = s.trim().split("\\s+");

    // họ = từ đầu, viết hoa toàn bộ
    String lastName = parts[0].toUpperCase();

    // tên = các từ còn lại, Title Case
    StringBuilder firstName = new StringBuilder();
    for (int i = 1; i < parts.length; i++) {
        String w = parts[i].toLowerCase();
        firstName.append(Character.toUpperCase(w.charAt(0)))
                 .append(w.substring(1));
        if (i < parts.length - 1) firstName.append(" ");
    }

        return lastName + ", " + firstName.toString();
    }

    static String formatISBN(String s) {
    s = s.replaceAll("\\D", ""); // chỉ giữ số

    return s.substring(0, 3) + "-" +
           s.substring(3, 4) + "-" +
           s.substring(4, 6) + "-" +
           s.substring(6, 12) + "-" +
           s.substring(12);
    }

    static String formatDate(String s) {
        // yyyy-mm-dd → mm/yyyy
        String[] p = s.split("-");
        return p[1] + "/" + p[0];
    }
}

