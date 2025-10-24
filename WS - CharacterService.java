import ltm.CharacterService;
import ltm.CharacterService_Service;

import java.util.*;

public class Main {
    public static int countVowels(String word) {
        int count = 0;
        String vowels = "aeiouAEIOU";

        for (char c : word.toCharArray()) {
            if (vowels.indexOf(c) != -1) {
                count++;
            }
        }
        return count;
    }

    public static Map<Integer, String> groupByVowelCount(List<String> words) {
        Map<Integer, List<String>> groupMap = new TreeMap<>();

        for (String word : words) {
            int vowelCount = countVowels(word);
            groupMap.putIfAbsent(vowelCount, new ArrayList<>());
            groupMap.get(vowelCount).add(word);
        }

        Map<Integer, String> result = new LinkedHashMap<>();
        for (Map.Entry<Integer, List<String>> entry : groupMap.entrySet()) {
            Collections.sort(entry.getValue());
            String groupString = String.join(", ", entry.getValue());
            result.put(entry.getKey(), groupString);
        }

        return result;
    }
    public static void main(String[] args) {
        CharacterService_Service service = new CharacterService_Service();
        CharacterService characterService = service.getCharacterServicePort();
        String studentCode = "B22DCCN029";
        String qCode = "0yIjPEqI";

        List<String> list = characterService.requestStringArray(studentCode, qCode);
        Map<Integer, String> groupedWords = groupByVowelCount(list);

        List<String> result = new ArrayList<>(groupedWords.values());
        characterService.submitCharacterStringArray(studentCode, qCode, result);
    }
}

//[Mã câu hỏi (qCode): 0yIjPEqI].  Một dịch vụ web (hỗ trợ SOAP version 1.1) được định nghĩa và mô tả trong tệp CharacterService.wsdl, được triển khai trên server tại URL http://<Exam_IP>:8080/JNPWS/CharacterService?wsdl để xử lý các bài toán về chuỗi và ký tự.
//Yêu cầu: Viết chương trình tại máy trạm (WS client) để giao tiếp với CharacterService thực hiện các công việc sau:
//a. Triệu gọi phương thức requestStringArray với tham số đầu vào là mã sinh viên (studentCode) và mã câu hỏi (qCode) để nhận về một danh sách chuỗi (List<String>) từ server.
//b. Phân loại các từ trong mảng chuỗi thành các nhóm có cùng số lượng nguyên âm. Tạo một chuỗi cho mỗi nhóm, trong đó liệt kê các từ cách nhau bằng dấu phẩy, và sắp xếp các từ theo thứ tự từ điển trong mỗi nhóm.
//c. Triệu gọi phương thức submitCharacterStringArray(String studentCode, String qCode, List<String> data) để gửi danh sách chuỗi kết quả trở lại server, trong đó mỗi phần tử là một nhóm từ với cùng số lượng nguyên âm.
//Ví dụ: Nếu danh sách chuỗi nhận được từ phương thức requestCharacter là ["apple", "banana", "pear", "grape", "kiwi"], các nhóm có thể là:
//        •	Nhóm 2 nguyên âm: "apple, banana"
//        •	Nhóm 1 nguyên âm: "grape, kiwi, pear"
//Danh sách kết quả sẽ là ["apple, banana", "grape, kiwi, pear"], và danh sách này sẽ được gửi lại server qua phương thức submitCharacter.
//d. Kết thúc chương trình client.