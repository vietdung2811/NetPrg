/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 * cwPl40J7_WS_CharacterService
 * @author vietd
 */


import java.util.ArrayList;
import java.util.List;
import vn.medianews.CharacterService;
import vn.medianews.CharacterService_Service;

public class cwPl40J7_WS_CharacterService {

    public static void main(String[] args) {
        String studentCode = "B22DCCN124";
        String qCode = "cwPl40J7";

        try {
            // 1. Khởi tạo service
            CharacterService_Service service =
                    new CharacterService_Service();

            CharacterService port =
                    service.getCharacterServicePort();

            // 2. Request chuỗi
            String input = port.requestString(studentCode, qCode);
            System.out.println("Received: " + input);

            // 3. Chuẩn hóa chuỗi
            String[] words = input.split("[ _]+");

            String pascal = toPascalCase(words);
            String camel = toCamelCase(words);
            String snake = toSnakeCase(words);

            // 4. Tạo mảng kết quả
            List<String> result = new ArrayList<>();
            result.add(pascal);
            result.add(camel);
            result.add(snake);

            // 5. Submit lại server
            port.submitCharacterStringArray(studentCode, qCode, result);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ===== Helper methods =====

    private static String toPascalCase(String[] words) {
        StringBuilder sb = new StringBuilder();
        for (String w : words) {
            sb.append(Character.toUpperCase(w.charAt(0)))
              .append(w.substring(1).toLowerCase());
        }
        return sb.toString();
    }

    private static String toCamelCase(String[] words) {
        StringBuilder sb = new StringBuilder();
        sb.append(words[0].toLowerCase());
        for (int i = 1; i < words.length; i++) {
            sb.append(Character.toUpperCase(words[i].charAt(0)))
              .append(words[i].substring(1).toLowerCase());
        }
        return sb.toString();
    }

    private static String toSnakeCase(String[] words) {
        return String.join("_",
                java.util.Arrays.stream(words)
                        .map(String::toLowerCase)
                        .toArray(String[]::new));
    }
}
