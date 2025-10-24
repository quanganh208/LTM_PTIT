import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;

public class Main {
    public static void main(String[] args) throws Exception {
        Socket socket = new Socket("203.162.10.109", 2206);

        InputStream inp = socket.getInputStream();
        OutputStream out = socket.getOutputStream();

        String code = "B22DCCN029;EnGbUkgT";
        out.write(code.getBytes());
        out.flush();

        byte[] buffer = new byte[1024];
        int n = inp.read(buffer);

        String[] response = new String(buffer, 0, n).split("\\|");
        int total = 0;
        for (String s: response)
            total += Integer.parseInt(s);

        out.write(String.valueOf(total).getBytes());
        out.flush();

        inp.close();
        out.close();
        socket.close();
    }
}

//[Mã câu hỏi (qCode): EnGbUkgT].  Một chương trình server hỗ trợ kết nối qua giao thức TCP tại cổng 2206 (hỗ trợ thời gian giao tiếp tối đa cho mỗi yêu cầu là 5s).
//Yêu cầu xây dựng chương trình client thực hiện kết nối tới server trên sử dụng luồng byte dữ liệu (InputStream/OutputStream) để trao đổi thông tin theo thứ tự:
//a.	Gửi mã sinh viên và mã câu hỏi theo định dạng "studentCode;qCode". Ví dụ: "B16DCCN999;C64967DD"
//b.	Nhận dữ liệu từ server là một chuỗi gồm các giá trị nguyên được phân tách với nhau bằng  "|"
//Ex: 2|5|9|11
//c.	Thực hiện tìm giá trị tổng của các số nguyên trong chuỗi và gửi lên server
//Ex: 27
//d.	Đóng kết nối và kết thúc