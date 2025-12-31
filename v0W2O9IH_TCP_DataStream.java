/*
[Mã câu hỏi (qCode): v0W2O9IH].  Một chương trình máy chủ cho phép kết nối qua TCP tại cổng 2207 
(hỗ trợ thời gian liên lạc tối đa cho mỗi yêu cầu là 5s), yêu cầu xây dựng chương trình (tạm gọi là client) thực hiện kết nối tới server tại cổng 2207, sử dụng luồng byte dữ liệu (DataInputStream/DataOutputStream) để trao đổi thông tin theo thứ tự: 
a.	Gửi chuỗi là mã sinh viên và mã câu hỏi theo định dạng "studentCode;qCode". Ví dụ: "B15DCCN999;1D25ED92"
b.	Nhận lần lượt hai số nguyên a và b từ server
c.	Thực hiện tính toán tổng, tích và gửi lần lượt từng giá trị theo đúng thứ tự trên lên server
d.	Đóng kết nối và kết thúc
 */

/**
 * v0W2O9IH_TCP_DataStream
 * @author vietd
 */

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;

public class v0W2O9IH_TCP_DataStream {
    public static void main(String[] args) {
        String studentCode = "B22DCCN124";  // Thay bằng mã SV của bạn
        String qCode = "v0W2O9IH";         // Mã câu hỏi từ đề bài
        
        try (Socket socket = new Socket("203.162.10.109", 2207)) {  // Thay "localhost" bằng IP server
            socket.setSoTimeout(5000);  // Timeout 5 giây
            
            DataOutputStream out = new DataOutputStream(socket.getOutputStream());
            DataInputStream in = new DataInputStream(socket.getInputStream());
            
            // a. Gửi chuỗi "studentCode;qCode"
            String payload = studentCode + ";" + qCode;
            out.writeUTF(payload);
            out.flush();
            
            // b. Nhận hai số nguyên a và b từ server
            int a = in.readInt();
            int b = in.readInt();
            
            // c. Tính tổng và tích, gửi lần lượt
            int sum = a + b;
            int product = a * b;
            
            out.writeInt(sum);
            out.writeInt(product);
            out.flush();
            
            System.out.println("Gửi thành công: tổng=" + sum + ", tích=" + product);
            
        } catch (IOException e) {
            System.err.println("Lỗi kết nối hoặc giao tiếp: " + e.getMessage());
        }
    }
}
