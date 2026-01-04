/*
========================================
 SOAP WEB SERVICE (WS) CHEAT SHEET - JAVA
========================================

Áp dụng cho các bài:
- requestString / submitCharacter
- getData / submitDataStringArray
- CharacterService
- DataService
- List<Integer>, List<String>
*/

import java.util.*;
import javax.xml.ws.Service;
import java.net.URL;

// ⚠️ Các class dưới đây PHẢI được generate bằng wsimport
// wsimport -keep -p ws http://<IP>:8080/JNPWS/CharacterService?wsdl

import ws.CharacterService;
import ws.CharacterService_Service;
import ws.DataService;
import ws.DataService_Service;

public class WS_CheatSheet {

    public static void main(String[] args) {

        String studentCode = "B22DCCN123";
        String qCode = "ABC123";

        /* =========================================
           1. CHARACTER SERVICE
        ========================================= */
        try {
            CharacterService_Service service =
                    new CharacterService_Service();
            CharacterService port =
                    service.getCharacterServicePort();

            // REQUEST STRING
            String input =
                    port.requestString(studentCode, qCode);

            // PROCESS STRING
            String[] words = input.split("[ _]+");

            // PascalCase
            StringBuilder pascal = new StringBuilder();
            for (String w : words)
                pascal.append(
                    w.substring(0, 1).toUpperCase()
                    + w.substring(1).toLowerCase());

            // camelCase
            StringBuilder camel = new StringBuilder();
            camel.append(words[0].toLowerCase());
            for (int i = 1; i < words.length; i++)
                camel.append(
                    words[i].substring(0, 1).toUpperCase()
                    + words[i].substring(1).toLowerCase());

            // snake_case
            String snake =
                    String.join("_", words).toLowerCase();

            // SUBMIT RESULT
            List<String> result = new ArrayList<>();
            result.add(pascal.toString());
            result.add(camel.toString());
            result.add(snake);

            port.submitCharacterStringArray(
                    studentCode, qCode, result);

        } catch (Exception e) {
            e.printStackTrace();
        }

        /* =========================================
           2. DATA SERVICE (INTEGER → OCT & HEX)
        ========================================= */
        try {
            DataService_Service service =
                    new DataService_Service();
            DataService port =
                    service.getDataServicePort();

            // REQUEST DATA
            List<Integer> data =
                    port.getData(studentCode, qCode);

            List<String> submit = new ArrayList<>();

            for (int x : data) {
                String oct = Integer.toOctalString(x);
                String hex = Integer.toHexString(x).toUpperCase();
                submit.add(oct + "|" + hex);
            }

            // SUBMIT DATA
            port.submitDataStringArray(
                    studentCode, qCode, submit);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

/*
========================================
 GHI NHỚ THI SOAP WS
========================================

1. BẮT BUỘC:
   - wsimport để sinh code
   - *_Service + Port

2. LỆNH wsimport:
   wsimport -keep -p ws http://IP:8080/JNPWS/Service?wsdl

3. KHÔNG BAO GIỜ tự viết:
   ❌ CharacterService
   ❌ DataService

4. LỖI HAY GẶP:
   ❌ cannot find symbol *_Service
      → Chưa wsimport hoặc chưa add source

   ❌ ClassNotFoundException
      → Thiếu thư mục ws trong project

5. FORMAT CHUẨN:
   - PascalCase
   - camelCase
   - snake_case
   - oct|hex

6. WS KHÔNG CẦN SOCKET
*/
