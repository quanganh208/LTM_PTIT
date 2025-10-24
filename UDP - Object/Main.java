import UDP.Book;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class Main {
    public static void main(String[] args) throws Exception{
        DatagramSocket socket = new DatagramSocket();
        InetAddress inet = InetAddress.getByName("203.162.10.109");
        String code = ";B22DCCN029;b80wAeU0";

        DatagramPacket send = new DatagramPacket(code.getBytes(), code.length(), inet, 2209);
        socket.send(send);

        byte[] buffer = new byte[1024];
        DatagramPacket receiver = new DatagramPacket(buffer, buffer.length);
        socket.receive(receiver);

        String req = new String(receiver.getData(), 0, 8);
        ByteArrayInputStream input = new ByteArrayInputStream(receiver.getData(), 8, receiver.getLength());
        ObjectInputStream inp = new ObjectInputStream(input);
        Book book = (Book) inp.readObject();

        book.formatAuthor();
        book.formatTitle();
        book.formatISBN();
        book.formatPublishDate();

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        ObjectOutputStream out = new ObjectOutputStream(output);
        out.writeObject(book);
        out.flush();

        byte[] bufferResult = new byte[8 + output.size()];
        System.arraycopy(req.getBytes(), 0, bufferResult, 0, 8);
        System.arraycopy(output.toByteArray(), 0, bufferResult, 8, output.size());
        DatagramPacket sendResult = new DatagramPacket(bufferResult, bufferResult.length, inet, 2209);
        socket.send(sendResult);
        socket.close();

    }
}

//[Mã câu hỏi (qCode): b80wAeU0].  Một chương trình server cho phép giao tiếp qua giao thức UDP tại cổng 2209. Yêu cầu là xây dựng một chương trình client trao đổi thông tin với server theo kịch bản sau:
//
//Đối tượng trao đổi là thể hiện của lớp UDP.Book được mô tả:
//
//Tên đầy đủ lớp: UDP.Book
//Các thuộc tính: id (String), title (String), author (String), isbn (String), publishDate (String)
//Hàm khởi tạo:
//public Book(String id, String title, String author, String isbn, String publishDate)
//Trường dữ liệu: private static final long serialVersionUID = 20251107L
//
//Thực hiện:
//
//a. Gửi thông điệp là một chuỗi chứa mã sinh viên và mã câu hỏi theo định dạng ";studentCode;qCode". Ví dụ: ";B23DCCN005;eQkvAeId"
//
//b. Nhận thông điệp chứa: 08 byte đầu chứa chuỗi requestId, các byte còn lại chứa một đối tượng là thể hiện của lớp Book từ server. Trong đó, các thuộc tính id, title, author, isbn, và publishDate đã được thiết lập sẵn.
//
//c. Thực hiện:
//Chuẩn hóa title: viết hoa chữ cái đầu của mỗi từ.
//Chuẩn hóa author theo định dạng "HỌ, Tên".
//Chuẩn hóa mã ISBN theo định dạng "978-3-16-148410-0"
//Chuyển đổi publishDate từ yyyy-mm-dd sang mm/yyyy.
//d. Gửi lại đối tượng đã được chuẩn hóa về server với cấu trúc: 08 byte đầu chứa chuỗi requestId và các byte còn lại chứa đối tượng Book đã được sửa đổi.
//
//Đóng socket và kết thúc chương trình.