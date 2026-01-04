import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import TCP.Product917;

public class TCP_Object_Client {
    public static void main(String[] args) {
        String host = "localhost";
        int port = 2209;

        String studentCode = "B22DCCN124";
        String qCode = "PoFyczA9";

        try (
            Socket socket = new Socket(host, port);
            ObjectOutputStream oos = new ObjectOutputStream(socket.getOutputStream());
            ObjectInputStream ois = new ObjectInputStream(socket.getInputStream());
        ) {
            // ===== 1. Gửi studentCode;qCode =====
            oos.writeObject(studentCode + ";" + qCode);
            oos.flush();

            // ===== 2. Nhận object từ server =====
            Product917 p = (Product917) ois.readObject();

            // ===== 3. SỬA DỮ LIỆU =====
            // Sửa tên (đảo ngược từ)
            String[] words = p.getName().split("\\s+");
            String fixedName = words[words.length - 1] + " " + words[1] + " " + words[0];
            p.setName(fixedName);

            // Sửa số lượng (đảo chữ số)
            String reversed = new StringBuilder(
                    String.valueOf(p.getQuantity())
            ).reverse().toString();
            p.setQuantity(Integer.parseInt(reversed));

            // ===== 4. Gửi lại object =====
            oos.writeObject(p);
            oos.flush();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
