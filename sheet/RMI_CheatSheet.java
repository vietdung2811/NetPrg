/*
========================================
 RMI CHEAT SHEET - JAVA
========================================

Áp dụng cho:
- requestObject / submitObject
- requestData / submitData
- requestCharacter / submitCharacter
- Dữ liệu: String, Object, byte[], Serializable
*/

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.Remote;
import java.rmi.RemoteException;
import java.io.Serializable;
import java.util.*;

public class RMI_CheatSheet {

    /* ====================================
       1. REMOTE INTERFACE (SERVER CUNG CẤP)
    ==================================== */
    public interface DataService extends Remote {
        Object requestData(String studentCode, String qCode)
                throws RemoteException;

        void submitData(String studentCode, String qCode, Object data)
                throws RemoteException;
    }

    public static void main(String[] args) {
        try {
            /* ====================================
               2. CONNECT RMI REGISTRY
            ==================================== */
            String host = "localhost"; // IP server
            int port = 1099;           // registry port

            Registry registry = LocateRegistry.getRegistry(host, port);

            /* ====================================
               3. LOOKUP SERVICE
            ==================================== */
            DataService service =
                (DataService) registry.lookup("RMIDataService");

            String studentCode = "B22DCCN123";
            String qCode = "ABC123";

            /* ====================================
               4. REQUEST DATA
            ==================================== */
            Object data = service.requestData(studentCode, qCode);

            /* ====================================
               5. PROCESS DATA (VÍ DỤ)
            ==================================== */

            // CASE 1: data là Integer
            if (data instanceof Integer) {
                int amount = (Integer) data;

                int[] coins = {10, 5, 2, 1};
                List<Integer> result = new ArrayList<>();
                int cnt = 0;

                for (int c : coins) {
                    while (amount >= c) {
                        amount -= c;
                        cnt++;
                        result.add(c);
                    }
                }

                String submit =
                    cnt + "; " +
                    result.toString().replaceAll("[\\[\\]]", "");

                service.submitData(studentCode, qCode, submit);
            }

            // CASE 2: data là String
            if (data instanceof String) {
                String s = (String) data;

                Map<Character, Integer> map = new LinkedHashMap<>();
                for (char c : s.toCharArray())
                    map.put(c, map.getOrDefault(c, 0) + 1);

                service.submitData(studentCode, qCode, map.toString());
            }

            // CASE 3: data là Object (Order, Product, ...)
            if (data instanceof Serializable) {
                Serializable obj = (S
