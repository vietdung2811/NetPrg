/*
[Mã câu hỏi (qCode): lKCKQOKP].  Một chương trình server hỗ trợ kết nối qua giao thức TCP tại cổng 2206 (hỗ trợ thời gian giao tiếp tối đa cho mỗi yêu cầu là 5s). 
Yêu cầu xây dựng chương trình client thực hiện kết nối tới server trên sử dụng luồng byte dữ liệu (InputStream/OutputStream) để trao đổi thông tin theo thứ tự: 
a.	Gửi mã sinh viên và mã câu hỏi theo định dạng "studentCode;qCode". Ví dụ: "B16DCCN999;C64967DD"
b.	Nhận dữ liệu từ server là một chuỗi gồm các giá trị nguyên được phân tách với nhau bằng  "|"
Ex: 2|5|9|11
c.	Thực hiện tìm giá trị tổng của các số nguyên trong chuỗi và gửi lên server
Ex: 27
d.	Đóng kết nối và kết thúc
 */

/**
 * lKCKQOKP_TCP_ByteStream
 * @author vietd
 */
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

public class lKCKQOKP_TCP_ByteStream {

    public static void main(String[] args) {
        String serverHost = "203.162.10.109"; // đổi IP nếu đề cho
        int serverPort = 2206;

        String studentCode = "B22DCCN124";
        String qCode = "lKCKQOKP";

        try {
            Socket socket = new Socket(serverHost, serverPort);

            InputStream in = socket.getInputStream();
            OutputStream out = socket.getOutputStream();

            // a. Gửi studentCode;qCode
            String send = studentCode + ";" + qCode;
            out.write(send.getBytes(StandardCharsets.UTF_8));
            out.flush();

            // b. Nhận chuỗi số
            byte[] buffer = new byte[1024];
            int len = in.read(buffer);
            String received = new String(buffer, 0, len, StandardCharsets.UTF_8);

            // c. Tính tổng
            String[] parts = received.split("\\|");
            int sum = 0;
            for (String p : parts) {
                sum += Integer.parseInt(p.trim());
            }

            // d. Gửi kết quả
            String result = String.valueOf(sum);
            out.write(result.getBytes(StandardCharsets.UTF_8));
            out.flush();

            socket.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

