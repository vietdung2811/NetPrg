import UDP.Book;
import java.io.*;
import java.net.*;
import java.nio.ByteBuffer;
import java.util.Locale;

public class UDP_Book_Client {
    public static void main(String[] args) throws Exception {

        String host = "localhost";
        int port = 2209;

        String studentCode = "B22DCCN124";
        String qCode = "KdoXXSbz";

        DatagramSocket socket = new DatagramSocket();
        InetAddress serverIP = InetAddress.getByName(host);

        // ===== a. Gửi studentCode;qCode =====
        String msg = ";" + studentCode + ";" + qCode;
        byte[] sendData = msg.getBytes();

        DatagramPacket sendPacket =
                new DatagramPacket(sendData, sendData.length, serverIP, port);
        socket.send(sendPacket);

        // ===== b. Nhận packet =====
        byte[] buffer = new byte[65535];
        DatagramPacket receivePacket = new DatagramPacket(buffer, buffer.length);
        socket.receive(receivePacket);

        byte[] data = receivePacket.getData();

        // ===== tách requestId (8 bytes) =====
        byte[] reqIdBytes = new byte[8];
        System.arraycopy(data, 0, reqIdBytes, 0, 8);
        String requestId = new String(reqIdBytes);

        // ===== deserialize Book =====
        ByteArrayInputStream bais =
                new ByteArrayInputStream(data, 8, receivePacket.getLength() - 8);
        ObjectInputStream ois = new ObjectInputStream(bais);
        Book book = (Book) ois.readObject();

        // ===== c. Chuẩn hóa =====
        book.setTitle(capitalize(book.getTitle()));
        book.setAuthor(formatAuthor(book.getAuthor()));
        book.setIsbn(formatISBN(book.getIsbn()));
        book.setPublishDate(formatDate(book.getPublishDate()));

        // ===== serialize lại =====
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ObjectOutputStream oos = new ObjectOutputStream(baos);
        oos.writeObject(book);

        byte[] bookBytes = baos.toByteArray();
        byte[] sendBack = new byte[8 + bookBytes.length];

        System.arraycopy(requestId.getBytes(), 0, sendBack, 0, 8);
        System.arraycopy(bookBytes, 0, sendBack, 8, bookBytes.length);

        DatagramPacket response =
                new DatagramPacket(sendBack, sendBack.length, serverIP, port);
        socket.send(response);

        socket.close();
    }

    // ================== HÀM XỬ LÝ ==================

    static String capitalize(String s) {
        String[] arr = s.toLowerCase().split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (String w : arr) {
            sb.append(Character.toUpperCase(w.charAt(0)))
              .append(w.substring(1))
              .append(" ");
        }
        return sb.toString().trim();
    }

    static String formatAuthor(String s) {
        String[] arr = s.trim().split("\\s+");
        return arr[arr.length - 1].toUpperCase() + ", " +
               String.join(" ",
                   java.util.Arrays.copyOf(arr, arr.length - 1));
    }

    static String formatISBN(String s) {
        return s.substring(0,3) + "-" +
               s.substring(3,4) + "-" +
               s.substring(4,6) + "-" +
               s.substring(6,12) + "-" +
               s.substring(12);
    }

    static String formatDate(String s) {
        String[] p = s.split("-");
        return p[1] + "/" + p[0];
    }
}
