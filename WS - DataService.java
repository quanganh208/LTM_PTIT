import ltm.DataService;
import ltm.DataService_Service;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        DataService_Service dataServiceService = new DataService_Service();
        DataService service = dataServiceService.getDataServicePort();

        String studentCode = "B22DCCN029";
        String qCode = "iVaTWTRx";

        List<Integer> list = service.getData(studentCode, qCode);
        List<String> result = new ArrayList<>();
        for (Integer a: list)
            result.add(Integer.toBinaryString(a));

        service.submitDataStringArray(studentCode, qCode, result);

    }
}

//[Mã câu hỏi (qCode): iVaTWTRx].  Một dịch vụ web (hỗ trợ SOAP version 1.1) được định nghĩa và mô tả trong tệp DataService?wsdl, được triển khai trên server tại URL http://<Exam_IP>:8080/JNPWS/DataService?wsdl để xử lý các bài toán với dữ liệu nguyên thủy.
//Yêu cầu: Viết chương trình tại máy trạm (WS client) để giao tiếp với DataService thực hiện các công việc sau:
//a. Triệu gọi phương thức getData với tham số đầu vào là mã sinh viên (studentCode) và mã câu hỏi (qCode) để nhận về một danh sách số nguyên (List<Integer>) từ server.
//b. Chuyển đổi số nguyên nhận được từ hệ thập phân sang hệ nhị phân và biểu diễn kết quả dưới dạng chuỗi nhị phân.
//c. Triệu gọi phương thức submitDataStringArray(String studentCode, String qCode, List<String> data) để gửi chuỗi nhị phân đã chuyển đổi trở lại server.
//Ví dụ: Nếu mỗi số nguyên nhận được từ phương thức getData, chương trình client sẽ chuyển đổi sang chuỗi nhị phân là "1010", và gửi mảng chuỗi này trở lại server qua phương thức submitData.
//d. Kết thúc chương trình client.