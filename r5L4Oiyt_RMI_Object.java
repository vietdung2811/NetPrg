/*
[Mã câu hỏi (qCode): r5L4Oiyt].  Một chương trình (tạm gọi là RMI Server) cung cấp giao diện cho phép triệu gọi từ xa để
quản lý thông tin đơn hàng trong hệ thống thương mại điện tử. Chương trình sẽ ngẫu nhiên tạo ra đối tượng Order với các giá trị ban đầu và cung cấp cho RMI client như sau:
    Giao diện từ xa:
public interface ObjectService extends Remote {
    public Serializable requestObject(String studentCode, String qCode) throws RemoteException;
    public void submitObject(String studentCode, String qCode, Serializable object) throws RemoteException;
}
Lớp Order gồm các thuộc tính: id String, customerCode String, orderDate String, shippingType String, orderCode String.
•	Trường dữ liệu: private static final long serialVersionUID = 20241132L;
•	02 hàm khởi dựng:
    public Order()
    public Order(String id, String customerCode, String orderDate, String shippingType)
Trong đó:
•	Interface ObjectService và lớp Order được viết trong package RMI.
•	Đối tượng cài đặt giao diện từ xa ObjectService được đăng ký với RegistryServer: RMIObjectService.
Yêu cầu: Viết chương trình tại máy trạm (RMI client) để thực hiện các công việc sau với đối tượng đơn hàng được nhận từ RMI Server:
a. Triệu gọi phương thức requestObject để nhận đối tượng Order ngẫu nhiên từ server.
b. Tạo mã orderCode cho đơn hàng dựa trên các quy tắc sau:
•	Bắt đầu bằng hai ký tự đầu của shippingType, viết in hoa.
•	Kế đến là ba ký tự cuối của customerCode.
•	Cuối cùng là ngày và tháng từ orderDate (theo định dạng "ddMM").
Ví dụ: Nếu đơn hàng có mã khách hàng là "C123456", ngày đặt hàng là "2023-10-05", và loại giao hàng là "Express", thì mã orderCode sẽ là "EX4560510".
c. Cập nhật giá trị orderCode trong đối tượng Order.
d. Triệu gọi phương thức submitObject để gửi đối tượng Order đã được xử lý trở lại server.
e. Kết thúc chương trình client.
*/
/*
import RMI.ObjectService;
import RMI.Order;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class r5L4Oiyt_RMI_Object {

    public static void main(String[] args) {
        String studentCode = "B22DCCN124";
        String qCode = "r5L4Oiyt";

        try {
            // 1. Kết nối RMI Registry
            Registry registry = LocateRegistry.getRegistry("83.80.75.175", 1099);

            // 2. Lookup service
            ObjectService service =
                    (ObjectService) registry.lookup("RMIObjectService");

            // 3. Request Order object
            Order order = (Order) service.requestObject(studentCode, qCode);

            System.out.println("Received Order:");
            System.out.println(order);

            // 4. Tạo orderCode
            String orderCode = generateOrderCode(
                    order.getShippingType(),
                    order.getCustomerCode(),
                    order.getOrderDate()
            );

            // 5. Set lại orderCode
            order.setOrderCode(orderCode);

            // 6. Submit lại object
            service.submitObject(studentCode, qCode, order);

            System.out.println("Submitted Order with orderCode: " + orderCode);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static String generateOrderCode(
            String shippingType,
            String customerCode,
            String orderDate
    ) {
        // 2 ký tự đầu shippingType
        String part1 = shippingType.substring(0, 2).toUpperCase();

        // 3 ký tự cuối customerCode
        String part2 = customerCode.substring(customerCode.length() - 3);

        // ddMM từ yyyy-MM-dd
        String[] dateParts = orderDate.split("-");
        String part3 = dateParts[2] + dateParts[1];

        return part1 + part2 + part3;
    }
}
*/
