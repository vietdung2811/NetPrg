/*
Một chương trình server cho phép kết nối qua giao thức TCP tại cổng 2206 (thời gian giao tiếp tối 
đa cho mỗi yêu cầu là 5s). Yêu cầu là xây dựng một chương trình client thực hiện kết nối tới server 
sử dụng các luồng byte (InputStream/OutputStream) để trao đổi thông tin theo thứ tự:
 a. Gửi mã sinh viên và mã câu hỏi theo định dạng "studentCode;qCode". Ví dụ: 
"B16DCCN999;10048F28".
 b. Nhận chuỗi ký tự s từ server. Ví dụ: "abcabcbb"
 c. Tìm và gửi lên server chuỗi con dài nhất từ chuỗi nhận được mà không có ký tự lặp lại theo 
format "longestsubstring;length". Ví dụ: "abc;3".
 d. Đóng kết nối và kết thúc chương trình.
 */

/**
 * HyHAk4P5_TCP
 * @author vietd
 */
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.HashSet;
import java.util.Set;

public class HyHAk4P5_TCP {
    public static void main(String[] args) {
        String host = "localhost"; // hoặc IP server
        int port = 2206;

        String studentCode = "B16DCCN999";
        String qCode = "10048F28";

        try (Socket socket = new Socket(host, port)) {

            // ===== a. Gửi studentCode;qCode =====
            OutputStream os = socket.getOutputStream();
            String send = studentCode + ";" + qCode;
            os.write(send.getBytes());
            os.flush();

            // ===== b. Nhận chuỗi từ server =====
            InputStream is = socket.getInputStream();
            byte[] buffer = new byte[1024];
            int len = is.read(buffer);
            String s = new String(buffer, 0, len);

            // ===== c. Tìm longest substring =====
            String longest = longestSubstring(s);
            String result = longest + ";" + longest.length();

            // Gửi kết quả
            os.write(result.getBytes());
            os.flush();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ===== Thuật toán longest substring =====
    private static String longestSubstring(String s) {
        Set<Character> set = new HashSet<>();
        int left = 0, maxLen = 0, start = 0;

        for (int right = 0; right < s.length(); right++) {
            while (set.contains(s.charAt(right))) {
                set.remove(s.charAt(left));
                left++;
            }
            set.add(s.charAt(right));

            if (right - left + 1 > maxLen) {
                maxLen = right - left + 1;
                start = left;
            }
        }
        return s.substring(start, start + maxLen);
    }
}
