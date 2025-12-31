/*
[Mã câu hỏi (qCode): 900N3yy2].  Thông tin sản phẩm vì một lý do nào đó đã bị sửa đổi thành không đúng, cụ thể:
a) Tên sản phẩm bị đổi ngược từ đầu tiên và từ cuối cùng, ví dụ: “lenovo thinkpad T520” bị chuyển thành “T520 thinkpad lenovo”
b) Số lượng sản phẩm cũng bị đảo ngược giá trị, ví dụ từ 9981 thành 1899

Một chương trình server cho phép kết nối qua giao thức TCP tại cổng 2209 (hỗ trợ thời gian giao tiếp tối đa cho mỗi yêu cầu là 5s). 
Yêu cầu là xây dựng một chương trình client tương tác với server sử dụng các luồng đối tượng (ObjectInputStream / ObjectOutputStream) để gửi/nhận và sửa các thông tin bị sai của sản phẩm. Chi tiết dưới đây:
a) Đối tượng trao đổi là thể hiện của lớp Laptop được mô tả như sau
      •	Tên đầy đủ của lớp: TCP.Laptop
      •	Các thuộc tính: id int, code String, name String, quantity int
      •	Hàm khởi tạo đầy đủ các thuộc tính được liệt kê ở trên
      •	Trường dữ liệu: private static final long serialVersionUID = 20150711L; 
b)	Tương tác với server theo kịch bản
1)	Gửi đối tượng là chuỗi chứa mã sinh viên và mã câu hỏi với định dạng "studentCode;qCode". Ví dụ: "B15DCCN999;5AD2B818"
2)	Nhận một đối tượng là thể hiện của lớp Laptop từ server
3)	Sửa các thông tin sai của sản phẩm về tên và số lượng.  Gửi đối tượng vừa được sửa sai lên server
4)	Đóng socket và kết thúc chương trình.
 */

/**
 * e900N3yy2_TCP_ObjectStream
 * @author vietd
 */
import TCP.Laptop;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

public class e900N3yy2_TCP_ObjectStream {

    public static void main(String[] args) {
        String serverHost = "203.162.10.109"; // đổi IP nếu đề cho
        int serverPort = 2209;

        String studentCode = "B22DCCN124";
        String qCode = "900N3yy2";

        try {
            Socket socket = new Socket(serverHost, serverPort);

            ObjectOutputStream oos =
                    new ObjectOutputStream(socket.getOutputStream());
            ObjectInputStream ois =
                    new ObjectInputStream(socket.getInputStream());

            // 1. Gửi studentCode;qCode
            oos.writeObject(studentCode + ";" + qCode);
            oos.flush();

            // 2. Nhận object Laptop
            Laptop laptop = (Laptop) ois.readObject();

            // 3. Sửa thông tin
            laptop.setName(fixName(laptop.getName()));
            laptop.setQuantity(fixQuantity(laptop.getQuantity()));

            // 4. Gửi lại object
            oos.writeObject(laptop);
            oos.flush();

            socket.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static String fixName(String name) {
        String[] words = name.split("\\s+");
        if (words.length < 2) return name;

        String temp = words[0];
        words[0] = words[words.length - 1];
        words[words.length - 1] = temp;

        return String.join(" ", words);
    }

    static int fixQuantity(int q) {
        String reversed = new StringBuilder(String.valueOf(q))
                .reverse().toString();
        return Integer.parseInt(reversed);
    }
}

