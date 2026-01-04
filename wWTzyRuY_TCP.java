/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 * wWTzyRuY_TCP
 * @author vietd
 */
import java.io.*;
import java.net.Socket;
import java.util.HashSet;
import java.util.Set;

public class wWTzyRuY_TCP {
    public static void main(String[] args) {
        String host = "localhost"; // hoặc IP server
        int port = 2208;

        String studentCode = "B15DCCN999";
        String qCode = "wWTzyRuY";

        try (
            Socket socket = new Socket(host, port);
            BufferedReader br = new BufferedReader(
                    new InputStreamReader(socket.getInputStream())
            );
            BufferedWriter bw = new BufferedWriter(
                    new OutputStreamWriter(socket.getOutputStream())
            );
        ) {
            // ===== a. Gửi studentCode;qCode =====
            bw.write(studentCode + ";" + qCode);
            bw.newLine();
            bw.flush();

            // ===== b. Nhận 2 chuỗi =====
            String s1 = br.readLine();
            String s2 = br.readLine();

            // ===== c. Xử lý =====
            Set<Character> removeSet = new HashSet<>();
            for (char c : s2.toCharArray()) {
                removeSet.add(c);
            }

            StringBuilder result = new StringBuilder();
            for (char c : s1.toCharArray()) {
                if (!removeSet.contains(c)) {
                    result.append(c);
                }
            }

            // ===== Gửi kết quả =====
            bw.write(result.toString());
            bw.newLine();
            bw.flush();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

