/*
[Mã câu hỏi (qCode): ZGUFAexm].  Một chương trình (tạm gọi là RMI Server) cung cấp giao diện cho phép triệu gọi từ xa để xử lý dữ liệu nhị phân.
Giao diện từ xa:
public interface ByteService extends Remote {
public byte[] requestData(String studentCode, String qCode) throws RemoteException;
public void submitData(String studentCode, String qCode, byte[] data) throws RemoteException;
}
Trong đó:
•	Interface ByteService được viết trong package RMI.
•	Đối tượng cài đặt giao diện từ xa ByteService được đăng ký với RegistryServer với tên là: RMIByteService.
Yêu cầu: Viết chương trình tại máy trạm (RMI client) để thực hiện các công việc sau với dữ liệu nhị phân nhận được từ RMI Server:
a. Triệu gọi phương thức requestData để nhận một mảng dữ liệu nhị phân (byte[]) từ server, đại diện cho một chuỗi văn bản ASCII.
b. Thực hiện mã hóa XOR cho mảng dữ liệu nhị phân bằng cách sử dụng một khóa là chuỗi "PTIT". Thực hiện phép XOR trên từng byte trong mảng dữ liệu với byte tương ứng trong khóa
(khóa sẽ được lặp lại để khớp với độ dài của mảng dữ liệu).
Ví dụ: Nếu dữ liệu nhị phân nhận được là [72, 101, 108, 108, 111] (tương ứng với chuỗi "Hello"), và khóa là "PTIT", chương trình sẽ thực hiện mã hóa như sau:
•	Chuyển khóa "PTIT" thành mảng byte [80, 84, 73, 84].
•	Lặp lại khóa để khớp độ dài dữ liệu: [80, 84, 73, 84, 80].
•	Thực hiện phép XOR trên từng byte của dữ liệu với khóa:
•	Kết quả mã hóa là mảng [24, 49, 37, 56, 63].
c. Triệu gọi phương thức submitData để gửi mảng dữ liệu đã được mã hóa bằng XOR trở lại server.
d. Kết thúc chương trình client.
*/
import RMI.ByteService;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

//chua chay duoc
public class ZGUFAexm_RMI_Byte {

    public static void main(String[] args) {
        String studentCode = "B22DCCN124";
        String qCode = "ZGUFAexm";
        String key = "PTIT";

        try {
            // 1. Kết nối RMI Registry
            Registry registry = LocateRegistry.getRegistry("183.80.75.175", 1099);

            // 2. Lookup ByteService
            ByteService service =
                    (ByteService) registry.lookup("RMIByteService");

            // 3. Request dữ liệu byte[]
            byte[] data = service.requestData(studentCode, qCode);

            System.out.println("Received data length: " + data.length);

            // 4. XOR encode
            byte[] encoded = xorEncode(data, key.getBytes());

            // 5. Submit lại server
            service.submitData(studentCode, qCode, encoded);

            System.out.println("Submitted XOR encoded data.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static byte[] xorEncode(byte[] data, byte[] key) {
        byte[] result = new byte[data.length];

        for (int i = 0; i < data.length; i++) {
            result[i] = (byte) (data[i] ^ key[i % key.length]);
        }
        return result;
    }
}
