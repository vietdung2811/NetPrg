/*
[Mã câu hỏi (qCode): AQhEKKZe].  [Loại bỏ ký tự đặc biệt, trùng và giữ nguyên thứ tự xuất hiện] Một chương trình server cho
phép kết nối qua giao thức TCP tại cổng 2208 (hỗ trợ thời gian giao tiếp tối đa cho mỗi yêu cầu là 5s). 
Yêu cầu là xây dựng một chương trình client tương tác tới server sử dụng các luồng ký tự (BufferedReader/BufferedWriter) 
theo kịch bản dưới đây:
a.	Gửi một chuỗi gồm mã sinh viên và mã câu hỏi theo định dạng "studentCode;qCode". Ví dụ: "B15DCCN999;7D6265E3"
b.	Nhận một chuỗi ngẫu nhiên từ server
c.	Loại bỏ ký tự đặc biệt, số, ký tự trùng và giữ nguyên thứ tự xuất hiện của ký tự. Gửi chuỗi đã được xử lý lên server.
d.	Đóng kết nối và kết thúc chương trình
 */

/**
 * AQhEKKZe_TCP_CharacterStream
 * @author vietd
 */ 
import java.io.*;
import java.net.Socket;
import java.util.LinkedHashSet;
import java.util.Set;

public class AQhEKKZe_TCP_CharacterStream {

    public static void main(String[] args) {
        String serverHost = "203.162.10.109"; // đổi IP nếu server không chạy local
        int serverPort = 2208;

        String studentCode = "B22DCCN124";
        String qCode = "AQhEKKZe";

        try (
            Socket socket = new Socket(serverHost, serverPort);
            BufferedReader reader =
                    new BufferedReader(new InputStreamReader(socket.getInputStream()));
            BufferedWriter writer =
                    new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
        ) {
            socket.setSoTimeout(5000); // tránh treo

            // a. Gửi studentCode;qCode
            String sendMsg = studentCode + ";" + qCode;
            writer.write(sendMsg);
            writer.newLine();
            writer.flush();

            // b. Nhận chuỗi từ server
            String input = reader.readLine();
            System.out.println("Received: " + input);

            // c. Xử lý chuỗi
            String result = processString(input);

            // Gửi kết quả
            writer.write(result);
            writer.newLine();
            writer.flush();

            // d. Đóng kết nối (auto)

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static String processString(String input) {
        Set<Character> set = new LinkedHashSet<>();

        for (char c : input.toCharArray()) {
            if (Character.isLetter(c)) { // chỉ giữ chữ cái
                set.add(c); // LinkedHashSet tự loại trùng, giữ thứ tự
            }
        }

        StringBuilder sb = new StringBuilder();
        for (char c : set) {
            sb.append(c);
        }
        return sb.toString();
    }
}

