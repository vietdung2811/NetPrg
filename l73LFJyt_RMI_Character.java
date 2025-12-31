/*
[Mã câu hỏi (qCode): l73LFJyt].  Một chương trình (tạm gọi là RMI Server) cung cấp giao diện cho phép triệu gọi từ xa để xử lý chuỗi.
Giao diện từ xa:
public interface CharacterService extends Remote {
public String requestCharacter(String studentCode, String qCode) throws RemoteException;
public void submitCharacter(String studentCode, String qCode, String strSubmit) throws RemoteException;
}
Trong đó:
• Interface CharacterService được viết trong package RMI.
• Đối tượng cài đặt giao diện từ xa CharacterService được đăng ký với RegistryServer với tên là: RMICharacterService.
Yêu cầu: Viết chương trình tại máy trạm (RMI client) để thực hiện các công việc sau với chuỗi được nhận từ RMI Server:
a. Triệu gọi phương thức requestCharacter để nhận chuỗi ngẫu nhiên từ server với định dạng: "Chuỗi văn bản đầu vào".
b. Thực hiện thao tác đếm tần số xuất hiện của từng ký tự trong chuỗi đầu vào. Kết quả trả về là danh sách các ký tự kèm theo số lần xuất hiện của mỗi ký tự.
Ví dụ: Chuỗi ban đầu "Hello world" -> Kết quả đếm tần số ký tự: {"H": 1, "e": 1, "l": 3, "o": 2, " ": 1, "w": 1, "r": 1, "d": 1}.
c. Triệu gọi phương thức submitCharacter để gửi kết quả đếm tần số ký tự trở lại server dưới dạng chuỗi kết quả đã được định dạng.
d. Kết thúc chương trình client.
 */

/**
 * l73LFJyt_RMI_Character
 * @author vietd
 */
import RMI.CharacterService;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.LinkedHashMap;
import java.util.Map;

public class l73LFJyt_RMI_Character {

    public static void main(String[] args) {
        String serverHost = "203.162.10.109"; // đổi IP nếu đề cho
        int registryPort = 1099;

        String studentCode = "B22DCCN124";
        String qCode = "l73LFJyt";

        try {
            // 1. Kết nối registry
            Registry registry = LocateRegistry.getRegistry(serverHost, registryPort);

            // 2. Lookup service
            CharacterService service =
                    (CharacterService) registry.lookup("RMICharacterService");

            // 3. Nhận chuỗi
            String input = service.requestCharacter(studentCode, qCode);

            // 4. Đếm tần số ký tự
            Map<Character, Integer> freq = new LinkedHashMap<>();
            for (char c : input.toCharArray()) {
                freq.put(c, freq.getOrDefault(c, 0) + 1);
            }

            // 5. Format output
            StringBuilder sb = new StringBuilder();
            sb.append("{");

            int i = 0;
            for (Map.Entry<Character, Integer> e : freq.entrySet()) {
                sb.append("\"").append(e.getKey()).append("\": ").append(e.getValue());
                if (i < freq.size() - 1) sb.append(", ");
                i++;
            }

            sb.append("}");

            String result = sb.toString();

            // 6. Gửi lại server
            service.submitCharacter(studentCode, qCode, result);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

