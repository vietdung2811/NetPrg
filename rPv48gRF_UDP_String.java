/*
[Mã câu hỏi (qCode): rPv48gRF].  Một chương trình server cho phép giao tiếp qua giao thức UDP tại cổng 2208. Yêu cầu là xây dựng một chương trình
client trao đổi thông tin với server theo kịch bản:
a. Gửi thông điệp là một chuỗi chứa mã sinh viên và mã câu hỏi theo định dạng “;studentCode;qCode”. Ví dụ: “;B15DCCN000;XbYdNZ3”.

b. Nhận thông điệp là một chuỗi từ server theo định dạng “requestId;b1,b2”, trong đó:
    requestId là chuỗi ngẫu nhiên duy nhất.
    b1 là số nhị phân thứ nhất
    b2 là số nhị phân thứ hai.
Ví dụ: requestId;0100011111001101,1101000111110101
c. Thực hiện tính tổng hai số nhị phân nhận được, chuyển về dạng thập phân và gửi lên server theo định dạng “requestId;sum”
Kết quả: requestId;72130 
d. Đóng socket và kết thúc chương trình.
 */

/**
 * rPv48gRF_UDP_String
 * @author vietd
 */
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class rPv48gRF_UDP_String {

    public static void main(String[] args) {
        String studentCode = "B22DCCN124";
        String qCode = "rPv48gRF";

        String serverHost = "203.162.10.109"; // đổi IP nếu server không chạy local
        int serverPort = 2208;

        try {
            DatagramSocket socket = new DatagramSocket();
            socket.setSoTimeout(5000); // tránh treo vô hạn

            InetAddress serverAddress = InetAddress.getByName(serverHost);

            // a. Gửi studentCode;qCode
            String sendMsg = ";" + studentCode + ";" + qCode;
            byte[] sendData = sendMsg.getBytes();

            DatagramPacket sendPacket =
                    new DatagramPacket(sendData, sendData.length, serverAddress, serverPort);
            socket.send(sendPacket);

            // b. Nhận dữ liệu từ server
            byte[] buffer = new byte[2048];
            DatagramPacket receivePacket =
                    new DatagramPacket(buffer, buffer.length);
            socket.receive(receivePacket);

            String received = new String(
                    receivePacket.getData(), 0, receivePacket.getLength());

            System.out.println("Received: " + received);

            // Parse
            String[] parts = received.split(";");
            String requestId = parts[0];

            String[] binaries = parts[1].split(",");
            String b1 = binaries[0];
            String b2 = binaries[1];

            // c. Chuyển nhị phân → thập phân → cộng
            int x = Integer.parseInt(b1, 2);
            int y = Integer.parseInt(b2, 2);
            int sum = x + y;

            // d. Gửi kết quả
            String response = requestId + ";" + sum;
            byte[] responseData = response.getBytes();

            DatagramPacket responsePacket =
                    new DatagramPacket(responseData, responseData.length, serverAddress, serverPort);
            socket.send(responsePacket);

            socket.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

