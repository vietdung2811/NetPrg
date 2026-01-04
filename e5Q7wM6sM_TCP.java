/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 * e5Q7wM6sM_TCP
 * @author vietd
 */
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.Socket;

public class e5Q7wM6sM_TCP {
    public static void main(String[] args) {
        String host = "localhost"; // hoặc IP server
        int port = 2207;

        String studentCode = "B15DCCN999";
        String qCode = "5Q7wM6sM";

        try (
            Socket socket = new Socket(host, port);
            DataInputStream dis = new DataInputStream(socket.getInputStream());
            DataOutputStream dos = new DataOutputStream(socket.getOutputStream());
        ) {
            // ===== a. Gửi studentCode;qCode =====
            dos.writeUTF(studentCode + ";" + qCode);
            dos.flush();

            // ===== b. Nhận chuỗi mã hóa + s =====
            String encrypted = dis.readUTF();
            int s = dis.readInt();

            // ===== c. Giải mã =====
            String decrypted = caesarDecrypt(encrypted, s);

            // Gửi kết quả
            dos.writeUTF(decrypted);
            dos.flush();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ===== Hàm giải mã Caesar =====
    private static String caesarDecrypt(String text, int s) {
        StringBuilder sb = new StringBuilder();

        for (char c : text.toCharArray()) {
            if (c >= 'A' && c <= 'Z') {
                sb.append((char) ((c - 'A' - s + 26) % 26 + 'A'));
            } else if (c >= 'a' && c <= 'z') {
                sb.append((char) ((c - 'a' - s + 26) % 26 + 'a'));
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }
}

