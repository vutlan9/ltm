package UDP;

import java.io.*;
import java.net.*;

public class UDPStudent {
    public static void main(String[] args) throws Exception {
        DatagramSocket socket = new DatagramSocket();
        InetAddress address = InetAddress.getByName("203.162.10.109");
        int port = 2209;

        // a. Gửi chuỗi mã sinh viên và mã câu hỏi
        String request = ";B21DCCN478;bcTgZO56";
        byte[] sendData = request.getBytes();
        DatagramPacket sendPacket = new DatagramPacket(sendData, sendData.length, address, port);
        socket.send(sendPacket);

        // b. Nhận phản hồi từ server: 8 byte requestId + Student object
        byte[] buffer = new byte[1024];
        DatagramPacket receivePacket = new DatagramPacket(buffer, buffer.length);
        socket.receive(receivePacket);

        byte[] receivedData = receivePacket.getData();
        String requestId = new String(receivedData, 0, 8, "UTF-8");

        ByteArrayInputStream bais = new ByteArrayInputStream(receivedData, 8, receivePacket.getLength() - 8);
        ObjectInputStream ois = new ObjectInputStream(bais);
        Student student = (Student) ois.readObject();

        System.out.println("Received student:");
        System.out.println("ID: " + student.getId());
        System.out.println("Name: " + student.getName());

        // c. Xử lý chuẩn hóa tên và tạo email
        String fixedName = normalizeName(student.getName());
        String email = createEmail(fixedName);
        student.setName(fixedName);
        student.setEmail(email);

        // d. Gửi lại requestId + object Student đã chỉnh sửa
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ObjectOutputStream oos = new ObjectOutputStream(baos);
        oos.writeObject(student);
        byte[] studentBytes = baos.toByteArray();

        byte[] result = new byte[8 + studentBytes.length];
        System.arraycopy(requestId.getBytes("UTF-8"), 0, result, 0, 8);
        System.arraycopy(studentBytes, 0, result, 8, studentBytes.length);

        DatagramPacket replyPacket = new DatagramPacket(result, result.length, address, port);
        socket.send(replyPacket);

        System.out.println("Sent back student:");
        System.out.println("Name: " + student.getName());
        System.out.println("Email: " + student.getEmail());

        ois.close();
        oos.close();
        socket.close();
    }

    // Hàm chuẩn hóa tên (in hoa chữ cái đầu, các chữ cái sau in thường)
    static String normalizeName(String name) {
        String[] words = name.trim().toLowerCase().split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (String word : words) {
            if (!word.isEmpty())
                sb.append(Character.toUpperCase(word.charAt(0))).append(word.substring(1)).append(" ");
        }
        return sb.toString().trim();
    }

    // Tạo email dạng: tên + chữ cái đầu của họ và tên đệm + @ptit.edu.vn
    static String createEmail(String name) {
        String[] parts = name.toLowerCase().split("\\s+");
        if (parts.length == 0) return "";
        StringBuilder sb = new StringBuilder();
        sb.append(parts[parts.length - 1]); // tên
        for (int i = 0; i < parts.length - 1; i++) {
            sb.append(parts[i].charAt(0)); // ký tự đầu họ và tên đệm
        }
        sb.append("@ptit.edu.vn");
        return sb.toString();
    }
}

