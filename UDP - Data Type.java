import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Map;
import java.util.TreeMap;

public class Main {
    public static void main(String[] args) throws Exception{
        DatagramSocket socket = new DatagramSocket();
        InetAddress inet = InetAddress.getByName("203.162.10.109");
        String code = ";B22DCCN029;CqPo5Y49";

        DatagramPacket send = new DatagramPacket(code.getBytes(), code.length(), inet, 2207);
        socket.send(send);

        byte[] buffer = new byte[1024];
        DatagramPacket receiver = new DatagramPacket(buffer, buffer.length);
        socket.receive(receiver);

        String[] response = new String(receiver.getData()).trim().split(";");
        String requestId = response[0];
        String[] data = response[1].split(",");
        Map<Integer, String> map = new TreeMap<>();

        for(String s: data){
            String[] parts = s.split(":");
            map.put(Integer.parseInt(parts[1]), parts[0]);
        }
        String result = requestId + ";" + String.join(",", map.values());
        DatagramPacket sendResult = new DatagramPacket(result.getBytes(), result.length(), inet, 2207);
        socket.send(sendResult);

        socket.close();
    }
}

//[Mã câu hỏi (qCode): CqPo5Y49].  Một chương trình server cho phép giao tiếp qua giao thức UDP tại cổng 2207. Yêu cầu là xây dựng một chương trình client trao đổi thông tin với server theo kịch bản:
//
//a. Gửi thông điệp là một chuỗi chứa mã sinh viên và mã câu hỏi theo định dạng ";studentCode;qCode". Ví dụ: ";B15DCCN009;F3E8B2D4".
//
//b. Nhận thông điệp là một chuỗi từ server theo định dạng "requestId;string", với:
//        --- requestId là chuỗi ngẫu nhiên duy nhất.
//--- string là một chuỗi chứa các chuỗi con bị thay đổi vị trí. Ví dụ: "veM3xgA1g:4,IPFfgEanY:5,aWXlSzDwe:2,PHupvPc:3,PR3gH8ahN:6,UEEKHLIt:7,M6dpWTE:1"
//
//c. Xử lý chuỗi xáo trộn và gửi về chuỗi sau khi sắp xếp: "requestId;string". Ví dụ chuỗi đã được xử lý: "M6dpWTE,aWXlSzDwe,PHupvPc,veM3xgA1g,IPFfgEanY,PR3gH8ahN,UEEKHLIt"
//
//d. Đóng socket và kết thúc chương trình.