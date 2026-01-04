import java.io.*;
import java.net.Socket;
import java.util.HashSet;
import java.util.Set;

public class TCP_Char_Client {
    public static void main(String[] args) {
        String host = "localhost";
        int port = 2208;

        String studentCode = "B22DCCN124";
        String qCode = "wWTzyRuY";

        try (
            Socket socket = new Socket(host, port);
            BufferedWriter bw = new BufferedWriter(
                    new OutputStreamWriter(socket.getOutputStream()));
            BufferedReader br = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));
        ) {

            // ===== a. Gửi studentCode;qCode =====
            bw.write(studentCode + ";" + qCode);
            bw.newLine();
            bw.flush();

            // ===== b. Nhận 2 chuỗi =====
            String s1 = br.readLine();
            String s2 = br.readLine();

            // ===== c. Xử lý: loại bỏ ký tự =====
            Set<Character> removeSet = new HashSet<>();
            for (char c : s2.toCharArray()) {
                removeSet.add(c);
            }

            StringBuilder result = new StringBuilder();
            for (char c : s1.toCharArray()) {
                if (!removeSet.contains(c)) {
                    result.append(c);
                }
            }

            // ===== d. Gửi kết quả =====
            bw.write(result.toString());
            bw.newLine();
            bw.flush();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
