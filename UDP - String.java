import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class Main {
    public static void main(String[] args) throws Exception {
        DatagramSocket socket = new DatagramSocket();
        InetAddress inet = InetAddress.getByName("203.162.10.109");

        String code = ";B22DCCN029;xTzJUGV7";
        DatagramPacket send = new DatagramPacket(code.getBytes(), code.length(), inet, 2208);
        socket.send(send);

        byte[] buffer = new byte[1024];
        DatagramPacket receiver = new DatagramPacket(buffer, buffer.length);
        socket.receive(receiver);

        String[] response = new String(receiver.getData()).trim().split(";");
        String requestId = response[0];
        String[] data = response[1].split(",");

        String b1 = data[0];
        String b2 = data[1];
        String result = requestId + ";" + (Integer.parseInt(b1, 2) + Integer.parseInt(b2, 2));
        DatagramPacket sendResult = new DatagramPacket(result.getBytes(), result.length(), inet, 2208);
        socket.send(sendResult);

        socket.close();
    }
}

//[Mã câu hỏi (qCode): xTzJUGV7].  Một chương trình server cho phép giao tiếp qua giao thức UDP tại cổng 2208. Yêu cầu là xây dựng một chương trình client trao đổi thông tin với server theo kịch bản:
//a. Gửi thông điệp là một chuỗi chứa mã sinh viên và mã câu hỏi theo định dạng “;studentCode;qCode”. Ví dụ: “;B15DCCN000;XbYdNZ3”.
//
//b. Nhận thông điệp là một chuỗi từ server theo định dạng “requestId;b1,b2”, trong đó:
//requestId là chuỗi ngẫu nhiên duy nhất.
//b1 là số nhị phân thứ nhất
//b2 là số nhị phân thứ hai.
//Ví dụ: requestId;0100011111001101,1101000111110101
//c. Thực hiện tính tổng hai số nhị phân nhận được, chuyển về dạng thập phân và gửi lên server theo định dạng “requestId;sum”
//Kết quả: requestId;72130
//d. Đóng socket và kết thúc chương trình.