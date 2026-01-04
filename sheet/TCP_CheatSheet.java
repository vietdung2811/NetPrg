/*
=====================================
 TCP CHEAT SHEET - JAVA
=====================================

Áp dụng cho:
- TCP InputStream / OutputStream
- TCP DataInputStream / DataOutputStream
- TCP BufferedReader / BufferedWriter
- TCP ObjectInputStream / ObjectOutputStream
*/

import java.io.*;
import java.net.*;
import java.util.*;

public class TCP_CheatSheet {

    public static void main(String[] args) {

        String host = "localhost";
        int port = 2206;

        /* =====================================================
           1. TCP InputStream / OutputStream (BYTE)
        ===================================================== */
        try (
            Socket socket = new Socket(host, port);
            InputStream in = socket.getInputStream();
            OutputStream out = socket.getOutputStream();
        ) {
            // SEND STRING
            String msg = "B22DCCN123;ABC123";
            out.write(msg.getBytes());
            out.flush();

            // RECEIVE STRING
            byte[] buffer = new byte[2048];
            int len = in.read(buffer);
            String response = new String(buffer, 0, len);

        } catch (Exception e) {}

        /* =====================================================
           2. TCP DataInputStream / DataOutputStream
        ===================================================== */
        try (
            Socket socket = new Socket(host, 2207);
            DataInputStream dis = new DataInputStream(socket.getInputStream());
            DataOutputStream dos = new DataOutputStream(socket.getOutputStream());
        ) {
            // SEND
            dos.writeUTF("B22DCCN123;XYZ789");
            dos.flush();

            // RECEIVE
            int a = dis.readInt();
            int b = dis.readInt();

            // PROCESS
            dos.writeInt(a + b);
            dos.writeInt(a * b);
            dos.flush();

        } catch (Exception e) {}

        /* =====================================================
           3. TCP BufferedReader / BufferedWriter (CHAR)
        ===================================================== */
        try (
            Socket socket = new Socket(host, 2208);
            BufferedReader br = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));
            BufferedWriter bw = new BufferedWriter(
                    new OutputStreamWriter(socket.getOutputStream()));
        ) {
            // SEND
            bw.write("B22DCCN123;CHAR001");
            bw.newLine();
            bw.flush();

            // RECEIVE
            String s1 = br.readLine();
            String s2 = br.readLine();

            // PROCESS
            String result = s1.replaceAll("[" + s2 + "]", "");

            // SEND BACK
            bw.write(result);
            bw.newLine();
            bw.flush();

        } catch (Exception e) {}

        /* =====================================================
           4. TCP ObjectInputStream / ObjectOutputStream
        ===================================================== */
        try (
            Socket socket = new Socket(host, 2209);
            ObjectOutputStream oos =
                    new ObjectOutputStream(socket.getOutputStream());
            ObjectInputStream ois =
                    new ObjectInputStream(socket.getInputStream());
        ) {
            // SEND STRING FIRST
            oos.writeObject("B22DCCN123;OBJ001");
            oos.flush();

            // RECEIVE OBJECT
            Object obj = ois.readObject();

            // MODIFY OBJECT (ví dụ Product / Laptop)
            // product.setName(fixedName);
            // product.setQuantity(fixedQuantity);

            // SEND BACK
            oos.writeObject(obj);
            oos.flush();

        } catch (Exception e) {}
    }
}

/*
=====================================
 GHI NHỚ THI TCP
=====================================

1. OutputStream:
   - write(byte[])
   - flush()

2. DataOutputStream:
   - writeUTF()
   - writeInt(), writeLong()
   - read đúng thứ tự

3. BufferedWriter:
   - write()
   - newLine()
   - flush()

4. ObjectStream:
   - Class phải implements Serializable
   - serialVersionUID bắt buộc
   - Gửi String trước rồi mới gửi Object

5. HAY SAI:
   ❌ Quên flush
   ❌ Read khác thứ tự write
   ❌ Dùng sai cổng
*/
