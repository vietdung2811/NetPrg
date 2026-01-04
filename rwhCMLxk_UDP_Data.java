/*
[Mã câu hỏi (qCode): rwhCMLxk].  Một chương trình server cho phép giao tiếp qua giao thức UDP tại cổng 2207. Yêu cầu là xây dựng một
chương trình client trao đổi thông tin với server theo kịch bản:
a. Gửi thông điệp là một chuỗi chứa mã sinh viên và mã câu hỏi theo định dạng ";studentCode;qCode". Ví dụ: ";B21DCCN795;ylrhZ6UM".
b. Nhận thông điệp là một chuỗi từ server theo định dạng "requestId;n;k;z1,z2,...,zn", trong đó:
    requestId là chuỗi ngẫu nhiên duy nhất.
    n là số phần tử của mảng.
    k là kích thước cửa sổ trượt (k < n).
    z1 đến zn là n phần tử là số nguyên của mảng.
http://203.162.10.109:8080/JNPWS/CharacterService?wsdl
*/
import java.net.*;
import java.util.*;

public class rwhCMLxk_UDP_Data {

    public static void main(String[] args) {
        String studentCode = "B22DCCN124";
        String qCode = "rwhCMLxk";
        int serverPort = 2207;

        try {
            DatagramSocket socket = new DatagramSocket();
            InetAddress serverAddress = InetAddress.getByName("203.162.10.109");

            // a. Gửi studentCode + qCode
            String sendMsg = ";" + studentCode + ";" + qCode;
            byte[] sendData = sendMsg.getBytes();
            DatagramPacket sendPacket =
                    new DatagramPacket(sendData, sendData.length, serverAddress, serverPort);
            socket.send(sendPacket);

            // b. Nhận dữ liệu từ server
            byte[] receiveData = new byte[2048];
            DatagramPacket receivePacket =
                    new DatagramPacket(receiveData, receiveData.length);
            socket.receive(receivePacket);

            String received = new String(receivePacket.getData(), 0, receivePacket.getLength());
            System.out.println("Received: " + received);

            // Parse dữ liệu
            String[] parts = received.split(";");
            String requestId = parts[0];
            int n = Integer.parseInt(parts[1]);
            int k = Integer.parseInt(parts[2]);

            String[] numsStr = parts[3].split(",");
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = Integer.parseInt(numsStr[i]);
            }

            // c. Sliding window maximum
            List<Integer> maxList = slidingWindowMax(arr, k);

            // Tạo chuỗi kết quả
            StringBuilder result = new StringBuilder();
            for (int i = 0; i < maxList.size(); i++) {
                result.append(maxList.get(i));
                if (i < maxList.size() - 1) result.append(",");
            }

            String response = requestId + ";" + result;
            byte[] responseData = response.getBytes();

            DatagramPacket responsePacket =
                    new DatagramPacket(responseData, responseData.length, serverAddress, serverPort);
            socket.send(responsePacket);

            // d. Đóng socket
            socket.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Hàm sliding window max O(n)
    private static List<Integer> slidingWindowMax(int[] nums, int k) {
        List<Integer> res = new ArrayList<>();
        Deque<Integer> deque = new ArrayDeque<>();

        for (int i = 0; i < nums.length; i++) {

            // Loại phần tử ngoài cửa sổ
            while (!deque.isEmpty() && deque.peekFirst() <= i - k) {
                deque.pollFirst();
            }

            // Giữ deque giảm dần
            while (!deque.isEmpty() && nums[deque.peekLast()] <= nums[i]) {
                deque.pollLast();
            }

            deque.offerLast(i);

            // Bắt đầu có kết quả
            if (i >= k - 1) {
                res.add(nums[deque.peekFirst()]);
            }
        }
        return res;
    }
}
